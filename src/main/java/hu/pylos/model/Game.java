package hu.pylos.model;

public class Game {
    private final Board board;
    private final Player black;
    private final Player white;

    public Game(Board board, Player black, Player white) {
        this.board = board;
        this.black = black;
        this.white = white;
    }

    public void play() {
        Player currentPlayer = this.black;

        while (!this.board.isFull() || currentPlayer.getReserve() != 0) {
            Move move = new Set(this.board, currentPlayer, this.board.getPositionAt(0, 0, 0));

            if (move.isValid()) {
                move.apply();
                if (this.squareWasFormedBy(move)) {
                    Remove remove = new Remove(this.board, currentPlayer, this.board.getPositionAt(0, 0, 0));

                    remove.apply();

                    if (!remove.isValid()) {
                        remove.undo();
                        System.out.println("Remove failed.");
                    }
                }

                currentPlayer = (currentPlayer == this.black) ? this.white : this.black;
            }
        }
    }

    public boolean squareWasFormedBy(Move move) {
        for (Position position : move.targetPosition().supporterOf()) {
            boolean squareDetected = true;

            for (Position squareMember : position.supportedBy()) {
                if (squareMember.isEmpty() || squareMember.getPlayer() != move.player()) {
                    squareDetected = false;

                    break;
                }
            }

            if (squareDetected) {
                return true;
            }
        }

        return false;
    }
}