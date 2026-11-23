package hu.pylos.model;

import java.util.ArrayList;

public class Position {
    final int lvl, row, col;

    Status status;

    final ArrayList<Position> supportedBy;
    final ArrayList<Position> supporterOf;

    public enum Status {
        EMPTY,
        BLACK,
        WHITE
    }

    Position(int lvl, int row, int col) {
        this.lvl = lvl;
        this.row = row;
        this.col = col;

        this.status = Status.EMPTY;

        supportedBy = new ArrayList<>();
        supporterOf = new ArrayList<>();
    }

    public ArrayList<Position> supportedBy() {
        return supportedBy;
    }

    public ArrayList<Position> supporterOf() {
        return supporterOf;
    }

    boolean isSupported() {
        for (Position position: supportedBy) {
            if (position.status == Status.EMPTY) {
                return false;
            }
        }

        return true;
    }

    boolean isSupporter() {
        for (Position position: supporterOf) {
            if (position.status != Status.EMPTY) {
                return true;
            }
        }

        return false;
    }
}