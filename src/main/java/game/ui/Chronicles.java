package game.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import game.entities.Entity;
import game.entities.PlaceHolder;
import game.entities.heroes.Hero;
import game.levels.Mission;

//Guild chronicles: stats and battle history
@Route(value = "chronicles", layout = MainLayout.class)
public class Chronicles extends VerticalLayout {

    private static int wins, losses;
    private static Grid<BattleResult> grid = new Grid<>();
    private static ArrayList<BattleResult> history = new ArrayList<>();

    public static class BattleResult {


        public String name;
        public String result;
        public int enemy_count;
        public double enemy_avg_lvl;

        public BattleResult(Mission m, boolean r){

            this.name = m.getName();
            this.enemy_count = (int) Stream.of(m.getEnemies().toArray(new Entity[0])).filter(e -> !(e instanceof PlaceHolder)).count();
            this.enemy_avg_lvl = Stream.of(m.getEnemies().toArray(new Entity[0])).filter(e -> !(e instanceof PlaceHolder)).mapToInt(e -> e.getLevel()).sum() / (double) enemy_count;
            this.result = r? "Victory" : "Defeat";

        }

        public BattleResult(String name, String result, int enemy_count, double enemy_avg_lvl) {
            this.name = name;
            this.result = result;
            this.enemy_count = enemy_count;
            this.enemy_avg_lvl = enemy_avg_lvl;
        }

        public String getName() {
            return name;
        }

        public String getResult() {
            return result;
        }

        public int getEnemyCount() {
            return enemy_count;
        }

        public double getEnemyAvgLvl() {
            return enemy_avg_lvl;
        }


    }

    public static void log(Mission currentMission, boolean victory) {

        BattleResult br = new BattleResult(currentMission, victory);
        history.add(br);

    }

    public static void log(BattleResult br){
        history.add(br);
    }

    public static ArrayList<BattleResult> getHistory(){
        return history;
    }

    public Chronicles() {
        add(new H2("Crônicas da Guilda"));

        add(new Paragraph("Average Hero Level: " + averageLevel()));
        add(new Paragraph("Total Gold in Guild: " + Shop.getGold()));
        add(new Paragraph("Winrate: " + winRate()*100 + "%"));

        grid.addColumn(BattleResult::getName).setHeader("Mission");
        grid.addColumn(BattleResult::getResult).setHeader("Result");
        grid.addColumn(BattleResult::getEnemyCount).setHeader("Enemies");
        grid.addColumn(BattleResult::getEnemyAvgLvl).setHeader("Average Enemy Level");

        grid.setItems(history);

        add(grid);
    }

    private static double averageLevel(){
        Hero[] aux = Guild.getHeroes().toArray(new Hero[0]);

        return Stream.of(aux).mapToDouble(f -> f.getLevel() / 4.0).sum();
    }

    private static double winRate(){
        return wins / ((double) wins + losses);
    }
}
