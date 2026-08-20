import model.ClassificationResult;
import model.Guard;
import service.GuardClassifier;
import service.GuardReader;
import service.ScheduleGenerator;

import java.io.IOException;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        GuardReader guardReader = new GuardReader();
        GuardClassifier guardClassifier= new GuardClassifier();
        ArrayList<Guard> guards = guardReader.loadGuards();
        ClassificationResult classificationResult = guardClassifier.classify(guards);
        //System.out.println(classificationResult.getGuardCommander());
        //System.out.println(classificationResult.getSentinels());
        ScheduleGenerator scheduleGenerator = new ScheduleGenerator();
        System.out.println(scheduleGenerator.pickCommanderGuard(classificationResult.getGuardCommander()));
        System.out.println(scheduleGenerator.pickSentinelGuard(classificationResult.getSentinels()));
        System.out.println(scheduleGenerator.chooseMonth());
    }
}