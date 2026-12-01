package game.entities.effects;

import game.entities.Entity;
import game.levels.Battle;

public class RegenHealth extends PotionEffect{

    public RegenHealth(int duration, int amount) {
        super(duration, amount);

        this.name = "Regenerate Health";
    }

    @Override
    public boolean set(Battle b, Entity e) {
        e.takeDamage(-1 * this.power);
        return true;
    }

    @Override
    public boolean apply(Battle b, Entity e) {
        e.takeDamage(-1 * this.power);
        return true;
    }

    @Override
    public void unset(Battle b, Entity e) {

    }
}
