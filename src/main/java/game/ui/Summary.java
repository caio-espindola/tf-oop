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

    private static ArrayList<Item> rewards = new ArrayList<>();
    private static int gold_reward, xp_reward;

    public Summary() {
        add(new H2("Battle Summary"));

        VerticalLayout summary = new VerticalLayout();

        MultiSelectListBox<String> item_summary = new MultiSelectListBox<>();
        item_summary.add(new Paragraph("Items Gained:"));

        for (Item i : rewards){
            item_summary.add(new Paragraph(i.getName()));
        }

        add(new Button("Voltar ao salão", e -> {
            applyRewards();
            resetRewards();
            getUI().ifPresent(ui -> ui.navigate(Guild.class));
        }));
    }

    private void resetRewards() {

        rewards = null;
        gold_reward = 0;
        xp_reward = 0;

    }

    public static void applyRewards(){

        ArrayList<Hero> aux = Guild.getHeroes();

        for (Item i : rewards){
            Inventory.addToInventory(i);
        }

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
