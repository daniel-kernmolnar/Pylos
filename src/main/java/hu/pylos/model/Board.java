package hu.pylos.model;

import java.util.List;
import java.util.ArrayList;

public class Board {
    protected static final int MAX_LVL_INDEX = 3;
    protected static final int[] MAX_ROW_INDEX_ON = {3, 2, 1, 0};
    protected static final int[] MAX_COL_INDEX_ON = {3, 2, 1, 0};
    protected static final int[] FIRST_INDEX_ON = {0, 16, 25, 29};
    protected static final int[] LAST_INDEX_ON = {15, 24, 28, 29};

    private final List<Position> positions;

    public Board() {
        this.positions = new ArrayList<>();

        initializePositions();
        initializeRelationshipsBetweenPositions();
    }

    public List<Position> positions() {
        return this.positions;
    }

    public boolean isEmpty() {
        for (Position position: this.positions) {
            if (!position.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public boolean isFull() {
        for (Position position: this.positions) {
            if (position.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public Position getPositionAt(int lvl, int row, int col) {
        if (lvl < 0 || lvl > MAX_LVL_INDEX ||
                row < 0 || row > MAX_ROW_INDEX_ON[lvl] ||
                    col < 0 || col > MAX_COL_INDEX_ON[lvl]) {
            return null;
        }

        return this.positions.get(FIRST_INDEX_ON[lvl] + row * (MAX_COL_INDEX_ON[lvl] + 1) + col);
    }

    private void initializePositions() {
        for (int lvl = 0; lvl <= MAX_LVL_INDEX; lvl++) {
            for (int row = 0; row <= MAX_ROW_INDEX_ON[lvl]; row++) {
                for (int col = 0; col <= MAX_COL_INDEX_ON[lvl]; col++) {
                    this.positions.add(new Position(lvl, row, col));
                }
            }
        }
    }

    private void initializeRelationshipsBetweenPositions() {
        for (Position position: this.positions) {
            if (position.lvl() == 0) {
                continue;
            }

            for (int deltaRow = 0; deltaRow <= 1; deltaRow++) {
                for (int deltaColum = 0; deltaColum <= 1; deltaColum++) {
                    Position below = getPositionAt(position.lvl() - 1, position.row() + deltaRow, position.col() + deltaColum);
                    position.supportedBy().add(below);
                    below.supporterOf().add(position);
                }
            }
        }
    }
}