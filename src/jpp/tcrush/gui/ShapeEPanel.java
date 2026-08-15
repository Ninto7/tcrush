package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.utils.Coordinate2D;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ShapeEPanel extends JPanel {
    private List<Coordinate2D> coords;

    public ShapeEPanel(List<Coordinate2D> cor){
        this.coords=cor;

    }

    public void setCoords(List<Coordinate2D> coords) {
        this.coords = coords;
    }

    public List<Coordinate2D> getCoords() {
        return coords;
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        int cellSize = 25;
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.lightGray);
        setBackground(Color.lightGray);
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (Coordinate2D p : coords) {
            minX = Math.min(minX, p.getX());
            minY = Math.min(minY, -p.getY());
            maxX = Math.max(maxX, p.getX());
            maxY = Math.max(maxY, -p.getY());
        }

        int shapeWidth = (maxX - minX + 1) * cellSize;
        int shapeHeight = (maxY - minY + 1) * cellSize;
        int offsetX = (getWidth() - shapeWidth) / 2 - minX * cellSize;
        int offsetY = (getHeight() - shapeHeight) / 2 - minY * cellSize;

        g2.setColor(Color.WHITE);
        for(Coordinate2D c:coords){
            int x = offsetX+c.getX()*cellSize;
            int y = offsetY- c.getY()*cellSize;
            g2.fillRect(x,y,cellSize,cellSize);
            g2.setColor(Color.DARK_GRAY);
            g2.drawRect(x, y, cellSize, cellSize);
            g2.setColor(Color.WHITE);
        }
    }

}
