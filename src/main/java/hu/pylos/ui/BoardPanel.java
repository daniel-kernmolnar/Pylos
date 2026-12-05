package hu.pylos.ui;

import hu.pylos.model.Board;
import hu.pylos.model.Position;

import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.awt.geom.Ellipse2D;

public class BoardPanel extends JPanel {
    private final Board board;

    private double offsetX;
    private double offsetY;
    private double diameter;
    private double lengthOfShortestDimension;

    private Position selectedPosition;

    public BoardPanel(Board board) {
        this.board = board;

        this.setBackground(new Color(200, 160, 120));
    }

    public Position getSelectedPosition() {
        return this.selectedPosition;
    }

    public void setSelectedPosition(Position position) {
        this.selectedPosition = position;
    }

    public Position positionAt(int pixelX, int pixelY) {
        List<Position> positions = this.board.positions();

        for (int index = positions.size() - 1; index >= 0; index--) {
            Position position = positions.get(index);

            if (position.isEmpty() && position.lvl() > 0 && !position.isSupported()) {
                continue;
            }

            double centerX = this.offsetX + normalizedCenterX(position) * this.lengthOfShortestDimension;
            double centerY = this.offsetY + normalizedCenterY(position) * this.lengthOfShortestDimension;

            double distance = Math.hypot(pixelX - centerX, pixelY - centerY);

            if (distance <= this.diameter / 2) {
                return position;
            }
        }

        return null;
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;

        this.lengthOfShortestDimension = Math.min(getWidth(), getHeight());

        this.offsetX = (getWidth() - this.lengthOfShortestDimension) / 2;
        this.offsetY = (getHeight() - this.lengthOfShortestDimension) / 2;

        this.diameter = this.lengthOfShortestDimension * 0.2;

        for (Position position : this.board.positions()) {
            if (position.isEmpty() && position.lvl() > 0 && !position.isSupported()) {
                continue;
            }

            double centerX = this.offsetX + normalizedCenterX(position) * this.lengthOfShortestDimension;
            double centerY = this.offsetY + normalizedCenterY(position) * this.lengthOfShortestDimension;

            Ellipse2D ellipse2D = new Ellipse2D.Double(centerX - this.diameter / 2, centerY - this.diameter / 2, this.diameter, this.diameter);

            if (position.isEmpty() && position.lvl() > 0) {
                graphics2D.setColor(Color.yellow);
                graphics2D.draw(ellipse2D);
            } else if(position.isEmpty()) {
                graphics2D.setColor(new Color(120, 90, 60));
                graphics2D.fill(ellipse2D);
            } else {
                graphics2D.setColor(position.getPlayer().getColor());
                graphics2D.fill(ellipse2D);

                graphics2D.setColor(Color.BLACK);
                graphics2D.draw(ellipse2D);
            }

            if (position == this.selectedPosition) {
                Stroke originalStroke = graphics2D.getStroke();

                graphics2D.setColor(Color.RED);
                graphics2D.setStroke(new BasicStroke(4));
                graphics2D.draw(ellipse2D);

                graphics2D.setStroke(originalStroke);
            }
        }
    }

    private double normalizedCenterX(Position position) {
        return (position.col() + position.lvl() * 0.5 + 0.5) / 4.0;
    }

    private double normalizedCenterY(Position position) {
        return (position.row() + position.lvl() * 0.5 + 0.5) / 4.0;
    }
}