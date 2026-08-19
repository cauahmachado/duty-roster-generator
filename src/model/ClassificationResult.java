package model;

import java.util.ArrayList;

public class ClassificationResult {
    private ArrayList<Guard> guardCommander;
    private ArrayList<Guard> sentinels;

    public ClassificationResult(ArrayList<Guard> guardCommander, ArrayList<Guard> sentinels) {
        this.guardCommander = guardCommander;
        this.sentinels = sentinels;
    }


    public ArrayList<Guard> getGuardCommander() {
        return guardCommander;
    }

    public ArrayList<Guard> getSentinels() {
        return sentinels;
    }

}
