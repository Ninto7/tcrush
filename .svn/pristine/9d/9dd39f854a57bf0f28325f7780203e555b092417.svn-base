package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.Level;
import jpp.tcrush.gamelogic.Shape;
import jpp.tcrush.gamelogic.field.GameFieldElementType;
import jpp.tcrush.gamelogic.field.GameFieldItemType;
import jpp.tcrush.gamelogic.utils.Coordinate2D;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.HashMap;
import java.util.Map;

public class LevelPanel extends JPanel {
    private Level level;
    private int hoverRow =Integer.MIN_VALUE;
    private int hoverCol = Integer.MIN_VALUE;
    private Shape selectedShape;
    TCrushGui gui;
    public LevelPanel(Level level, TCrushGui gui){
        this.level=level;
        this.gui=gui;

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int rows = level.getHeight();
                int cols = level.getWidth();

                int panelWidth = getWidth();
                int panelHeight = getHeight();
                int cellSize = Math.min(panelWidth / cols, panelHeight / rows);
                int totalGridWidth = cols * cellSize;
                int totalGridHeight = rows * cellSize;
                int offsetX = (panelWidth - totalGridWidth) / 2;
                int offsetY = (panelHeight - totalGridHeight) / 2;

                int row = (e.getY() - offsetY) / cellSize;
                int col = (e.getX() - offsetX) / cellSize;

                if(row >= 0 && row < rows && col >= 0 && col < cols){
                    hoverRow=row;
                    hoverCol=col;
                }else {
                    hoverRow=Integer.MIN_VALUE;
                    hoverCol=Integer.MIN_VALUE;
                }
                repaint();
            }
        });


        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if(gui.getSelectedShape()!=null){

                    if(level.fit(gui.getSelectedShape(),new Coordinate2D(hoverCol,hoverRow)).isPresent()){
                        level.setShapeAndUpdate(gui.getSelectedShape(),new Coordinate2D(hoverCol,hoverRow));
                        gui.setCurrentLevel(level);
                        gui.setSelectedShape(null);
                        gui.deHighlight();
                        gui.levelVis();

                    }else {
                        gui.setCurrentLevel(level);
                        gui.deHighlight();
                        gui.levelVis();
                        gui.setSelectedShape(null);

                    }
                    hoverRow = Integer.MIN_VALUE;
                    hoverCol = Integer.MIN_VALUE;
                }
            }
        });
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        int rows=level.getHeight();
        int cols = level.getWidth();
        g.setColor(Color.gray);
        selectedShape= gui.getSelectedShape();

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        g.fillRect(0,0,getWidth(),getHeight());
        int cellSize = Math.min(panelWidth / cols, panelHeight / rows);
        int totalGridWidth = cols * cellSize;
        int totalGridHeight = rows * cellSize;
        int offsetX = (panelWidth - totalGridWidth) / 2;
        int offsetY = (panelHeight - totalGridHeight) / 2;
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                    int y = offsetY + r * cellSize;
                    int x = offsetX + c * cellSize;


                switch (level.getField().get(new Coordinate2D(c,r)).getType()){
                    case GameFieldElementType.BLOCK -> {
                        g.setColor(Color.GRAY);
                        g.fillRect(x, y, cellSize, cellSize);
                        g.setColor(Color.GRAY);
                        g.drawRect(x, y, cellSize, cellSize);

                    }
                    case GameFieldElementType.FALLTHROUGH -> {
                        g.setColor(Color.BLACK);
                        g.fillRect(x, y, cellSize, cellSize);
                        g.setColor(Color.DARK_GRAY);
                        g.drawRect(x, y, cellSize, cellSize);

                    }
                    case GameFieldElementType.CELL -> {
                        if(level.getField().get(new Coordinate2D(c,r)).getItem().isEmpty()){
                            g.setColor(Color.LIGHT_GRAY);
                            g.fillRect(x, y, cellSize, cellSize);
                            g.setColor(Color.DARK_GRAY);
                            g.drawRect(x, y, cellSize, cellSize);

                        }else {
                            g.setColor(Color.LIGHT_GRAY);
                            g.fillRect(x, y, cellSize, cellSize);
                            switch (level.getField().get(new Coordinate2D(c, r)).getItem().get().getType()) {
                                case GameFieldItemType.BLUE -> {
                                    g.setColor(Color.blue);
                                }
                                case GameFieldItemType.GREEN -> {
                                    g.setColor(Color.GREEN);
                                }
                                case GameFieldItemType.RED -> {
                                    g.setColor(Color.RED);
                                }
                                case GameFieldItemType.YELLOW -> {
                                    g.setColor(Color.YELLOW);
                                }
                                case GameFieldItemType.PURPLE -> {
                                    g.setColor(Color.MAGENTA);
                                }
                                case GameFieldItemType.BLACK -> {
                                    g.setColor(Color.BLACK);
                                }
                                case GameFieldItemType.ORANGE -> {
                                    g.setColor(Color.ORANGE);
                                }
                            }
                            int margin=cellSize/6;
                            g.fillOval(x + margin, y + margin, cellSize - 2*margin, cellSize- 2*margin);
                            g.setColor(Color.DARK_GRAY);
                            g.drawRect(x, y, cellSize, cellSize);

                        }
                    }
                }
                if(selectedShape!=null) {
                    boolean high = false;
                    for (Coordinate2D coordinate2D : selectedShape.getPoints()) {
                        if (r == hoverRow - coordinate2D.getY() && c == hoverCol + coordinate2D.getX()) {
                            high = true;
                            break;
                        }
                    }
                    if (high) {
                        g2.setColor(new Color(255, 255, 0, 100));
                        g2.fillRect(x, y, cellSize, cellSize);
                        g2.setColor(Color.RED);
                        g2.setStroke(new BasicStroke(2));
                        g2.drawRect(x, y, cellSize, cellSize);
                        g2.setStroke(new BasicStroke(1));


                    }
                }

            }
        }
    }
}
