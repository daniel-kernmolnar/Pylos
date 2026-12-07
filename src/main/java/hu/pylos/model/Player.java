package hu.pylos.model;

import java.awt.*;

public class Player {
    private int reserve;
    private Color color;
    private String name;

    private boolean bot;

    public Player(Color color, String name, boolean bot) {
        this.color = color;
        this.reserve = 15;
        this.name = name;

        this.bot = bot;
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isBot() {
        return this.bot;
    }

    public void setBot(boolean bot) {
        this.bot = bot;
    }

    public int getReserve() {
        return this.reserve;
    }

    public void setReserve(int reserve) {
        this.reserve = reserve;
    }

    public void resetReserve() {
        this.reserve = 15;
    }
}