package hu.pylos.model;

public class Square {
    private final Board board;

    private final int topLeft;
    private final int topRight;
    private final int bottomLeft;
    private final int bottomRight;

    public Square(Board board, int topLeft, int topRight, int bottomLeft, int bottomRight) {
        this.board = board;

        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }

    /**
     * Checks if the square is full, meaning all four bits are occupied.
     *
     * @return true if the square is full, false otherwise
     * @author Dániel Kern-Molnár
     */
    public boolean isFull() {
        return board.isOccupied(topLeft) && board.isOccupied(topRight) && board.isOccupied(bottomLeft) && board.isOccupied(bottomRight);
    }
}