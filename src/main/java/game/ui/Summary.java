package game.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.listbox.MultiSelectListBox;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import game.entities.heroes.Hero;
import game.exceptions.NotEnoughGoldException;
import game.items.Item;
import game.levels.Mission;

import java.util.ArrayList;

//Most combat summary, show how much gold and items were rewarded
@Route(value = "summary", layout = MainLayout.class)
public class Summary extends VerticalLayout {

    private static ArrayList<Item> rewards = new ArrayList<Item>();
    private static int gold_reward, xp_reward;
    public static boolean victory;

    public Summary() {
        add(new H2("Battle Summary"));

        VerticalLayout summary = new VerticalLayout();

        MultiSelectListBox<String> item_summary = new MultiSelectListBox<>();
        item_summary.add(new Paragraph("Items Gained:"));

        if (rewards == null){
            System.out.println("NULL REWARDS");
            rewards = new ArrayList<Item>();
        }

        for (Item i : rewards){
            item_summary.add(new Paragraph(i.getName()));
        }

        Paragraph gold = new Paragraph("Gold Gained: " + gold_reward);
        Paragraph xp = new Paragraph("XP Gained: " + xp_reward);

        add(summary, gold, xp);

        add(new Button("Return to Guild Hall", e -> {
            applyRewards();
            resetRewards();
            Guild.reviveAll();
            Chronicles.log(Arena.current_mission, victory);
            getUI().ifPresent(ui -> ui.navigate(Guild.class));
        }));
    }

    public static void setVictory(boolean victory) {
        victory = victory;

        if (!victory){
            resetRewards();
        }
    }

    private static void resetRewards() {

        rewards = null;
        gold_reward = 0;
        xp_reward = 0;

    }

    public static void applyRewards(){

        ArrayList<Hero> aux = Guild.getHeroes();

        if (rewards != null){
            for (Item i : rewards){
                Inventory.addToInventory(i);
        }}

        try {
            Shop.addGold(gold_reward);
        } catch (NotEnoughGoldException e) {
            Notification.show("this will never actually happen");
        }

        for (Hero h : aux){
            h.addXP(xp_reward);
        }
    }


    public static void setRewards(Mission m){

        rewards = m.getRewards();
        gold_reward = m.getGoldReward();
        xp_reward = m.getXPReward();

    }
}
