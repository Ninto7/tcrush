package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShapeEListPanel extends JPanel {
    private List<Shape> shapes;
    private Map<Shape, ShapePanelAtList> shapep;
    private Shape selected;
    LevelEditor l;

    public ShapeEListPanel(List<Shape> shapes,LevelEditor l){
        this.l=l;
        this.shapes=shapes;
        selected=null;
        shapep=new HashMap<>();
        setLayout(new BoxLayout(this,BoxLayout.X_AXIS));
        setBackground(Color.lightGray);

        for(Shape s :shapes){
            ShapePanelAtList p = new ShapePanelAtList(s);
            shapep.put(s,p);
            add(p);
            p.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {

                    if(shapep.get(s).isHigh()) {

                        if(!s.reduceAmount()){

                            remShape(s);
                            l.checks();
                            refresh();
                        }
                        unHighlight();
                    }else {
                        unHighlight();
                        shapep.get(s).setHigh(true);

                    }
                    repaint();
                }
            });
            add(Box.createHorizontalStrut(10));
        }
        setPreferredSize(new Dimension(shapes.size()*90,100));

    }
    public void remShape(Shape s){
        shapes.remove(s);
        shapep.remove(s);
        l.setShapes(shapes);

    }

    public void setShapes(List<Shape> shapes) {
        this.shapes = shapes;
    }

    public void refresh() {
        removeAll();
        shapep.clear();

        for(Shape s : shapes){
            ShapePanelAtList p = new ShapePanelAtList(s);
            shapep.put(s,p);
            add(p);
            p.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {

                    if(shapep.get(s).isHigh()) {

                        if(!s.reduceAmount()){

                            remShape(s);
                            l.checks();
                            refresh();
                        }
                        unHighlight();
                    }else {
                        unHighlight();
                        shapep.get(s).setHigh(true);

                    }
                    repaint();
                }
            });
            add(Box.createHorizontalStrut(10));
        }

        setPreferredSize(new Dimension(shapes.size()*90, 100));
        revalidate();
        repaint();
    }




    public void unHighlight(){
        for (Shape s:shapep.keySet()){
            shapep.get(s).setHigh(false);
        }
    }
}

