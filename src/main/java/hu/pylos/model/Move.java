package hu.pylos.model;

public abstract class Move {
    protected final Board board;
    protected final Player player;
    protected final Position targetPosition;

    protected Move(Board board, Player player, Position targetPosition) {
        this.board = board;
        this.player = player;
        this.targetPosition = targetPosition;
    }

    public Player player() {
        return this.player;
    }

    public Position targetPosition() {
        return this.targetPosition;
    }

    public abstract void undo();
    public abstract void apply();
    public abstract boolean isValid();
}