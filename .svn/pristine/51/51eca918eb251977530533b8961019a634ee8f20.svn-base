package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.Level;
import jpp.tcrush.gamelogic.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShapeListPanel extends JPanel {
    private Map<Shape, ShapePanel> shapep;
    private TCrushGui gui;

    public ShapeListPanel(List<Shape> shapes, TCrushGui gui) {
        this.gui = gui;
        shapep=new HashMap<>();
        setLayout(new BoxLayout(this,BoxLayout.X_AXIS));
        setBackground(Color.lightGray);

        for(Shape s :shapes){
            ShapePanel p = new ShapePanel(s);
            shapep.put(s,p);
            add(p);
            p.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    unHighlight();
                    shapep.get(s).setHigh(true);
                    gui.setSelectedShape(s);
                }
            });
            add(Box.createHorizontalStrut(10));
        }
    }


    public void unHighlight(){
        for (Shape s:shapep.keySet()){
            shapep.get(s).setHigh(false);
        }
    }

}
