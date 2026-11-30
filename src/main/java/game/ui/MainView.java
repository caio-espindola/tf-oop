package game.ui;

//import javax.swing.GroupLayout.Alignment;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import game.entities.Stats;
import game.entities.effects.Effect;
import game.entities.heroes.*;
import game.exceptions.InventoryFullException;
import game.exceptions.PersistenceException;
import game.items.*;
import game.levels.Mission;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;


// Main menu
@Route("") //keep it blank for the default "localhost" be the menu
public class MainView extends VerticalLayout {
    public MainView() {
        setAlignItems(Alignment.CENTER);

        //add(new H1("Cronicas de Javária"));
        H1 titulo = new H1("Cronicas de Javária");
        titulo.getStyle().set("margin-bottom", "3rem");
        add(titulo);
        add(new Button("New Game", e -> getUI().ifPresent(ui -> ui.navigate(Gate.class))));
        add(new Button("Load Game", e -> loadGame()));
        add(new Button("Save Game", e -> saveGame()));
        add(new Button("Options ", e -> add("Opções")));
    }

    private static void saveGame(){

        Hero[] heroes = new Hero[4];
        Chronicles.BattleResult[] history = Chronicles.getHistory().toArray(new Chronicles.BattleResult[0]);
        Item[] items = Inventory.getItems().toArray(new Item[0]);

        for (int i = 0; i < 4; i++){

            heroes[i] = Guild.getHeroes().get(i).clone();

        }

        try (FileWriter save = new FileWriter("../../../../../gamedata/data.sv")){

            save.write("heroes");

            for (Hero h : heroes){

                Weapon w = (Weapon) h.unequip(new Weapon(null, 0, null, 0, null));
                Armor a = (Armor) h.unequip(new Armor(null, 0, null, 0, null));
                Amulet m = (Amulet) h.unequip(new Amulet(null, 0, null, 0, null));
                Gear[] gear = {w, a, m};

                Stats s = h.getStats();

                save.write(h.getName() + ";"
                            + h.getLevel() + ";"
                            + h.getLevelUpsAvailable() + ";"
                            + h.getXP() + ";"
                            + h.getMaxHP() + ";"
                            + h.getMaxMana() + ";"
                            + h.getDefense() + ";"
                            + s.getSTR() + ";"
                            + s.getDEX() + ";"
                            + s.getINT() + ";"
                            + s.getPIE()
                            );

                for (int i = 0; i < 3; i++){
                    save.write(gear[i].getName() + ";"
                            + gear[i].description  + ";"
                            + gear[i].getValue() + ";"
                            + gear[i].getBonuses().getSTR() + ";"
                            + gear[i].getBonuses().getDEX() + ";"
                            + gear[i].getBonuses().getINT() + ";"
                            + gear[i].getBonuses().getPIE() + ";"
                            + gear[i].getRarity() + ";"
                            + gear[i].getTrait().getName()
                    );
                }
            }

            save.write("history");

            for (Chronicles.BattleResult b : history){

                save.write(b.getName() + ";"
                            + b.getResult() + ";"
                            + b.getEnemyCount() + ";"
                            + b.getEnemyAvgLvl()
                );
            }

            save.write("inventory");

            for (Item i : items){

                if (i instanceof Gear){

                    save.write(i.getType() + ";"
                            + i.getName() + ";"
                            + i.description  + ";"
                            + i.getValue() + ";"
                            + ((Gear) i).getBonuses().getSTR() + ";"
                            + ((Gear) i).getBonuses().getDEX() + ";"
                            + ((Gear) i).getBonuses().getINT() + ";"
                            + ((Gear) i).getBonuses().getPIE() + ";"
                            + ((Gear) i).getRarity() + ";"
                            + ((Gear) i).getTrait().getName()
                    );

                } else if (i instanceof Potion){

                }
            }

            save.write("gold");
            save.write(Shop.getGold());

            Notification notif = Notification.show("Game saved successfully");
            notif.setPosition(Notification.Position.MIDDLE);

        } catch (Exception e) {

            Notification notif = Notification.show("An Error occurred during save: " + e.getMessage());
            notif.setPosition(Notification.Position.MIDDLE);
            notif.setDuration(15000);

        }

    }

