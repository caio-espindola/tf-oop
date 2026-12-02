package game.levels;

import game.entities.Entity;
import game.entities.PlaceHolder;
import game.entities.Stats;
import game.entities.creatures.Goblin;
import game.entities.creatures.Skeleton;
import game.items.Armor;
import game.items.Item;
import game.items.Weapon;

import java.util.ArrayList;

public class Mission {

    private ArrayList<Entity> enemies;
    private String name;
    private ArrayList<Item> rewards;
    private int gold_reward, xp_reward;

    public Mission(String name, ArrayList<Entity> enemies, ArrayList<Item> rewards, int goldReward, int xpReward){

        this.name = name;
        this.enemies = enemies;
        this.rewards = rewards;

        gold_reward = goldReward;
        xp_reward = xpReward;
    }

    public static Mission[] getAllMissions() {

        Mission[] m = new Mission[1];

        ArrayList<Entity> ar0 = new ArrayList<>();

        ar0.add(new Goblin(50, 10, 20, 1, 1));
        ar0.add(new Goblin(50, 10, 20, 1, 2));
        ar0.add(new Goblin(50, 10, 20, 1, 3));
        ar0.add(new Skeleton(60, 15, 30, 1));
        ar0.add(new PlaceHolder());

        ArrayList<Item> ir = new ArrayList<>();

        ir.add(new Weapon("Steel Sword", 80, new Stats(40, 2, 2, 5), 1));
        ir.add(new Armor("Chainmail Armor", 40, new Stats(8,8,2,2) , 1));

        m[0] = new Mission("Goblin Cave", ar0, ir, 50, 100);

        return m;

    }

    public ArrayList<Entity> getEnemies() {
        return this.enemies;
    }

    public String getName(){
        return this.name;
    }

    public ArrayList<Item> getRewards() {
        return this.rewards;
    }

    public int getGoldReward() {
        return this.gold_reward;
    }

    public int getXPReward() {
        return this.xp_reward;
    }
}
