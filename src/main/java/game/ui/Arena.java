package game.ui;

import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.listbox.MultiSelectListBox;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.shared.Registration;
import game.entities.Entity;
import game.entities.PlaceHolder;
import game.entities.actions.Action;
import game.entities.creatures.Creature;
import game.entities.creatures.CreatureAI;
import game.entities.heroes.Hero;
import game.exceptions.GameException;
import game.exceptions.InvalidActionException;
import game.exceptions.InvalidTargetException;
import game.exceptions.NotEnoughManaException;
import game.exceptions.OutOfRangeException;
import game.levels.Battle;
import game.levels.Mission;

import java.util.ArrayList;

//Battle arena
@Route(value = "arena", layout = MainLayout.class)
public class Arena extends VerticalLayout {

    private static Select<Mission> mission_select = new Select<>();
    private static MultiSelectListBox<String> battle_log = new MultiSelectListBox<>();
    private static Button end_battle_button = new Button();
    private static HorizontalLayout battle_field;
    private static Button confirm_mission_button = new Button();
    private static Paragraph active_entity_text = new Paragraph();
    private static HorizontalLayout battle_interface = new HorizontalLayout();
    private static Select<Action> action_selector = new Select<>();
    private static Select<Entity> target_selector = new Select<>();
    private static Button action_button = new Button("Confirm Action");

    public static Avatar[] entity_avatars = new Avatar[9];
    public static ArrayList<Entity> entities;
    public static Mission current_mission;
    private static Battle battle;
    private static Entity active_entity;
    private static Paragraph[] hero_data;
    private static Paragraph[] enemy_data;

    // Components are static and shared, but a new Arena is created on every navigation.
    // Keep the listener registrations so the previous ones can be removed instead of piling up.
    private static final ArrayList<Registration> listeners = new ArrayList<>();

    public Arena() {
        listeners.forEach(Registration::remove);
        listeners.clear();

        add(new H2("Arena"));

        mission_select.setLabel("Select Mission:");
        mission_select.setItems(Mission.getAllMissions());
        mission_select.setItemLabelGenerator(i -> i.getName());
        listeners.add(mission_select.addValueChangeListener(vcl -> {
            current_mission = mission_select.getValue();
            confirm_mission_button.setEnabled(true);
        }));

        confirm_mission_button.setText("Confirm Mission");
        confirm_mission_button.setEnabled(false);
        listeners.add(confirm_mission_button.addClickListener(clickEvent -> {
            setupBattle(current_mission);
            Summary.setRewards(current_mission);
            startBattle();
        }));

        battle_log.setAriaLabel("Battle Log");
        battle_log.removeAll();
        battle_log.add(new Paragraph("Battle Begins"));

        end_battle_button.setText("End Battle");
        end_battle_button.setEnabled(false);
        listeners.add(end_battle_button.addClickListener(e -> {
            getUI().ifPresent(ui -> ui.navigate(Summary.class));
        }));

        for (int i = 0; i < 9; i++){
            entity_avatars[i] = new Avatar();
        }

        battle_field = createBattleField();
        battle_interface = createBattleInterface();

        add(mission_select, confirm_mission_button);
    }

    // SETUP

    private HorizontalLayout createBattleInterface() {

        HorizontalLayout bi = new HorizontalLayout();

        listeners.add(action_selector.addValueChangeListener(vcl -> {
            action_button.setEnabled(! target_selector.isEmpty());
        }));

        listeners.add(target_selector.addValueChangeListener(vcl -> {
            action_button.setEnabled(! action_selector.isEmpty());
        }));

        action_button.setEnabled(false);
        listeners.add(action_button.addClickListener(clickEvent -> {
            action(action_selector.getValue(), target_selector.getValue());
        }));

        action_selector.setLabel("Action");
        target_selector.setLabel("Target");

        bi.add(active_entity_text, action_selector, target_selector, action_button);

        return bi;

    }

    private static HorizontalLayout createBattleField() {

        // AVATARS

        HorizontalLayout bf = new HorizontalLayout();

        HorizontalLayout left = new HorizontalLayout();
        HorizontalLayout right = new HorizontalLayout();

        VerticalLayout left_back = new VerticalLayout();
        VerticalLayout left_front = new VerticalLayout();
        VerticalLayout right_back = new VerticalLayout();
        VerticalLayout right_front = new VerticalLayout();

        left_back.add(entity_avatars[0], entity_avatars[1]);
        left_front.add(entity_avatars[2], entity_avatars[3]);

        right_back.add(entity_avatars[4], entity_avatars[5], entity_avatars[6]);
        right_front.add(entity_avatars[7], entity_avatars[8]);

        left_back.setJustifyContentMode(JustifyContentMode.CENTER);
        left_front.setJustifyContentMode(JustifyContentMode.CENTER);
        right_back.setJustifyContentMode(JustifyContentMode.CENTER);
        right_front.setJustifyContentMode(JustifyContentMode.CENTER);

        left.add(left_back, left_front);
        right.add(right_front, right_back);

        bf.add(left, right);

        // STATS

        HorizontalLayout sf = new HorizontalLayout();
        VerticalLayout hero_f = new VerticalLayout();
        VerticalLayout enemy_f = new VerticalLayout();

        hero_data = new Paragraph[4];
        enemy_data = new Paragraph[5];

        for (int i = 0; i < 4; i++){
            hero_data[i] = new Paragraph();
            hero_data[i].setMaxWidth("400px");
            hero_f.add(hero_data[i]);
        }

        for (int i = 0; i < 5; i++){
            enemy_data[i] = new Paragraph();
            enemy_data[i].setWidth("400px");
            enemy_f.add(enemy_data[i]);
        }

        hero_f.setJustifyContentMode(JustifyContentMode.CENTER);
        enemy_f.setJustifyContentMode(JustifyContentMode.CENTER);

        sf.add(hero_f, enemy_f);

        bf.add(sf);

        return bf;
    }

