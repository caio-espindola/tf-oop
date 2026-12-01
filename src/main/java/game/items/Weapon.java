package game.items;

import game.entities.Stats;
import game.entities.effects.Effect;

public class Weapon extends Gear {

    public Weapon(String name, int value, Stats bonuses, int rarity){

        super(name, value, bonuses, rarity);

    }

    public Gear clone() {

        Weapon clone = new Weapon(this.getName(), this.getValue(), this.getBonuses(), this.getRarity());
        clone.description = this.description;

        return clone;
    }

    public String getType() {
        return "Weapon";
    }
}
