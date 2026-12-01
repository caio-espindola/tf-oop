package game.entities.effects;

public abstract class PotionEffect extends Effect{

    protected int power;

    public PotionEffect(int duration, int power) {
        super(duration);
        this.power = power;
    }

    public int getPower(){
        return this.power;
    }
}
