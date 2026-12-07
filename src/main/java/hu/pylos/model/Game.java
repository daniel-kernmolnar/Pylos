package hu.pylos.model;

import java.awt.*;
import java.util.List;
import java.util.Random;
import java.util.ArrayList;
import java.util.Comparator;

public class Game {
    private final Board board;

    private final Player whitePlayer;
    private final Player blackPlayer;

    private Player winner;
    private Player currentPlayer;

    private int turnsPlayed;
    private int removalsLeft;

    private final List<HistoryEntry> moveHistory;
    private final List<GameResult> completedGames;

    public Game() {
        this.board = new Board();

        this.whitePlayer = new Player(Color.WHITE, "Világos", false);
        this.blackPlayer = new Player(Color.BLACK, "Sötét", false);

        this.moveHistory = new ArrayList<>();
        this.completedGames = new ArrayList<>();

        this.newGame();
    }

    public Board board() {
        return this.board;
    }

    public Player winner() {
        return this.winner;
    }

    public Player currentPlayer() {
        return this.currentPlayer;
    }

    public int turnsPlayed() {
        return this.turnsPlayed;
    }

    public int removalsLeft() {
        return this.removalsLeft;
    }

    public List<GameResult> completedGames() {
        return this.completedGames;
    }

    public Player getWhitePlayer() {
        return this.whitePlayer;
    }

    public Player getBlackPlayer() {
        return this.blackPlayer;
    }

    public boolean canUndo() {
        return !this.moveHistory.isEmpty();
    }

    public boolean canRemove() {
        return this.removalsLeft > 0 && this.hasRemovablePosition();
    }

    public boolean isInProgress() {
        return this.winner == null && !this.moveHistory.isEmpty();
    }

    public List<GameResult> topGames() {
        List<GameResult> sortedGames = new ArrayList<>(this.completedGames);
        sortedGames.sort(Comparator.comparingInt(GameResult::turnsPlayed));

        return sortedGames.subList(0, Math.min(10, sortedGames.size()));
    }

    public void newGame() {
        for (Position position : this.board.positions()) {
            position.setPlayer(null);
        }

        this.whitePlayer.resetReserve();
        this.blackPlayer.resetReserve();

        this.winner = null;
        this.currentPlayer = this.whitePlayer;

        this.turnsPlayed = 0;
        this.removalsLeft = 0;

        this.moveHistory.clear();
    }

    public boolean playRandomMove(Random random) {
        List<Position> targetPositions = new ArrayList<>();

        if (this.currentPlayer.getReserve() > 0) {
            for (Position position : this.board.positions()) {
                if (new Set(this.board, this.currentPlayer, position).isValid()) {
                    targetPositions.add(position);
                }
            }

            if (targetPositions.isEmpty()) {
                return false;
            }

            return this.set(targetPositions.get(random.nextInt(targetPositions.size())));
        }

        List<Position[]> raises = new ArrayList<>();
        for (Position source : this.board.positions()) {
            for (Position target : this.board.positions()) {
                if (new Raise(this.board, this.currentPlayer, source, target).isValid()) {
                    raises.add(new Position[]{source, target});
                }
            }
        }

        if (raises.isEmpty()) {
            return false;
        }

        Position[] move = raises.get(random.nextInt(raises.size()));
        Position source = move[0];
        Position target = move[1];

        return this.raise(source, target);
    }

    public boolean set(Position position) {
        if (this.winner != null || this.removalsLeft > 0) {
            return false;
        }

        if (this.currentPlayer.getReserve() == 0) {
            return false;
        }

        Move move = new Set(this.board, this.currentPlayer, position);

        if (!move.isValid()) {
            return false;
        }

        this.rememberState(move);

        move.apply();

        this.turnsPlayed++;

        this.finishSetOrRaise(move);

        return true;
    }

    public boolean raise(Position source, Position target) {
        if (this.winner != null || this.removalsLeft > 0) {
            return false;
        }

        Move move = new Raise(this.board, this.currentPlayer, source, target);

        if (!move.isValid()) {
            return false;
        }

        this.rememberState(move);

        move.apply();

        this.turnsPlayed++;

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

        this.rememberState(move);

        move.apply();

        if (this.removalsLeft > 1) {
            this.removalsLeft--;

            if (this.canRemove()) {
                return true;
            }
        }

        this.finishRemovalPhase();

        return true;
    }

