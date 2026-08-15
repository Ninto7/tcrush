package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.field.*;
import jpp.tcrush.gamelogic.utils.Coordinate2D;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Map;

public class LevelEPanel extends JPanel {
    private int hoverRow =Integer.MIN_VALUE;
    private int hoverCol = Integer.MIN_VALUE;
    private Map<Coordinate2D,GameFieldElement> fieldMap;
    int rows;
    int cols;
    public LevelEPanel(Map<Coordinate2D, GameFieldElement> map){
        fieldMap=map;
        getDim();

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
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
                if(fieldMap.containsKey(new Coordinate2D(hoverCol,hoverRow))){
                    switches(new Coordinate2D(hoverCol,hoverRow));
                    repaint();
                }

            }
        });
    }
    private void switches(Coordinate2D key){
        switch (fieldMap.get(key).getType()){
            case GameFieldElementType.FALLTHROUGH -> {
                fieldMap.remove(key);
                fieldMap.put(key, new Block(key));
            }
            case GameFieldElementType.BLOCK -> {
                fieldMap.remove(key);
                fieldMap.put(key,new Cell(key,new GameFieldItem(GameFieldItemType.BLUE)));
            }
            case GameFieldElementType.CELL -> {
                if (fieldMap.get(key).getItem().isEmpty()){
                    fieldMap.remove(key);
                    fieldMap.put(key, new Fallthrough(key));
                }else {
                    switch (fieldMap.get(key).getItem().get().getType()){
                        case GameFieldItemType.BLUE -> {
                            fieldMap.remove(key);
                            fieldMap.put(key, new Cell(key, new GameFieldItem(GameFieldItemType.GREEN)));
                        }
                        case GameFieldItemType.GREEN -> {
                            fieldMap.remove(key);
                            fieldMap.put(key, new Cell(key, new GameFieldItem(GameFieldItemType.RED)));
                        }
                        case GameFieldItemType.RED -> {
                            fieldMap.remove(key);
                            fieldMap.put(key, new Cell(key, new GameFieldItem(GameFieldItemType.YELLOW)));
                        }
                        case GameFieldItemType.YELLOW -> {
                            fieldMap.remove(key);
                            fieldMap.put(key, new Cell(key, new GameFieldItem(GameFieldItemType.PURPLE)));
                        }
                        case GameFieldItemType.PURPLE -> {
                            fieldMap.remove(key);
                            fieldMap.put(key, new Cell(key, new GameFieldItem(GameFieldItemType.BLACK)));
                        }
                        case GameFieldItemType.BLACK -> {
                            fieldMap.remove(key);
                            fieldMap.put(key, new Cell(key, new GameFieldItem(GameFieldItemType.ORANGE)));
                        }
                        case GameFieldItemType.ORANGE -> {
                            fieldMap.remove(key);
                            fieldMap.put(key, new Cell(key, null));
                        }
                    }
                }
            }
        }
    }
    private void getDim(){
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (Coordinate2D c : fieldMap.keySet()) {
            minX = Math.min(minX, c.getX());
            maxX = Math.max(maxX, c.getX());
            minY = Math.min(minY, c.getY());
            maxY = Math.max(maxY, c.getY());
        }

        cols = maxX - minX + 1;
        rows = maxY - minY + 1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        getDim();
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        g.setColor(Color.gray);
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



                switch (fieldMap.get(new Coordinate2D(c,r)).getType()){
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
                        if(fieldMap.get(new Coordinate2D(c,r)).getItem().isEmpty()){
                            g.setColor(Color.LIGHT_GRAY);
                            g.fillRect(x, y, cellSize, cellSize);
                            g.setColor(Color.DARK_GRAY);
                            g.drawRect(x, y, cellSize, cellSize);

                        }else {
                            g.setColor(Color.LIGHT_GRAY);
                            g.fillRect(x, y, cellSize, cellSize);
                            switch (fieldMap.get(new Coordinate2D(c, r)).getItem().get().getType()) {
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


                boolean high = (r == hoverRow  && c == hoverCol );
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
