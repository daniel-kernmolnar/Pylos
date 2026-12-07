package hu.pylos.ui;

import hu.pylos.model.Board;
import hu.pylos.model.Position;

import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.awt.geom.Point2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;


public class BoardPanel extends JPanel {
    private final Board board;

    private double offsetX;
    private double offsetY;
    private double diameter;
    private double lengthOfShortestDimension;

    private Position selectedPosition;

    public BoardPanel(Board board) {
        this.board = board;

        this.setBackground(new Color(50, 35, 30));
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

        graphics2D.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        this.lengthOfShortestDimension = Math.min(getWidth(), getHeight()) * 0.92;

        this.offsetX = (getWidth() - this.lengthOfShortestDimension) / 2.0;
        this.offsetY = (getHeight() - this.lengthOfShortestDimension) / 2.0;

        this.diameter = this.lengthOfShortestDimension * 0.2;

        GradientPaint gradientPaint = new GradientPaint(0, 0, new Color(65, 50, 35), (float) getWidth(), (float) getHeight(), new Color(35, 25, 20));
        graphics2D.setPaint(gradientPaint);
        graphics2D.fillRect(0, 0, getWidth(), getHeight());

        double arc = this.lengthOfShortestDimension * 0.06;
        double boardShadowOffset = this.lengthOfShortestDimension * 0.018;

        RoundRectangle2D boardShadow = new RoundRectangle2D.Double(this.offsetX + boardShadowOffset, this.offsetY + boardShadowOffset, this.lengthOfShortestDimension, this.lengthOfShortestDimension, arc, arc);
        graphics2D.setColor(new Color(0, 0, 0, 110));
        graphics2D.fill(boardShadow);

        RoundRectangle2D boardSurface = new RoundRectangle2D.Double(this.offsetX, this.offsetY, this.lengthOfShortestDimension, this.lengthOfShortestDimension, arc, arc);

        GradientPaint woodPaint = new GradientPaint((float) this.offsetX, (float) this.offsetY, new Color(185, 135, 85), (float) (this.offsetX + this.lengthOfShortestDimension), (float) (this.offsetY + this.lengthOfShortestDimension), new Color(120, 80, 45));
        graphics2D.setPaint(woodPaint);
        graphics2D.fill(boardSurface);

        graphics2D.setStroke(new BasicStroke(3f));
        graphics2D.setColor(new Color(90, 55, 30));
        graphics2D.draw(boardSurface);

        double radius = this.diameter / 2.0;

        for (Position position : this.board.positions()) {
            if (position.isEmpty() && position.lvl() > 0 && !position.isSupported()) {
                continue;
            }

            double centerX = this.offsetX + normalizedCenterX(position) * this.lengthOfShortestDimension;
            double centerY = this.offsetY + normalizedCenterY(position) * this.lengthOfShortestDimension;

            Ellipse2D ellipse2D = new Ellipse2D.Double(centerX - radius, centerY - radius, this.diameter, this.diameter);

            if (position.isEmpty() && position.lvl() > 0) {
                graphics2D.setColor(new Color(255, 220, 80, 35));
                graphics2D.fill(ellipse2D);


                graphics2D.setStroke(new BasicStroke(2.5f));
                graphics2D.setColor(new Color(255, 215, 64));
                graphics2D.draw(ellipse2D);
            } else if (position.isEmpty()) {
                RadialGradientPaint socketPaint = new RadialGradientPaint(new Point2D.Double(centerX, centerY), (float) radius, new Point2D.Double(centerX + radius * 0.3, centerY + radius * 0.3), new float[]{0.0f, 0.75f, 1.0f}, new Color[]{new Color(140, 95, 55), new Color(90, 60, 35), new Color(65, 40, 20)}, MultipleGradientPaint.CycleMethod.NO_CYCLE);
                graphics2D.setPaint(socketPaint);
                graphics2D.fill(ellipse2D);

                graphics2D.setStroke(new BasicStroke(1.2f));
                graphics2D.setColor(new Color(210, 165, 118, 90));
                graphics2D.draw(ellipse2D);
            } else {
                double shadowShift = radius * (0.15 + position.lvl() * 0.05);
                Ellipse2D ballShadow = new Ellipse2D.Double(centerX - radius + shadowShift, centerY - radius + shadowShift, this.diameter, this.diameter);
                
                RadialGradientPaint shadowPaint = new RadialGradientPaint(new Point2D.Double(centerX + shadowShift, centerY + shadowShift), (float) radius, new float[]{0.0f, 0.75f, 1.0f}, new Color[]{new Color(0, 0, 0, 140), new Color(0, 0, 0, 90), new Color(0, 0, 0, 0)});
                graphics2D.setPaint(shadowPaint);
                graphics2D.fill(ballShadow);

                Point2D.Double center = new Point2D.Double(centerX, centerY);
                Point2D.Double lightFocus = new Point2D.Double(centerX - radius * 0.35, centerY - radius * 0.35);

                Color[] sphereColors = getSphereColors(position);

                RadialGradientPaint spherePaint = new RadialGradientPaint(center, (float) radius, lightFocus, new float[]{0.0f, 0.55f, 1.0f}, sphereColors, MultipleGradientPaint.CycleMethod.NO_CYCLE);
                graphics2D.setPaint(spherePaint);
                graphics2D.fill(ellipse2D);

                graphics2D.setStroke(new BasicStroke(1.2f));
                graphics2D.setColor(new Color(20, 14, 10, 150));
                graphics2D.draw(ellipse2D);
            }

            if (position == this.selectedPosition) {
                graphics2D.setColor(new Color(235, 45, 45));
                graphics2D.setStroke(new BasicStroke(4f));
                graphics2D.draw(ellipse2D);
            }
        }
    }

    private Color[] getSphereColors(Position position) {
        Color[] sphereColors;

        if (Color.WHITE.equals(position.getPlayer().getColor())) {
            sphereColors = new Color[]{
                    new Color(255, 255, 245),
                    new Color(240, 225, 200),
                    new Color(175, 160, 130)
            };
        } else {
            sphereColors = new Color[]{
                    new Color(135, 120, 110),
                    new Color(50, 40, 30),
                    new Color(20, 10, 10)
            };
        }

        return sphereColors;
    }

    private double normalizedCenterX(Position position) {
        return (position.col() + position.lvl() * 0.5 + 0.5) / 4.0;
    }

    private double normalizedCenterY(Position position) {
        return (position.row() + position.lvl() * 0.5 + 0.5) / 4.0;
    }
}