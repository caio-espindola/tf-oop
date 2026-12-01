package game.items;

import game.entities.Stats;
import game.entities.effects.Effect;

public abstract class Gear extends Item implements Equippable{
    
    protected Stats bonuses;
    protected int rarity;

    public Gear(String name, int value, Stats bonuses, int rarity){

        super(name, value);

        this.bonuses = bonuses;
        this.rarity = rarity;

    }

    public Stats getBonuses(){
        return this.bonuses;
    }

    public int getRarity() {
        return this.rarity;
    }

    public abstract Gear clone();
}
