package hu.pylos.persistence;

import hu.pylos.model.Game;
import hu.pylos.model.Player;
import hu.pylos.model.Position;

import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;

public class GameSerializer {
    private static final String WHITE = "WHITE";
    private static final String BLACK = "BLACK";

    private GameSerializer() {}

    public static void save(Game game, Path file) throws IOException {
        Player white = game.getWhitePlayer();
        Player black = game.getBlackPlayer();

        String status = (game.winner() == null) ? "IN_PROGRESS" : "FINISHED";

        String winner;
        if (game.winner() == null) {
            winner = "null";
        } else if (game.winner() == white) {
            winner = "\"" + WHITE + "\"";
        } else {
            winner = "\"" + BLACK + "\"";
        }

        String currentPlayer = (game.currentPlayer() == white) ? WHITE : BLACK;

        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write("{\n");
            writer.write("\"status\": \"" + status + "\",\n");
            writer.write("\"winner\": " + winner + ",\n");
            writer.write("\"currentPlayer\": \"" + currentPlayer + "\",\n");
            writer.write("\"turnsPlayed\": " + game.turnsPlayed() + ",\n");
            writer.write("\"removalsLeft\": " + game.removalsLeft() + ",\n");
            writer.write("\"players\": {\n");
            writer.write("\"WHITE\": {\"name\": \"" + white.getName() + "\", \"bot\": " + white.isBot() + ", \"reserve\": " + white.getReserve() + "},\n");
            writer.write("\"BLACK\": {\"name\": \"" + black.getName() + "\", \"bot\": " + black.isBot() + ", \"reserve\": " + black.getReserve() + "}\n");
            writer.write("},\n");
            writer.write("\"board\": [\n");

            boolean first = true;

            for (Position pos : game.board().positions()) {
                if (pos.isEmpty()) {
                    continue;
                }

                if (!first) {
                    writer.write(",\n");
                }

                first = false;

                String color = (pos.getPlayer() == white) ? WHITE : BLACK;

                writer.write("{\"level\": " + pos.lvl() + ", \"row\": " + pos.row() + ", \"col\": " + pos.col() + ", \"color\": \"" + color + "\"}");
            }

            if (!first) {
                writer.write("\n");
            }

            writer.write("  ]\n");

            writer.write("}\n");
        }
    }

    public static void load(Game game, Path file) throws IOException {
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        String whiteName = "";
        boolean whiteBot = false;
        int whiteReserve = 15;

        String blackName = "";
        boolean blackBot = false;
        int blackReserve = 15;

        boolean whiteTurn = true;
        Boolean whiteWinner = null;

        int turnsPlayed = 0;
        int removalsLeft = 0;

        List<Position> positions = game.board().positions();
        Boolean[] boardOwners = new Boolean[positions.size()];

        for (String rawLine : lines) {
            String line = rawLine.trim();

            if (line.startsWith("\"winner\":")) {
                if (!line.contains("null")) {
                    String winner = extractString(line, "winner");

                    whiteWinner = WHITE.equals(winner);
                }
            } else if (line.startsWith("\"currentPlayer\":")) {
                String current = extractString(line, "currentPlayer");

                whiteTurn = WHITE.equals(current);
            } else if (line.startsWith("\"turnsPlayed\":")) {
                turnsPlayed = extractInt(line, "turnsPlayed");
            } else if (line.startsWith("\"removalsLeft\":")) {
                removalsLeft = extractInt(line, "removalsLeft");
            } else if (line.startsWith("\"" + WHITE + "\":")) {
                whiteName = extractString(line, "name");
                whiteBot = extractBoolean(line);
                whiteReserve = extractInt(line, "reserve");
            } else if (line.startsWith("\"" + BLACK + "\":")) {
                blackName = extractString(line, "name");
                blackBot = extractBoolean(line);
                blackReserve = extractInt(line, "reserve");
            } else if (line.startsWith("{\"level\":")) {
                int level = extractInt(line, "level");
                int row = extractInt(line, "row");
                int col = extractInt(line, "col");
                String color = extractString(line, "color");

                Position pos = game.board().getPositionAt(level, row, col);
                if (pos != null) {
                    int index = positions.indexOf(pos);
                    boardOwners[index] = WHITE.equals(color);
                }
            }
        }

        game.loadState(
                whiteName, whiteBot, whiteReserve,
                blackName, blackBot, blackReserve,
                whiteTurn, whiteWinner,
                removalsLeft, turnsPlayed,
                boardOwners
        );
    }

    private static String extractString(String line, String key) {
        String token = "\"" + key + "\": \"";

        int start = line.indexOf(token) + token.length();
        int end = line.indexOf('"', start);

        return line.substring(start, end);
    }

    private static int extractInt(String line, String key) {
        String token = "\"" + key + "\": ";

        int start = line.indexOf(token) + token.length();
        int end = start;

        while (end < line.length() && (Character.isDigit(line.charAt(end)) || line.charAt(end) == '-')) {
            end++;
        }

        return Integer.parseInt(line.substring(start, end));
    }

    private static boolean extractBoolean(String line) {
        String token = "\"" + "bot" + "\": ";

        int start = line.indexOf(token) + token.length();

        return line.startsWith("true", start);
    }
}