    private static void setupBattle(Mission currentMission) {

        // AVATARS

        ArrayList<Hero> heroes = Guild.getHeroes();
        ArrayList<Entity> enemies = currentMission.getEnemies();

        ArrayList<Entity> aux = new ArrayList<>(heroes);
        aux.addAll(enemies);

        for (int i = 0; i < 9; i++){
            setAvatarAtPos(aux.get(i), Battle.Position.atIndex(i));
        }

        entities = aux;

        target_selector.setItems(entities);

        // STATS

        updateStats();
    }

    // BATTLE

    private void startBattle() {

        removeAll();
        add(new H2("Battle"));

        add(battle_field,
                battle_interface,
                end_battle_button,
                battle_log);

        battle = new Battle();

        for (int i = 0; i < 9; i++){
            boolean success = battle.add(entities.get(i), Battle.Position.atIndex(i));
            System.out.println("Add " + entities.get(i) + " success: " + success);
        }

        battle.start();

        setActiveEntity(entities.get(0));

    }

    public boolean action(Action action, Entity target) {

        boolean result = false;

        if (action == null || target == null){
            Notification notif = Notification.show("Select an action and a target.");
            notif.setPosition(Notification.Position.MIDDLE);
            return false;
        }

        try {

            result = action.act(battle, active_entity, target);
        
            String success = result ? "successful." : "unsuccessful.";

            log(active_entity.getName() + " used " + action.name + " on " + target.getName() + " and was " + success);

            battle.passActive();

        } catch (GameException e){

            Notification notif = Notification.show(e.getMessage());
            notif.setPosition(Notification.Position.MIDDLE);

        } catch (Exception e){

            Notification notif = Notification.show("Unknown Error: " + e.getMessage());
            notif.setPosition(Notification.Position.MIDDLE);
            notif.setDuration(10000);

        }

        updateStats();

        return result;
    }

    public static void updateStats(){

        for (int i = 0; i < 4; i++){
            Entity e = entities.get(i);

            if (e instanceof PlaceHolder){
                continue;
            }

            hero_data[i].setText(e.getName() + ": HP: " + e.getCurrentHP() + "/" + e.getMaxHP() + " Mana: " + e.getCurrentMana() + "/" + e.getMaxMana());
        }

        for (int i = 0; i < 5; i++){
            Entity e = entities.get(i + 4);

            if (e instanceof PlaceHolder){
                continue;
            }

            enemy_data[i].setText(e.getName() + ": HP: " + e.getCurrentHP() + "/" + e.getMaxHP() + " Mana: " + e.getCurrentMana() + "/" + e.getMaxMana());
        }

    }

    public static void enableEnd(boolean victory) {
        end_battle_button.setEnabled(true);
        Summary.setVictory(victory);
    }

    // TOOLS

    public static void setActiveEntity(Entity e){
        active_entity = e;

        active_entity_text.setText("Active Entity: " + e.getName());

        for (Avatar a : entity_avatars) {
            if (a.getName().equals(e.getName())) {
                a.setColorIndex(2);
            } else {
                a.setColorIndex(0);
            }
        }

        if (e instanceof Creature) {

                try {
                    CreatureAI.act(e, battle);
                    battle.passActive();
                } catch (Exception ex) {
                    Notification.show(ex.getMessage());
                }

        } else {

            action_selector.setItems(e.action());

        }
    }

    public static void setAvatarAtPos(Entity e, Battle.Position p){

        if (p.onLeft() && e instanceof Creature){
            return;
        } else if (p.onRight() && e instanceof Hero){
            return;
        }

        int index = p.ordinal();

        if (e instanceof PlaceHolder){
            entity_avatars[index].setAbbreviation(" ");
            entity_avatars[index].setName(Battle.Position.atIndex(index).toString());
            ((PlaceHolder) e).setName(entity_avatars[index].getName());
        } else {
            entity_avatars[index].setName(e.getName());
        }

    }

    public static void log(String msg){

        battle_log.add(new Paragraph(msg));

    }
}
