package game.entities.creatures;

import game.entities.Entity;
import game.entities.PlaceHolder;
import game.entities.actions.Action;
import game.entities.actions.Move;
import game.exceptions.InvalidActionException;
import game.exceptions.InvalidTargetException;
import game.exceptions.NotEnoughManaException;
import game.exceptions.OutOfRangeException;
import game.levels.Battle;
import game.ui.Arena;

public abstract class CreatureAI {

    public static void act(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        if (e instanceof Goblin){
            goblin(e, b);
        } else if (e instanceof Skeleton){
            skeleton(e, b);
        } else if (e instanceof Rogue){
            rogue(e, b);
        } else if (e instanceof Dragon){
            dragon(e, b);
        } else if (e instanceof Lich){
            lich(e, b);
        }

    }

    private static void goblin(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        boolean on_front = b.find(e).onFront();
        boolean low_health = (e.getCurrentHP() / (double) e.getMaxHP()) < 0.5;
        Action[] actions = e.action().toArray(new Action[0]);
        Action attack =  actions[1];
        Action evade = actions[2];
        double r = Math.random();

        if (on_front && !low_health){

            useOnHeroFront(e, attack, b);

        } else if (on_front && low_health){

            if (r < 0.5){
                useOnHeroFront(e, attack, b);
            } else {
                retreat(e, b);
            }

        } else if (!on_front && low_health){

            useOnSelf(e, evade, b);

        } else if (!on_front && !low_health){

            advance(e, b);

        }
    }

    private static void skeleton(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        boolean on_front = b.find(e).onFront();
        boolean low_health = (e.getCurrentHP() / (double) e.getMaxHP()) < 0.5;
        Action[] actions = e.action().toArray(new Action[0]);
        Action attack =  actions[1];
        Action block = actions[2];
        double r = Math.random();

        if (on_front && !low_health){

            useOnHeroFront(e, attack, b);

        } else if (on_front && low_health){

            if (r < 0.7){
                useOnHeroFront(e, attack, b);
            } else {
                retreat(e, b);
            }

        } else if (!on_front && low_health){

            if (r < 0.8){
                useOnSelf(e, block, b);
            } else {
                advance(e, b);
            }

        } else if (!on_front && !low_health){

            advance(e, b);

        }

    }

    private static void rogue(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        boolean on_front = b.find(e).onFront();
        boolean low_health = (e.getCurrentHP() / (double) e.getMaxHP()) < 0.5;
        Action[] actions = e.action().toArray(new Action[0]);
        Action attack =  actions[1];
        Action evade = actions[2];
        Action feint = actions[3];
        double r = Math.random();

        if (on_front && !low_health){

            if (r < 0.7){
                useOnHeroFront(e, attack, b);
            } else {
                useOnSelf(e, feint, b);
            }

        } else if (on_front && low_health){

            if (r < 0.4){
                useOnHeroFront(e, attack, b);
            } else if (r < 0.6){
                useOnSelf(e, feint, b);
            } else {
                retreat(e, b);
            }

        } else if (!on_front && low_health){

            if (r < 0.8){
                useOnSelf(e, evade, b);
            } else {
                advance(e, b);
            }

        } else if (!on_front && !low_health){

            advance(e, b);

        }

    }

    private static void dragon(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        boolean on_front = b.find(e).onFront();
        boolean low_health = (e.getCurrentHP() / (double) e.getMaxHP()) < 0.2;
        Action[] actions = e.action().toArray(new Action[0]);
        Action attack =  actions[1];
        Action wind = actions[2];
        Action fire = actions[3];
        double r = Math.random();
        int mana = e.getCurrentMana();

        if (on_front && !low_health){

            if (r < 0.1 && mana >= 45){
                useOnHeroFront(e, fire, b);
            } else if (r < 0.3 && mana > 25){
                useOnHeroFront(e, wind, b);
            } else {
                useOnHeroFront(e, attack, b);
            }

        } else if (on_front && low_health){

            if (r < 0.4 && mana >= 45){
                useOnHeroFront(e, fire, b);
            } else if (r < 0.8){
                useOnHeroFront(e, attack, b);
            } else {
                retreat(e, b);
            }

        } else if (!on_front && low_health){

            if (mana >= 25){
                useOnHeroFront(e, wind, b);
            } else if (r < 0.7){
                advance(e, b);
            } else {
                skipTurn(e, b);
            }

        } else if (!on_front && !low_health){

            advance(e, b);

        }
    }

    private static void lich(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        boolean on_front = b.find(e).onFront();
        boolean low_health = (e.getCurrentHP() / (double) e.getMaxHP()) < 0.3;
        Action[] actions = e.action().toArray(new Action[0]);
        Action attack =  actions[1];
        Action raise = actions[2];
        Action steal = actions[3];
        Action kill = actions[4];
        double r = Math.random();
        int mana = e.getCurrentMana();

        if (on_front && !low_health){

            if (r < 0.5){
                retreat(e, b);
            } else if (mana > 100 && r > 0.8){
                useOnHeroFront(e, kill, b); // add try-catch
            } else {
                useOnHeroFront(e, attack, b);
            }

        } else if (on_front && low_health){

            if (mana > 50){
                useOnHeroBack(e, kill, b); // add try-catch
            } else if (mana > 30){
                useOnHeroFront(e, steal, b);
            } else {
                retreat(e, b);
            }

        } else if (!on_front && low_health){

            if (mana > 50){
                useOnHeroFront(e, kill, b); // add try-catch
            } else if (mana > 30 && r < 0.6){
                useOnHeroFront(e, steal, b);
            } else if (mana > 30){
                useOnRandomEmpty(e, raise, b);
            } else {
                skipTurn(e, b);
            }

        } else if (!on_front && !low_health){

            if (mana > 100){
                useOnRandomEmpty(e, raise, b);
            } else {
                advance(e, b);
            }

        }
    }

