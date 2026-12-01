package game.items;

import game.entities.Stats;
import game.entities.effects.Effect;

public class Amulet extends Gear {

    public Amulet(String name, int value, Stats bonuses, int rarity){

        super(name, value, bonuses, rarity);

    }

    public String getType() {
        return "Amulet";
    }

    public Gear clone() {

        Amulet clone = new Amulet(this.getName(), this.getValue(), this.getBonuses(), this.getRarity());
        clone.description = this.description;

        return clone;
    }
}
