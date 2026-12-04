package hu.pylos.model;

public class Player {
    private int reserve;
    private final String name;;

    public Player(String name) {
        this.name = name;
        this.reserve = 15;
    }

    public String name() {
        return this.name;
    }

    public int getReserve() {
        return this.reserve;
    }

    public void setReserve(int reserve) {
        this.reserve = reserve;
    }
}