    private void finishSetOrRaise(Move move) {
        if (move.targetPosition().lvl() == Board.MAX_LVL_INDEX) {
            this.finishGame(this.currentPlayer);

            return;
        }

        if (this.squareWasFormedBy(move) && this.hasRemovablePosition()) {
            this.removalsLeft = 2;

            return;
        }

        this.nextTurn();
    }

    private boolean hasRemovablePosition() {
        for (Position position : this.board.positions()) {
            if (new Remove(this.board, this.currentPlayer, position).isValid()) {
                return true;
            }
        }

        return false;
    }

    public void finishRemove() {
        if (this.removalsLeft == 0) {
            return;
        }

        this.rememberState(null);

        this.finishRemovalPhase();
    }

    public boolean undo() {
        if (this.moveHistory.isEmpty()) {
            return false;
        }

        HistoryEntry previousState = this.moveHistory.removeLast();

        boolean undoingFinishedGame = this.winner != null && previousState.winner == null;

        if (undoingFinishedGame) {
            this.completedGames.removeLast();
        }


        if (previousState.move != null) {
            previousState.move.undo();
        }

        this.winner = previousState.winner;
        this.currentPlayer = previousState.currentPlayer;

        this.turnsPlayed = previousState.turnsPlayed;
        this.removalsLeft = previousState.removalsLeft;

        return true;
    }

    private void finishRemovalPhase() {
        this.removalsLeft = 0;

        this.nextTurn();
    }

    private void rememberState(Move move) {
        this.moveHistory.add(new HistoryEntry(move, this.currentPlayer, this.winner, this.removalsLeft, this.turnsPlayed));
    }

    private void finishGame(Player winner) {
        this.winner = winner;

        this.completedGames.add(new GameResult(this.whitePlayer.getName(), this.blackPlayer.getName(), winner.getName(), this.turnsPlayed));
    }

    public void nextTurn() {
        this.currentPlayer = (this.currentPlayer == this.whitePlayer) ? this.blackPlayer : this.whitePlayer;

        if (this.currentPlayer.getReserve() > 0) {
            return;
        }

        for (Position source : this.board.positions()) {
            for (Position target : this.board.positions()) {
                if (new Raise(this.board, this.currentPlayer, source, target).isValid()) {
                    return;
                }
            }
        }

        this.finishGame((this.currentPlayer == this.whitePlayer) ? this.blackPlayer : this.whitePlayer);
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

    private static class HistoryEntry {
        private final Move move;

        private final Player winner;
        private final Player currentPlayer;

        private final int turnsPlayed;
        private final int removalsLeft;

        private HistoryEntry(Move move, Player currentPlayer, Player winner, int removalsLeft, int turnsPlayed) {
            this.move = move;

            this.winner = winner;
            this.currentPlayer = currentPlayer;

            this.turnsPlayed = turnsPlayed;
            this.removalsLeft = removalsLeft;
        }
    }

    public void loadState(String whiteName, boolean whiteBot, int whiteReserve, String blackName, boolean blackBot, int blackReserve, boolean whiteTurn, Boolean whiteWinner, int removalsLeft, int turnsPlayed, Boolean[] boardOwners) {List<Position> positions = this.board.positions();

        for (int i = 0; i < positions.size(); i++) {
            Boolean isWhite = boardOwners[i];
            if (isWhite == null) {
                positions.get(i).setPlayer(null);
            } else {
                positions.get(i).setPlayer(isWhite ? this.whitePlayer : this.blackPlayer);
            }
        }

        this.whitePlayer.setBot(whiteBot);
        this.whitePlayer.setName(whiteName);
        this.whitePlayer.setReserve(whiteReserve);

        this.blackPlayer.setBot(blackBot);
        this.blackPlayer.setName(blackName);
        this.blackPlayer.setReserve(blackReserve);

        this.currentPlayer = whiteTurn ? this.whitePlayer : this.blackPlayer;
        if (whiteWinner == null) {
            this.winner = null;
        } else {
            this.winner = whiteWinner ? this.whitePlayer : this.blackPlayer;
        }

        this.turnsPlayed = turnsPlayed;
        this.removalsLeft = removalsLeft;

        this.moveHistory.clear();
    }
}