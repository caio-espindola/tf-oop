package game.levels;

import game.entities.Entity;
import game.entities.PlaceHolder;
import game.entities.Stats;
import game.entities.creatures.*;
import game.items.Amulet;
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

        Mission[] m = new Mission[4];

        ArrayList<Entity> ar0 = new ArrayList<>();
        ArrayList<Item> ir0 = new ArrayList<>();
        ArrayList<Entity> ar1 = new ArrayList<>();
        ArrayList<Item> ir1 = new ArrayList<>();
        ArrayList<Entity> ar2 = new ArrayList<>();
        ArrayList<Item> ir2 = new ArrayList<>();
        ArrayList<Entity> ar3 = new ArrayList<>();
        ArrayList<Item> ir3 = new ArrayList<>();

        // GOBLIN CAVE

        ar0.add(new Goblin(50, 10, 20, 1, 1));
        ar0.add(new Goblin(50, 10, 20, 1, 2));
        ar0.add(new Goblin(50, 10, 20, 1, 3));
        ar0.add(new Skeleton(60, 15, 30, 1));
        ar0.add(new PlaceHolder());

        ir0.add(new Weapon("Steel Sword", 80, new Stats(40, 2, 2, 5), 1));
        ir0.add(new Armor("Chainmail Armor", 40, new Stats(8,8,2,2) , 1));

        // SKELETON CRYPT

        ar1.add(new Skeleton(60, 15, 30, 1, 1));
        ar1.add(new Skeleton(100, 15, 30, 2, 2));
        ar1.add(new Goblin(50, 10, 20, 1, 1));
        ar1.add(new Goblin(50, 10, 20, 1, 2));
        ar1.add(new Rogue(100, 20, 50, 2));

        ir1.add(new Amulet("Sapphire Talisman", 150, new Stats(6, 6, 22, 22), 2));
        ir1.add(new Armor("Firewall Mail", 120, new Stats(12,12,6,6) , 2));

        // DRAGON'S LAIR

        ar2.add(new Skeleton(60, 15, 30, 1, 1));
        ar2.add(new Skeleton(60, 15, 30, 1, 2));
        ar2.add(new Rogue(100, 20, 50, 2));
        ar2.add(new Dragon(200, 75, 80, 3));
        ar2.add(new PlaceHolder());

        ir2.add(new Weapon("Knight's Greatsword", 180, new Stats(70, 4, 4, 10), 2));
        ir2.add(new Armor("Immutable Plate", 350, new Stats(16,16,8,8) , 3));
        ir2.add(new Amulet("Stack Overflow Pendant", 350, new Stats(10, 10, 30, 30), 3));

        // HEAP DUNGEON

        ar3.add(new Dragon(150, 55, 60, 2, 1));
        ar3.add(new Dragon(150, 55, 60, 2, 2));
        ar3.add(new Skeleton(120, 20, 50, 3, 1));
        ar3.add(new Lich(300, 200, 100, 3));
        ar3.add(new Skeleton(120, 20, 50, 3, 2));

        ir3.add(new Weapon("Lambda Scepter", 400, new Stats(6, 6, 110, 20), 3));

        m[0] = new Mission("Goblin Cave", ar0, ir0, 50, 100);
        m[1] = new Mission("Skeleton Crypt", ar1, ir1, 100, 100);
        m[2] = new Mission("Dragon's Lair", ar2, ir2, 150, 100);
        m[3] = new Mission("Heap Dungeon", ar3, ir3, 300, 300);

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
