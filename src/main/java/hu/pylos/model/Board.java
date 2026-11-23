package hu.pylos.model;

import java.util.ArrayList;

public class Board {
    public static final int MAX_LVL_INDEX = 3;
    public static final int[] MAX_ROW_INDEX_ON = {3, 2, 1, 0};
    public static final int[] MAX_COL_INDEX_ON = {3, 2, 1, 0};
    public static final int[] FIRST_INDEX_ON = {0, 16, 25, 29};
    public static final int[] LAST_INDEX_ON = {15, 24, 28, 29};

    private final ArrayList<Position> positions = new ArrayList<>();

    public Board() {
        initializePositions();
        initializeRelationshipsBetweenPositions();
    }

    public ArrayList<Position> getPositions() {
        return positions;
    }

    public Position getPositionAt(int lvl, int row, int col) {
        if (lvl < 0 || lvl > MAX_LVL_INDEX ||
                row < 0 || row > MAX_ROW_INDEX_ON[lvl] ||
                    col < 0 || col > MAX_COL_INDEX_ON[lvl]) {
            return null;
        }

        return positions.get(FIRST_INDEX_ON[lvl] + row * (MAX_COL_INDEX_ON[lvl] + 1) + col);
    }

    private void initializePositions() {
        for (int lvl = 0; lvl <= MAX_LVL_INDEX; lvl++) {
            for (int row = 0; row <= MAX_ROW_INDEX_ON[lvl]; row++) {
                for (int col = 0; col <= MAX_COL_INDEX_ON[lvl]; col++) {
                    positions.add(new Position(lvl, row, col));
                }
            }
        }
    }

    private void initializeRelationshipsBetweenPositions() {
        for (Position position: positions) {
            if (position.lvl == 0) {
                continue;
            }

            for (int deltaRow = 0; deltaRow <= 1; deltaRow++) {
                for (int deltaColum = 0; deltaColum <= 1; deltaColum++) {
                    Position below = getPositionAt(position.lvl - 1, position.row + deltaRow, position.col + deltaColum);
                    position.supportedBy.add(below);
                    below.supporterOf.add(position);
                }
            }
        }
    }

    boolean isEmpty() {
        for (Position position: positions) {
            if (position.status != Position.Status.EMPTY) {
                return false;
            }
        }

        return true;
    }
}