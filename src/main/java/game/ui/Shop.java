package game.ui;

import java.util.ArrayList;

import game.items.*;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import game.entities.Stats;
import game.exceptions.InventoryFullException;
import game.exceptions.NotEnoughGoldException;

@Route(value = "shop", layout = MainLayout.class)
public class Shop extends VerticalLayout {

    private static int gold = 1000;
    private static final ArrayList<Item> stock = new ArrayList<>();

    public Shop(){
        add(new H2("Shop"));
        add(new Paragraph("Gold: " + gold));
        add(createShopGrid());    
    }

    private static void initializeStock(){
        if(!stock.isEmpty()) return;

        //weapons class order
        //Knight
        //Archer
        //Mage
        //Cleric

        //rarity 1 weapons
        stock.add(new Weapon("Steel Sword",         80,  new Stats(40, 2, 2, 5),     1)); // Warrior
        stock.add(new Weapon("Hunter's Longbow",    80,  new Stats(5, 40, 2, 2),     1)); // Archer
        stock.add(new Weapon("Apprentice's Rod",    80,  new Stats(2, 2, 40, 5),     1)); // Mage
        stock.add(new Weapon("Blessed Mace",        80,  new Stats(2, 2, 5, 40),     1)); // Cleric
        //armors in general
        stock.add(new Armor("Chainmail Armor", 40, new Stats(8,8,2,2) , 1));
        stock.add(new Armor("Firewall Mail", 120, new Stats(12,12,6,6) , 2));
        stock.add(new Armor("Immutable Plate", 350, new Stats(16,16,8,8) , 3));
        //talismans in general
        stock.add(new Amulet("Copper Pendant",         60,  new Stats(4, 4, 16, 16),   1));
        stock.add(new Amulet("Sapphire Talisman",      150, new Stats(6, 6, 22, 22),   2));
        stock.add(new Amulet("Wolf Fang Necklace",     150, new Stats(22, 22, 6, 6),   2));
        stock.add(new Amulet("Stack Overflow Pendant", 350, new Stats(10, 10, 30, 30), 3));
        stock.add(new Amulet("Overclock Core",         350, new Stats(30, 30, 10, 10), 3));
        //rarity 2 weapons
        stock.add(new Weapon("Knight's Greatsword", 180, new Stats(70, 4, 4, 10),    2)); // Warrior
        stock.add(new Weapon("Elven Recurve Bow",   180, new Stats(10, 70, 4, 4),    2)); // Archer
        stock.add(new Weapon("Crystal Staff",       180, new Stats(4, 4, 70, 10),    2)); // Mage
        stock.add(new Weapon("Templar's Mace",                180, new Stats(4, 4, 10, 70),    2)); // Cleric
        //rarity 3 weapons
        stock.add(new Weapon("Blue Screen Executioner",  400, new Stats(110, 6, 6, 20),   3)); // Warrior
        stock.add(new Weapon("Zero-Day Bow",        400, new Stats(20, 110, 6, 6),   3)); // Archer
        stock.add(new Weapon("Lambda Scepter",      400, new Stats(6, 6, 110, 20),   3)); // Mage
        stock.add(new Weapon("Sudo Hammer",         400, new Stats(6, 6, 20, 110),   3)); // Cleric

        //gold price needs to be discussed depending how much of it is gaind after victory/loss in battles
    }

    private static Grid<Item> createShopGrid(){
        Grid<Item> grid = new Grid<>(Item.class, false);

        grid.addColumn(Item::getName).setHeader("Name");
        grid.addColumn(Item::getType).setHeader("Type").setSortable(true);
        grid.addColumn(Item::getValue).setHeader("Price").setSortable(true);

        grid.addComponentColumn(item -> {
            Button buy = new Button("Buy");
            buy.addClickListener(e -> buyItem(item));
            return buy;
        }).setHeader("");
            
        initializeStock();
        grid.setItems(stock);
        return grid;
    } 

    private static void buyItem(Item item){
        try{
            removeGold(item.getValue());
            Inventory.addToInventory(item);
            Notification.show("Bought " + item.getName());
        } catch (NotEnoughGoldException | InventoryFullException e){
            Notification.show(e.getMessage());
        }
    }

    public static int getGold(){
        return gold;
    }

    public static void addGold(int g) throws NotEnoughGoldException {

        if (gold + g < 0){
            throw new NotEnoughGoldException();
        }

        gold += g;
    }

    public static void removeGold(int g) throws NotEnoughGoldException {
        addGold(-1 * g);
    }
}
