package game.entities;

import game.entities.actions.Action;
import game.levels.Battle;

import java.util.ArrayList;

public class PlaceHolder extends Entity{

    public PlaceHolder(String n) {
        super(0, 0, 0, 0);
        this.name = n;
    }

    public PlaceHolder() {
        super(0, 0, 0, 0);
    }

    public void setName(String n){
        this.name = n;
    }

    public Action SKILLS(int i){
        return null;
    }

    @Override
    public ArrayList<Action> action() {
        return null;
    }

    @Override
    public String toString() {
        return "";
    }
}
