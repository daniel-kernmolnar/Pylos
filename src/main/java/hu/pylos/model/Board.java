package hu.pylos.model;

public class Board {
    private Bitboard blackBitboard;
    private Bitboard whiteBitboard;

    Board() {
        this.blackBitboard = new Bitboard();
        this.whiteBitboard = new Bitboard();
    }

    public boolean isEmpty() {
        return (blackBitboard.getBits() | whiteBitboard.getBits()) == 0;
    }
}