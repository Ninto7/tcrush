package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.Shape;
import jpp.tcrush.gamelogic.utils.Coordinate2D;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ShapePanel extends JPanel  {
    private final Shape shape;
    private boolean high=false;
    public ShapePanel(Shape shape){
        this.shape=shape;
        setPreferredSize(new Dimension(80,80));

    }

    public void setHigh(boolean h){
        high=h;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        int cellSize = 15;
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.lightGray);
        //g2.fillRect(0,0,getWidth(),getHeight());
        setBackground(Color.lightGray);
        if(high){
            g2.setColor(Color.YELLOW);
            g2.setStroke(new BasicStroke(3));
            g2.drawRect(2, 2, getWidth() - 4, getHeight() - 4);
        }

        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (Coordinate2D p : shape.getPoints()) {
            minX = Math.min(minX, p.getX());
            minY = Math.min(minY, -p.getY());
            maxX = Math.max(maxX, p.getX());
            maxY = Math.max(maxY, -p.getY());
        }

        int shapeWidth = (maxX - minX + 1) * cellSize;
        int shapeHeight = (maxY - minY + 1) * cellSize;
        int offsetX = (getWidth() - shapeWidth) / 2 - minX * cellSize;
        int offsetY = (getHeight() - shapeHeight) / 2 - minY * cellSize;

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.PLAIN,16));
        g2.drawString(""+shape.getAmount(),15,15);

        g2.setColor(Color.WHITE);
        for(Coordinate2D c:shape.getPoints()){
            int x = offsetX+c.getX()*cellSize;
            int y = offsetY- c.getY()*cellSize;
            g2.fillRect(x,y,cellSize,cellSize);
            g2.setColor(Color.DARK_GRAY);
            g2.drawRect(x, y, cellSize, cellSize);
            g2.setColor(Color.WHITE);
        }
    }




}
