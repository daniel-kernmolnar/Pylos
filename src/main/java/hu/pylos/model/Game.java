package hu.pylos.model;

import java.awt.*;

public class Game {
    private final Board board;

    private final Player whitePlayer;
    private final Player blackPlayer;

    private Player currentPlayer;

    private int removalsLeft;

    public Game(Board board, Player firstPlayer, Player secondPlayer) {
        this.board = board;

        this.whitePlayer = firstPlayer;
        this.blackPlayer = secondPlayer;

        this.currentPlayer = firstPlayer;

        this.removalsLeft = 0;

        this.blackPlayer.setColor(Color.BLACK);
        this.whitePlayer.setColor(Color.WHITE);
    }

    public Board board() {
        return this.board;
    }

    public Player currentPlayer() {
        return this.currentPlayer;
    }

    public int removalsLeft() {
        return this.removalsLeft;
    }

    public Player getWhitePlayer() {
        return this.whitePlayer;
    }

    public Player getBlackPlayer() {
        return this.blackPlayer;
    }

    public boolean set(Position position) {
        if (this.removalsLeft > 0) {
            return false;
        }

        Move move = new Set(this.board, this.currentPlayer, position);

        if (!move.isValid()) {
            return false;
        }

        move.apply();

        this.finishSetOrRaise(move);

        return true;
    }

    public boolean raise(Position source, Position target) {
        if (this.removalsLeft > 0) {
            return false;
        }

        Move move = new Raise(this.board, this.currentPlayer, source, target);

        if (!move.isValid()) {
            return false;
        }

        move.apply();

        this.finishSetOrRaise(move);

        return true;
    }

    public boolean remove(Position position) {
        if (this.removalsLeft == 0) {
            return false;
        }

        Move move = new Remove(this.board, this.currentPlayer, position);

        if (!move.isValid()) {
            return false;
        }

        move.apply();

        if (this.removalsLeft > 1) {
            this.removalsLeft--;

            for (Position candidate : this.board.positions()) {
                if (new Remove(this.board, this.currentPlayer, candidate).isValid()) {
                    return true;
                }
            }
        }

        this.finishRemove();

        return true;
    }

    private void finishSetOrRaise(Move move) {
        if (this.squareWasFormedBy(move)) {
            for (Position position : this.board.positions()) {
                if (new Remove(this.board, this.currentPlayer, position).isValid()) {
                    this.removalsLeft = 2;

                    return;
                }
            }
        }

        this.currentPlayer = (this.currentPlayer == this.whitePlayer) ? this.blackPlayer : this.whitePlayer;
    }

    public void finishRemove() {
        if (this.removalsLeft == 0) {
            return;
        }

        this.removalsLeft = 0;

        this.currentPlayer = (this.currentPlayer == this.whitePlayer) ? this.blackPlayer : this.whitePlayer;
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