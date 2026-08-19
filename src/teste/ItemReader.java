package teste;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ItemReader {
    public ArrayList<Item> loadItem() throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("itens.txt"));
        String linha = "";
        ArrayList<Item> itens = new ArrayList<>();
        while ((linha = bufferedReader.readLine()) != null){
            String[] pedaco = linha.split(",");
            double preco = Double.parseDouble(pedaco[1]);
            Item itens1 = new Item(pedaco[0], preco);
            itens.add(itens1);
        }
        bufferedReader.close();
        return itens;
    }
}
