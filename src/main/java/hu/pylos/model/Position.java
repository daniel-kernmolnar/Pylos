package hu.pylos.model;

import java.util.List;
import java.util.ArrayList;

public class Position {
    private final int lvl;
    private final int row;
    private final int col;

    private final List<Position> supportedBy;
    private final List<Position> supporterOf;

    private final List<Position> neighbours;

    private Player player;

    public Position(int lvl, int row, int col) {
        this.lvl = lvl;
        this.row = row;
        this.col = col;

        this.supportedBy = new ArrayList<>();
        this.supporterOf = new ArrayList<>();

        this.neighbours = new ArrayList<>();

        this.player = null;
    }

    public int lvl () {
        return this.lvl;
    }

    public int row () {
        return this.row;
    }

    public int col () {
        return this.col;
    }

    public List<Position> neighbours() {
        return this.neighbours;
    }

    public List<Position> supportedBy() {
        return this.supportedBy;
    }

    public List<Position> supporterOf() {
        return this.supporterOf;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public boolean isEmpty() {
        return this.player == null;
    }

    public boolean top() {
        return this.lvl == 3;
    }

    public boolean isSupported() {
        for (Position position: this.supportedBy) {
            if (position.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public boolean isSupporter() {
        for (Position position: this.supporterOf) {
            if (!position.isEmpty()) {
                return true;
            }
        }

        return false;
    }
}