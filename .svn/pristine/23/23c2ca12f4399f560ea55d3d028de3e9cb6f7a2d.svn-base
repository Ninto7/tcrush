package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.Level;
import jpp.tcrush.gamelogic.Shape;
import jpp.tcrush.gamelogic.field.*;
import jpp.tcrush.gamelogic.utils.Coordinate2D;
import jpp.tcrush.parse.LevelParser;

import javax.swing.*;
import javax.swing.text.NumberFormatter;
import javax.swing.text.html.parser.Parser;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LevelEditor extends JFrame {
    private TCrushGui base;
    private ByteArrayOutputStream level;
    private JPanel levelVis;
    private Map<Coordinate2D,GameFieldElement> fieldMap;
    private int heightofMap;
    private int widthofMap;
    private boolean fieldExists;
    private boolean shapeExists;
    private JPanel shapeEditor;
    private List<Coordinate2D> editshapes;
    private ShapeEPanel shapeEPanel;
    private List<Shape> shapes;
    private JScrollPane shap;
    private ShapeEListPanel slp;
    private JButton safe;
    private JButton test;
    private JButton resetButton;


    public LevelEditor(TCrushGui base){
        super("Level Editor");
        this.base=base;
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        level = new ByteArrayOutputStream();
        fieldExists=false;
        shapeExists=false;
        editshapes = new ArrayList<>();
        shapes = new ArrayList<>();
        levelVis = new JPanel();
        levelVis.setBackground(Color.GRAY);
        add(levelVis, BorderLayout.CENTER);


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                base.closeEditor();
            }
        });
        JPanel top = getTop();
        add(top, BorderLayout.NORTH);
        getRight();
        add(shapeEditor,BorderLayout.EAST);
        getBottom();
        add(shap, BorderLayout.SOUTH);

        level = null;
        fieldMap=null;
        setVisible(true);
    }

    public void setShapes(List<Shape> shapes) {
        this.shapes = shapes;
    }

    private void getRight(){
        shapeEditor = new JPanel(new GridBagLayout());
        shapeEditor.setBackground(Color.lightGray);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        gbc.gridx=0;
        gbc.gridy=0;
        shapeEditor.add(new JLabel("Neuer Punkt:"),gbc);


        NumberFormat integerField;
        integerField = NumberFormat.getIntegerInstance();
        NumberFormatter formatter = new NumberFormatter(integerField);
        formatter.setValueClass(Integer.class);
        formatter.setAllowsInvalid(false);
        formatter.setMinimum(0);

        gbc.gridx = 1;
        JFormattedTextField xField = new JFormattedTextField(formatter);
        xField.setColumns(2);
        xField.setValue(0);
        shapeEditor.add(xField, gbc);
        gbc.gridx = 2;
        JFormattedTextField yField = new JFormattedTextField(formatter);
        yField.setColumns(2);
        yField.setValue(0);
        shapeEditor.add(yField, gbc);

        gbc.gridx = 3;
        JButton addButton = new JButton("Hinzufügen");

        shapeEditor.add(addButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.anchor=GridBagConstraints.CENTER;

        shapeEPanel= new ShapeEPanel(editshapes);
        shapeEPanel.setPreferredSize(new Dimension(120,180));
        shapeEditor.add(shapeEPanel,gbc);


        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 0;

        gbc.gridx = 0;
        shapeEditor.add(new JLabel("Anzahl:"), gbc);
        gbc.gridx = 1;
        JFormattedTextField countField = new JFormattedTextField(formatter);
        countField.setColumns(2);
        countField.setValue(1);
        shapeEditor.add(countField, gbc);


        resetButton = new JButton("Form zurücksetzen");

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        JButton createButton = new JButton("Form erstellen");
        createButton.setEnabled(false);
        createButton.addActionListener(e->{
            if((int) countField.getValue()>0&& !editshapes.isEmpty()){

                shapes.add(new Shape(new ArrayList<>(editshapes), (int) countField.getValue()));
                resetButton.setEnabled(false);
                createButton.setEnabled(false);
                xField.setValue(0);
                yField.setValue(0);
                shapeExists=true;
                shapeEPanel.setCoords(editshapes);
                shapeEPanel.revalidate();
                shapeEPanel.repaint();
                slp.setShapes(shapes);
                slp.refresh();
                checks();
                editshapes.clear();
            }
        });
        shapeEditor.add(createButton, gbc);
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 4;

        resetButton.setEnabled(false);
        resetButton.addActionListener(e -> {
            editshapes.clear();
            resetButton.setEnabled(false);
            createButton.setEnabled(false);
            shapeEPanel.setCoords(editshapes);
            shapeEPanel.revalidate();
            shapeEPanel.repaint();
        });
        shapeEditor.add(resetButton, gbc);

        addButton.addActionListener(e->{

            editshapes.add(new Coordinate2D((int)xField.getValue(), (int) yField.getValue()));
            createButton.setEnabled(true);
            resetButton.setEnabled(true);
            shapeEPanel.setCoords(editshapes);
            shapeEPanel.revalidate();
            shapeEPanel.repaint();
        });


    }
    public void checks(){
        if(shapes.isEmpty()){
            shapeExists=false;
        }
        if(shapeExists&&fieldExists){
            safe.setEnabled(true);
            test.setEnabled(true);
        }else {
            safe.setEnabled(false);
            test.setEnabled(false);
        }
    }
    private void getBottom(){
        if(shap!=null)remove(shap);
        ShapeEListPanel listPanel = new ShapeEListPanel(shapes,this);
        slp = listPanel;
         shap = new JScrollPane(listPanel, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
    }

    private JPanel getTop() {
        JPanel top = new JPanel();
        top.setBackground(Color.LIGHT_GRAY);
        NumberFormat integerField;
        integerField = NumberFormat.getIntegerInstance();

        NumberFormatter formatter = new NumberFormatter(integerField);
        formatter.setValueClass(Integer.class);
        formatter.setAllowsInvalid(false);

        formatter.setMinimum(0);
        JFormattedTextField width = new JFormattedTextField(formatter);
        JFormattedTextField height = new JFormattedTextField(formatter);
        height.setColumns(5);
        width.setColumns(5);
        height.setValue(2);
        width.setValue(2);
        top.add(new JLabel("Breite:"));
        top.add(width);
        top.add(new JLabel("Höhe:"));
        top.add(height);

        JButton erstellen = new JButton("Erstellen");
        top.add(erstellen);
        erstellen.addActionListener(e->{
            if((int)height.getValue()>=2 && (int)width.getValue()>=2){
                if(fieldMap!=null)fieldMap.clear();
                fieldMap=new HashMap<>();
                for (int col =0; col<(int)width.getValue();col++){
                    for(int row =0;row<(int)height.getValue();row++){
                        GameFieldElement el = new Cell(new Coordinate2D(col,row), new GameFieldItem(GameFieldItemType.BLUE));
                        fieldMap.put(new Coordinate2D(col,row), el);
                    }
                }
                heightofMap=(int)height.getValue();
                widthofMap = (int)width.getValue();
                levelVisual();
                fieldExists=true;



                checks();
            }
        });
        safe = new JButton("Level speichern");
        safe.addActionListener(e->{
            if(setLevel()) {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File saveFile = fileChooser.getSelectedFile();
                    try (OutputStream out = new FileOutputStream(saveFile)) {
                        LevelParser.writeLevelToStream(LevelParser.parseStreamToLevel(new ByteArrayInputStream(level.toByteArray())), out);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this,
                                "Fehler beim Speichern: " + ex.getMessage(),
                                "Fehler", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        top.add(safe);
        safe.setEnabled(false);

        test = new JButton("Level testen");
        test.addActionListener(e->{
            if(setLevel()) {
                base.testLevel(level);
            }
        });
        top.add(test);
        test.setEnabled(false);

        JButton reset = new JButton("Editor zurücksetzen");
        reset.addActionListener(e->{
            shapeExists=false;
            fieldExists=false;
            if(fieldMap!=null)fieldMap.clear();

            shapes = new ArrayList<>();
            slp.setShapes(shapes);
            slp.refresh();

            if(levelVis !=null) remove(levelVis);
            levelVis = new JPanel();
            levelVis.setBackground(Color.GRAY);
            add(levelVis, BorderLayout.CENTER);
            shapeEPanel.
            revalidate();
            repaint();
            resetButton.doClick();
            checks();

        });
        top.add(reset);


        return top;
    }

    public void levelVisual(){
        if(levelVis!=null){
            levelVis.removeAll();
            remove(levelVis);
        }

        if(!fieldMap.isEmpty()){
            levelVis=new LevelEPanel(fieldMap);
            levelVis.setBackground(Color.gray);
            add(levelVis, BorderLayout.CENTER);
            levelVis.revalidate();
            levelVis.repaint();
        }
    }
    private boolean setLevel(){
        for(Coordinate2D c:fieldMap.keySet()){
            if((c.getY()==0||c.getY()==heightofMap-1)&& fieldMap.get(c).getType()== GameFieldElementType.FALLTHROUGH){
                JOptionPane.showMessageDialog(
                        null,
                        "Fallthrough kann nicht oben oder unten sein",
                        "Ein Fehler ist aufgetreten!",

                        JOptionPane.ERROR_MESSAGE
                );
                return false;
            }
            if(fieldMap.get(c).getType()== GameFieldElementType.FALLTHROUGH&& fieldMap.get(new Coordinate2D(c.getX(),c.getY()-1)).getType()==GameFieldElementType.BLOCK){
                JOptionPane.showMessageDialog(
                        null,
                        "Fallthrough kann nicht unter Block sein",
                        "Ein Fehler ist aufgetreten!",
                        JOptionPane.ERROR_MESSAGE
                );
                return false;
            }
            if(c.getY()!=heightofMap-1&& fieldMap.get(c).getType()==GameFieldElementType.CELL){
                Coordinate2D next = new Coordinate2D(c.getX(),c.getY()+1);
                while(fieldMap.get(next).getType()==GameFieldElementType.FALLTHROUGH){
                    next = new Coordinate2D(next.getX(),next.getY()+1);
                }
                if(fieldMap.get(next).getType()==GameFieldElementType.BLOCK&&fieldMap.get(new Coordinate2D(next.getX(),next.getY()-1)).getType()==GameFieldElementType.FALLTHROUGH){
                    JOptionPane.showMessageDialog(
                            null,
                            "Fallthrough kann nicht über Block sein",
                            "Ein Fehler ist aufgetreten!",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return false;
                }
                if(fieldMap.get(next).getType()==GameFieldElementType.BLOCK) continue;
                if(fieldMap.get(c).getItem().isPresent() && fieldMap.get(next).getItem().isEmpty()){
                    JOptionPane.showMessageDialog(
                            null,
                            "Leeres Feld kann keine Items über sich haben",
                            "Ein Fehler ist aufgetreten!",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return false;
                }

                fieldMap.get(c).setSuccessor(fieldMap.get(next));
                fieldMap.get(next).setPredecessor(fieldMap.get(c));
            }
        }
        for(Shape s: shapes){
            for (Coordinate2D c:s.getPoints()){
                if(c.getX()>=widthofMap||c.getY()>=heightofMap){
                    JOptionPane.showMessageDialog(
                            null,
                            "Formen zu groß",
                            "Ein Fehler ist aufgetreten!",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return false;
                }
            }
        }
        level=new ByteArrayOutputStream();
        level.reset();
        LevelParser.writeLevelToStream(new Level(fieldMap,shapes),level);
        return true;
    }

}
