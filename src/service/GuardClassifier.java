package service;

import model.ClassificationResult;
import model.Guard;

import java.io.IOException;
import java.util.ArrayList;


public class GuardClassifier {

    public ClassificationResult classify(ArrayList<Guard> guards) {
        ArrayList<Guard> guardCommander = new ArrayList<>();
        ArrayList<Guard> sentinels = new ArrayList<>();
        for (Guard guard : guards) {
            if (guard.isCfc()){
                guardCommander.add(guard);
            }else {
                sentinels.add(guard);
            }
        }
        return new ClassificationResult(guardCommander, sentinels);

    }



}
