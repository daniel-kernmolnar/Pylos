package hu.pylos.model;

public class Remove extends Move {
    public Remove(Board board, Player player, Position targetPosition) {
        super(board, player, targetPosition);
    }

    public void undo() {
        this.targetPosition.setPlayer(this.player);
        this.player.setReserve(this.player.getReserve() - 1);
    }

    public void apply() {
        this.targetPosition.setPlayer(null);
        this.player.setReserve(this.player.getReserve() + 1);
    }

    public boolean isValid() {
        return !this.targetPosition.isEmpty() &&
                    this.targetPosition.getPlayer().equals(this.player) &&
                        !this.targetPosition.isSupporter();
    }
}