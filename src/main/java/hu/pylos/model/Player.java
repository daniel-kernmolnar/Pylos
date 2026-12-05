package hu.pylos.model;

import java.awt.*;

public class Player {
    private int reserve;
    private Color color;

    private final String name;

    public Player(String name) {
        this.reserve = 15;

        this.name = name;
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(Color color) {
        this.color = color;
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