    private static void loadGame(){

        File save = new File("../../../../../gamedata/data.sv");

        Hero[] heroes = new Hero[4];

        try (Scanner input = new Scanner(save)){

            if (! input.nextLine().equals("heroes")){
                throw new PersistenceException("Heroes not found");
            }

            String[] l_tok;
            Gear[] gear;
            Stats aux;

            // WARRIOR

            l_tok = input.nextLine().split("[;]");

            heroes[0] = new Warrior(Integer.parseInt(l_tok[4]), Integer.parseInt(l_tok[5]), Integer.parseInt(l_tok[6]), Integer.parseInt(l_tok[1]));
            aux = new Stats(Integer.parseInt(l_tok[7]), Integer.parseInt(l_tok[8]), Integer.parseInt(l_tok[9]), Integer.parseInt(l_tok[10]));
            heroes[0].setLevelUpsAvailable(Integer.parseInt(l_tok[2]));
            heroes[0].addXP(Integer.parseInt(l_tok[3]));

            gear = parseGear(input.nextLine(), input.nextLine(), input.nextLine());
            for (int i = 0; i < 3; i++){heroes[0].equip(gear[i]);}

            // ARCHER

            l_tok = input.nextLine().split("[;]");

            heroes[1] = new Archer(Integer.parseInt(l_tok[4]), Integer.parseInt(l_tok[5]), Integer.parseInt(l_tok[6]), Integer.parseInt(l_tok[1]));
            aux = new Stats(Integer.parseInt(l_tok[7]), Integer.parseInt(l_tok[8]), Integer.parseInt(l_tok[9]), Integer.parseInt(l_tok[10]));
            heroes[1].setLevelUpsAvailable(Integer.parseInt(l_tok[2]));
            heroes[1].addXP(Integer.parseInt(l_tok[3]));

            gear = parseGear(input.nextLine(), input.nextLine(), input.nextLine());
            for (int i = 0; i < 3; i++){heroes[1].equip(gear[i]);}

            // MAGE

            l_tok = input.nextLine().split("[;]");

            heroes[2] = new Mage(Integer.parseInt(l_tok[4]), Integer.parseInt(l_tok[5]), Integer.parseInt(l_tok[6]), Integer.parseInt(l_tok[1]));
            aux = new Stats(Integer.parseInt(l_tok[7]), Integer.parseInt(l_tok[8]), Integer.parseInt(l_tok[9]), Integer.parseInt(l_tok[10]));
            heroes[2].setLevelUpsAvailable(Integer.parseInt(l_tok[2]));
            heroes[2].addXP(Integer.parseInt(l_tok[3]));

            gear = parseGear(input.nextLine(), input.nextLine(), input.nextLine());
            for (int i = 0; i < 3; i++){heroes[2].equip(gear[i]);}

            Inventory.clear();

            // CLERIC

            l_tok = input.nextLine().split("[;]");

            heroes[3] = new Cleric(Integer.parseInt(l_tok[4]), Integer.parseInt(l_tok[5]), Integer.parseInt(l_tok[6]), Integer.parseInt(l_tok[1]));
            aux = new Stats(Integer.parseInt(l_tok[7]), Integer.parseInt(l_tok[8]), Integer.parseInt(l_tok[9]), Integer.parseInt(l_tok[10]));
            heroes[3].setLevelUpsAvailable(Integer.parseInt(l_tok[2]));
            heroes[3].addXP(Integer.parseInt(l_tok[3]));

            gear = parseGear(input.nextLine(), input.nextLine(), input.nextLine());
            for (int i = 0; i < 3; i++){heroes[3].equip(gear[i]);}

            Inventory.clear();

            // HISTORY

            if (! input.nextLine().equals("history")){
                throw new PersistenceException("History not found");
            }

            String line = " ";

            while (! line.equals("inventory")){
                line = input.nextLine();

                l_tok = line.split("[;]");

                Chronicles.BattleResult br = new Chronicles.BattleResult(l_tok[0], l_tok[1], Integer.parseInt(l_tok[2]), Integer.parseInt(l_tok[3]));

                Chronicles.log(br);
            }

            // INVENTORY

            while (! line.equals("gold")){
                line = input.nextLine();

                Item i = parseItem(line);
                Inventory.addToInventory(i);
            }

            Shop.addGold(Integer.parseInt(input.nextLine()));


        } catch (PersistenceException e) {

            throw new RuntimeException(e);

        } catch (InventoryFullException e){

            Inventory.clear();
            loadGame(); // Causes stack overflow if the savefile is manually altered to have more than 10 items

        } catch (Exception e){

            Notification notif = Notification.show(e.getMessage());
            notif.setPosition(Notification.Position.MIDDLE);
            notif.setDuration(15000);
        }

    }

    private static Item parseItem(String line) {

        String[] l_tok = line.split("[;]");

        Item i = null;
        Effect e;
        Stats s;

        if (l_tok[0].equals("Weapon")){

            s = new Stats(Integer.parseInt(l_tok[4]), Integer.parseInt(l_tok[5]), Integer.parseInt(l_tok[6]), Integer.parseInt(l_tok[7]));
            e = parseEffect(l_tok[9]);
            i = new Weapon(l_tok[1], Integer.parseInt(l_tok[3]), s, Integer.parseInt(l_tok[8]), e);
            i.description = l_tok[2];

        } else if (l_tok[0].equals("Armor")){

            s = new Stats(Integer.parseInt(l_tok[4]), Integer.parseInt(l_tok[5]), Integer.parseInt(l_tok[6]), Integer.parseInt(l_tok[7]));
            e = parseEffect(l_tok[9]);
            i = new Armor(l_tok[1], Integer.parseInt(l_tok[3]), s, Integer.parseInt(l_tok[8]), e);
            i.description = l_tok[2];

        } else if (l_tok[0].equals("Amulet")){

            s = new Stats(Integer.parseInt(l_tok[4]), Integer.parseInt(l_tok[5]), Integer.parseInt(l_tok[6]), Integer.parseInt(l_tok[7]));
            e = parseEffect(l_tok[9]);
            i = new Amulet(l_tok[1], Integer.parseInt(l_tok[3]), s, Integer.parseInt(l_tok[8]), e);
            i.description = l_tok[2];

        } else {

            i =

        }

        return i;
    }

    private static Effect parseEffect(String s) {

        // five bazillion parameter switch case

    }

    private static Gear[] parseGear(String s, String s1, String s2) {

        Gear[] gear = new Gear[3];

        gear[0] = (Weapon) parseItem(s);
        gear[1] = (Armor) parseItem(s1);
        gear[2] = (Amulet) parseItem(s2);

        return gear;

    }
}
