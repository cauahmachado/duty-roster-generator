package service;

import model.Guard;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GuardReader {
    public ArrayList<Guard> loadGuards() throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("guards.txt"));
        String linha = "";
        ArrayList<Guard> guards = new ArrayList<>();
        while ((linha = bufferedReader.readLine()) != null){
            String[] partes = linha.split(",");
            int id = Integer.parseInt(partes[0]);
            boolean cfc =Boolean.parseBoolean(partes[2]);
            Guard g = new Guard(id, partes[1], cfc);
            guards.add(g);
        }
        bufferedReader.close();
        return guards;
    }
}
