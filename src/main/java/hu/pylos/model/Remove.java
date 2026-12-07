package hu.pylos.model;

public class Remove extends Move {
    public Remove(Board board, Player player, Position targetPosition) {
        super(board, player, targetPosition);
    }

    @Override
    public void undo() {
        this.targetPosition.setPlayer(this.player);
        this.player.setReserve(this.player.getReserve() - 1);
    }

    @Override
    public void apply() {
        this.targetPosition.setPlayer(null);
        this.player.setReserve(this.player.getReserve() + 1);
    }

    @Override
    public boolean isValid() {
        if (!this.targetPosition.isEmpty()
                && this.targetPosition.getPlayer().equals(this.player)
                && !this.targetPosition.isSupporter()) {
            return true;
        }

        return false;
    }
}