package game.entities.creatures;

import game.entities.Stats;
import game.entities.actions.Action;
import game.entities.actions.Attack;
import game.entities.actions.Block;
import game.entities.effects.Undying;

import java.util.ArrayList;

public class Skeleton extends Creature {

    protected Stats STARTING_STATS(int l){
        return new Stats(30*l, 30*l, 10*l, 0);
    }

    protected Action SKILLS(int i){
        switch (i){
            case 0:
                return new Attack();
            case 1:
                return new Block();
            default:
                return null;
        }
    }

    public Skeleton(int max_hp, int max_mana, int defense, int level){

        super(max_hp, max_mana, defense, level);

        this.name = "Syntax Skeleton";

        this.addEffect(new Undying(-1));

    }

    public Skeleton(int max_hp, int max_mana, int defense, int level, int index){

        super(max_hp, max_mana, defense, level);

        this.name = "Syntax Skeleton " + index;

        this.addEffect(new Undying(-1));

    }

}
