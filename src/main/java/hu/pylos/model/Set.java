package hu.pylos.model;

public class Set extends Move {
    public Set(Board board, Player player, Position targetPosition) {
        super(board, player, targetPosition);
    }

    @Override
    public void undo() {
        targetPosition.setPlayer(null);
        this.player.setReserve(this.player.getReserve() + 1);
    }

    @Override
    public void apply() {
        targetPosition.setPlayer(this.player);
        this.player.setReserve(this.player.getReserve() - 1);
    }

    @Override
    public boolean isValid() {
        if (targetPosition.isEmpty() && targetPosition.isSupported()) {
            return true;
        }

        return false;
    }
}