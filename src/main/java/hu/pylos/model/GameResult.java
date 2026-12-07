package hu.pylos.model;

public class GameResult {
    private final String whitePlayerName;
    private final String blackPlayerName;

    private final String winnerName;

    private final int turnsPlayed;

    public GameResult(String whitePlayerName, String blackPlayerName, String winnerName, int turnsPlayed) {
        this.whitePlayerName = whitePlayerName;
        this.blackPlayerName = blackPlayerName;

        this.winnerName = winnerName;

        this.turnsPlayed = turnsPlayed;
    }

    public String whitePlayerName() {
        return this.whitePlayerName;
    }

    public String blackPlayerName() {
        return this.blackPlayerName;
    }

    public String winnerName() {
        return this.winnerName;
    }

    public int turnsPlayed() {
        return this.turnsPlayed;
    }
}