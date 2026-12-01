package game.items;

import game.entities.Entity;
import game.entities.effects.Effect;
import game.entities.effects.PotionEffect;
import game.ui.Inventory;

public class Potion extends Item implements Consumable {

    protected PotionEffect effect;

    public Potion(String name, int value, PotionEffect effect){

        super(name, value);

        this.effect = effect;

    }

    public String getType(){
        return "Potion";
    }

    public void consume(Entity e){

        e.addEffect(this.effect);
        Inventory.removeFromInventory(this);

    }

    public Effect getEffect(){
        return this.effect;
    }

}
