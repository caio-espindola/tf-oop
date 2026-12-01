package game.entities.effects;

import game.entities.Entity;
import game.levels.Battle;

public class RegenMana extends PotionEffect{

    public RegenMana(int duration, int amount) {
        super(duration, amount);

        this.name = "Regenerate Mana";
    }

    @Override
    public boolean set(Battle b, Entity e) {
        e.setCurrentMana(e.getCurrentMana() + this.power);
        return true;
    }

    @Override
    public boolean apply(Battle b, Entity e) {
        e.setCurrentMana(e.getCurrentMana() + this.power);
        return true;
    }

    @Override
    public void unset(Battle b, Entity e) {

    }
}