    private static boolean use(Battle b, Entity e, Action a, Entity target) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        boolean result = a.act(b, e, target);
        String success = result ? "successful." : "unsuccessful.";
        Arena.log(e.getName() + " used " + a.name + " on " + target.getName() + " and was " + success);
        return result;
    }

    private static void skipTurn(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {
        use(b, e, new Move(), e);
    }

    private static void retreat(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        double r = Math.random();

        Entity[] aux = creaturesOnBack(b);

        if (r < 0.33){
            use(b, e, new Move(), aux[0]);
        } else if (r < 0.66){
            use(b, e, new Move(), aux[1]);
        } else {
            use(b, e, new Move(), aux[2]);
        }
    }

    private static void advance(Entity e, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        double r = Math.random();

        Entity[] aux = creaturesOnFront(b);

        if (r < 0.5){
            use(b, e, new Move(), aux[0]);
        } else {
            use(b, e, new Move(), aux[1]);
        }
    }

    private static boolean useOnHeroFront(Entity e, Action a, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        Entity[] aux = new Entity[2];
        aux[0] = b.getFromPosition(Battle.Position.LEFT_FRONT_TOP);
        aux[1] = b.getFromPosition(Battle.Position.LEFT_FRONT_BOTTOM);

        double r = Math.random();

        if (r <= 0.5 && !(aux[0] instanceof PlaceHolder)){
            use(b, e, a, aux[0]);
        } else if (r > 0.5 && !(aux[1] instanceof PlaceHolder)) {
            use(b, e, a, aux[1]);
        } else {
            return false;
        }

        return true;

    }

    private static boolean useOnHeroBack(Entity e, Action a, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        Entity[] aux = new Entity[2];
        aux[0] = b.getFromPosition(Battle.Position.LEFT_BACK_TOP);
        aux[1] = b.getFromPosition(Battle.Position.LEFT_BACK_BOTTOM);

        double r = Math.random();

        if (r <= 0.5 && !(aux[0] instanceof PlaceHolder)){
            use(b, e, a, aux[0]);
        } else if (r > 0.5 && !(aux[1] instanceof PlaceHolder)) {
            use(b, e, a, aux[1]);
        } else {
            return false;
        }

        return true;
    }

    private static boolean useOnCreatureFront(Entity e, Action a, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        Entity[] aux = new Entity[2];
        aux[0] = b.getFromPosition(Battle.Position.RIGHT_FRONT_TOP);
        aux[1] = b.getFromPosition(Battle.Position.RIGHT_FRONT_BOTTOM);

        double r = Math.random();

        if (r <= 0.5 && !(aux[0] instanceof PlaceHolder)){
            use(b, e, a, aux[0]);
        } else if (r > 0.5 && !(aux[1] instanceof PlaceHolder)) {
            use(b, e, a, aux[1]);
        } else {
            return false;
        }

        return true;
    }

    private static boolean useOnCreatureBack(Entity e, Action a, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        Entity[] aux = new Entity[3];
        aux[0] = b.getFromPosition(Battle.Position.RIGHT_BACK_TOP);
        aux[1] = b.getFromPosition(Battle.Position.RIGHT_BACK_MID);
        aux[2] = b.getFromPosition(Battle.Position.RIGHT_BACK_BOTTOM);

        double r = Math.random();

        if (r <= 0.33 && !(aux[0] instanceof PlaceHolder)){
            use(b, e, a, aux[0]);
        } else if (r < 0.66 && !(aux[1] instanceof PlaceHolder)) {
            use(b, e, a, aux[1]);
        } else if (!(aux[2] instanceof PlaceHolder)){
            use(b, e, a, aux[2]);
        } else {
            return false;
        }

        return true;
    }

    private static void useOnSelf(Entity e, Action a, Battle b) throws InvalidTargetException, InvalidActionException, OutOfRangeException, NotEnoughManaException {

        use(b, e, a, e);
    }

    private static boolean useOnRandomEmpty(Entity e, Action a, Battle b) throws InvalidTargetException, NotEnoughManaException, OutOfRangeException, InvalidActionException{

        Entity[] aux = b.getEnemies();
        double r = Math.random();
        double f = 1 / (double) aux.length;

        for (int i = 1; i <= aux.length; i++){

            if (r < f*i && aux[i-1] instanceof PlaceHolder){

                use(b, e, a, aux[i-1]);
                return true;

            }

        }

        return false;
    }

    private static Entity[] heroesOnFront(Battle b){
        Entity[] aux = new Entity[2];

        aux[0] = b.getFromPosition(Battle.Position.LEFT_FRONT_TOP);
        aux[1] = b.getFromPosition(Battle.Position.LEFT_FRONT_BOTTOM);

        return aux;
    }

    private static Entity[] creaturesOnFront(Battle b) {
        Entity[] aux = new Entity[2];

        aux[0] = b.getFromPosition(Battle.Position.RIGHT_FRONT_TOP);
        aux[1] = b.getFromPosition(Battle.Position.RIGHT_FRONT_BOTTOM);

        return aux;
    }

    private static Entity[] creaturesOnBack(Battle b) {
        Entity[] aux = new Entity[3];

        aux[0] = b.getFromPosition(Battle.Position.RIGHT_BACK_TOP);
        aux[1] = b.getFromPosition(Battle.Position.RIGHT_BACK_MID);
        aux[2] = b.getFromPosition(Battle.Position.RIGHT_BACK_BOTTOM);

        return aux;
    }
}
