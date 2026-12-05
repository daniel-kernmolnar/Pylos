package hu.pylos.model;

public class Raise extends Move{
    private final Position sourcePosition;

    public Raise(Board board, Player player, Position sourcePosition, Position targetPosition) {
        super(board, player, targetPosition);

        this.sourcePosition = sourcePosition;
    }

    @Override
    public void undo() {
        this.sourcePosition.setPlayer(this.player);
        this.targetPosition.setPlayer(null);
    }

    @Override
    public void apply() {
        this.sourcePosition.setPlayer(null);
        this.targetPosition.setPlayer(this.player);
    }

    @Override
    public boolean isValid() {
        if (this.sourcePosition.isEmpty()
                || !this.targetPosition.isEmpty()
                || this.sourcePosition.getPlayer() != this.player
                || this.targetPosition.lvl() != this.sourcePosition.lvl() + 1
                || this.sourcePosition.isSupporter()
                || !this.targetPosition.isSupported()) {
            return false;
        }

        for (Position position: this.targetPosition.supportedBy()) {
            if (position.equals(this.sourcePosition)) {
                return false;
            }
        }

        return true;
    }
}