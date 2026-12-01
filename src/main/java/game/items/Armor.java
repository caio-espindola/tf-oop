package game.items;

import game.entities.Stats;
import game.entities.effects.Effect;

public class Armor extends Gear {

    public Armor(String name, int value, Stats bonuses, int rarity){

        super(name, value, bonuses, rarity);

    }

    public String getType() {
        return "Armor";
    }

    public Gear clone() {

        Armor clone = new Armor(this.getName(), this.getValue(), this.getBonuses(), this.getRarity());
        clone.description = this.description;

        return clone;
    }
}
