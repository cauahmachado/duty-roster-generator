package model;

public class Guard {
    private String nome;
    private int id;
    private boolean cfc;

    public Guard(int id, String nome,  boolean cfc) {
        this.id = id;
        this.nome = nome;
        this.cfc = cfc;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isCfc() {
        return cfc;
    }

    public void setCfc(boolean cfc) {
        this.cfc = cfc;
    }

    @Override
    public String toString() {
        return "Guard" +
                " nome= " + nome +
                ", id= " + id +
                ", cfc=" + cfc;
    }
}
