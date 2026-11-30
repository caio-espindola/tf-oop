package game.ui;

import java.util.ArrayList;
import java.util.List;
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

//Item shop: list items for sale and buy them with guild gold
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

        stock.add(new Weapon("Steel Sword", 80, new Stats(30, 10, 0, 0), 1, null));
        stock.add(new Armor("Chainmail Armor", 40, new Stats(15,15,0,0) , 1, null));
        stock.add(new Amulet("Ruby Amulet", 100, new Stats(0,0,20,20), 2, null ));
        //gold price needs to be discussed depending how much of it is gaind after victory/loss in battles
    }

    private static Grid<Item> createShopGrid(){
        Grid<Item> grid = new Grid<>(Item.class, false);

        grid.addColumn(Item::getName).setHeader("Name");
        grid.addColumn(Item::getType).setHeader("Type");
        grid.addColumn(Item::getValue).setHeader("Price").setSortable(true);
        grid.addComponentColumn(item -> {
            Button buy = new Button("Buy");
            buy.addClickListener(e -> buyItem(item)); //adicionar buyItem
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
            Notification.show("Bought "+item.getName());
        } catch (NotEnoughGoldException | InventoryFullException ex){
            Notification.show(ex.getMessage());
        }
    }

    public static int getGold(){
        return gold;
    }

    public static void addGold(int g) throws NotEnoughGoldException {

        if (gold + g < 0){
            throw new NotEnoughGoldException("Insufficient gold");
        }

        gold += g;
    }

    public static void removeGold(int g) throws NotEnoughGoldException {
        addGold(-1 * g);
    }
}
