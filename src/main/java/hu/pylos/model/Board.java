package hu.pylos.model;

public class Board {
    private final Square[] squares;

    private final Bitboard blackBitboard;
    private final Bitboard whiteBitboard;

    public Board() {
        this.squares = initSquares();

        this.blackBitboard = new Bitboard();
        this.whiteBitboard = new Bitboard();
    }

    /**
     * Checks if the board is empty.
     *
     * @return true if the board is empty, false otherwise
     * @author Dániel Kern-Molnár
     */
    public boolean isEmpty() {
        return (this.blackBitboard.isEmpty() && this.whiteBitboard.isEmpty());
    }

    /**
     * Checks if a bit is occupied by either a black or white piece.
     *
     * @param index the index of the bit to check
     * @return true if the bit is occupied, false otherwise
     * @author Dániel Kern-Molnár
     */
    public boolean isOccupied(int index) {
        return this.blackBitboard.getBitAt(index) == 1 || this.whiteBitboard.getBitAt(index) == 1;
    }

    /**
     * Initializes the squares on the board.
     *
     * @return an array of Square objects representing the squares on the board
     * @author Dániel Kern-Molnár
     */
    private Square[] initSquares() {
        return new Square[] {
                new Square(this, 0, 1, 4, 5),
                new Square(this, 1, 2, 5, 6),
                new Square(this, 2, 3, 6, 7),
                new Square(this, 4, 5, 8, 9),
                new Square(this, 5, 6, 9, 10),
                new Square(this, 6, 7, 10, 11),
                new Square(this, 8, 9, 12, 13),
                new Square(this, 9, 10, 13, 14),
                new Square(this, 10, 11, 14, 15),

                new Square(this, 16, 17, 19, 20),
                new Square(this, 17, 18, 20, 21),
                new Square(this, 19, 20, 22, 23),
                new Square(this, 20, 21, 23, 24),

                new Square(this, 25, 26, 27, 28)
        };
    }

    /**
     * Checks if a bit is supported by the four bits below it.
     *
     * @param index the index of the bit to check
     * @return true if the bit index is supported, false otherwise
     * @throws IllegalArgumentException if the index is out of bounds (less than 0 or greater than 29)
     * @author Dániel Kern-Molnár
     */
    public boolean isSupported(int index) {
        if (index < 0 || index > 29) {
            throw new IllegalArgumentException("Index must be between 0 and 29.");
        } else if (index < 16) {
            return true;
        } else {
            return this.squares[index - 16].isFull();
        }
    }
}