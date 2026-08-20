package service;

import model.Guard;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ScheduleGenerator {

    //Receber a arraylist com os CFC
    //perguntar sobre qual mes vai fazer a escala
    //sorteio
    //sortear um objeto, tenho que fazer as verificações
    //ver se faz menos que 5 dias da ultima guarda
    //ver se ele ja tem uma guarda a mais que o resto do cfc
    public Guard pickCommanderGuard(ArrayList<Guard> guardsCommander){
        Random random = new Random();
        int indiceAleatorio = random.nextInt(guardsCommander.size());
        //fazer as checagens
        return guardsCommander.get(indiceAleatorio);
    }

    public Guard pickSentinelGuard(ArrayList<Guard> guardSentinels){
        Random random = new Random();
        int indiceAleatorio = random.nextInt(guardSentinels.size());

        return guardSentinels.get(indiceAleatorio);
    }
    public int chooseMonth(){
        Scanner scanner = new Scanner(System.in);
        int dias = 0;
        System.out.println("Choose which month do you wanna make the schedule using 1-12: ");
        int opcion = scanner.nextInt();
        System.out.println("The year:");
        int year = scanner.nextInt();
        if (opcion == 2 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))){
            dias = 31;
        }else {
            switch (opcion){
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    dias = 31;
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    dias = 30;
                    break;
                case 2:
                    dias = 28;
                default:
                    System.out.println("Digite um mês valido");
            }
        }
        return dias;
    }
    public void isFitForService(){

    }

    public void compareServiceCount(){
        //retorna um
    }
    public void generateSchedule(){
        chooseMonth();

    }

}
