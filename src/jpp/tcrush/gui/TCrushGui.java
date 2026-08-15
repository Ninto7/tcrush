package jpp.tcrush.gui;

import jpp.tcrush.gamelogic.Level;
import jpp.tcrush.gamelogic.Shape;
import jpp.tcrush.parse.LevelParser;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class TCrushGui extends JFrame {
    private Level currentLevel;
    private ByteArrayOutputStream savedLevel;
    private JLabel status;
    private JPanel level;
    private JScrollPane shap;
    private ShapeListPanel slp;
    private Shape selectedShape;
    private JFrame levelEdit;
    private JButton levelE;
    private JButton levelSave;
    private JButton levelReset;

    public TCrushGui(){
        super("TCrush");
        selectedShape=null;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        currentLevel =null;
        savedLevel =new ByteArrayOutputStream();
        status = new JLabel("wähle ein Level", SwingConstants.CENTER);
        shap= null;
        levelEdit=null;

        JPanel top = getTop();
        add(top, BorderLayout.NORTH);



        level = new JPanel();
        level.setLayout(new BorderLayout());
        level.setBackground(Color.gray);
        level.add(status,BorderLayout.CENTER);
        add(level,BorderLayout.CENTER);

        setVisible(true);
    }

    public Shape getSelectedShape() {
        return selectedShape;
    }

    public void setCurrentLevel(Level currentLevel) {
        this.currentLevel = currentLevel;

    }
    public void closeEditor(){
        levelE.setEnabled(true);
    }

    public void testLevel(ByteArrayOutputStream l){
        try {
            currentLevel = LevelParser.parseStreamToLevel(new ByteArrayInputStream(l.toByteArray()));
            savedLevel.reset();
            LevelParser.writeLevelToStream(currentLevel, savedLevel);
            levelSave.setEnabled(true);
            levelReset.setEnabled(true);
            status.setVisible(false);


            levelVis();

        }catch (Exception ex){
            JOptionPane.showMessageDialog(
                    null,
                    "Invalide Datei",
                    "Ein Fehler ist aufgetreten!",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private JPanel getTop() {
        JPanel top = new JPanel();
        top.setBackground(Color.LIGHT_GRAY);
        JButton levelLoader = new JButton("Level laden");
        levelSave =new JButton("Level speichern");
        levelSave.setEnabled(false);
        levelReset = new JButton("Level zurücksetzten");
        levelReset.setEnabled(false);
        levelE = new JButton("Level Editor");

        top.add(levelLoader);
        top.add(levelSave);
        top.add(levelReset);
        top.add(levelE);

        levelLoader.addActionListener(e->{
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);
            if(result==JFileChooser.APPROVE_OPTION){
                File selectedFile=fileChooser.getSelectedFile();
                try (InputStream in = new FileInputStream(selectedFile)){
                    currentLevel = LevelParser.parseStreamToLevel(in);
                    savedLevel.reset();
                    LevelParser.writeLevelToStream(currentLevel, savedLevel);
                    levelSave.setEnabled(true);
                    levelReset.setEnabled(true);
                    status.setVisible(false);


                    levelVis();

                }catch (Exception ex){
                    JOptionPane.showMessageDialog(
                            null,
                            "Invalide Datei",
                            "Ein Fehler ist aufgetreten!",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        levelSave.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File saveFile = fileChooser.getSelectedFile();
                try (OutputStream out = new FileOutputStream(saveFile)){
                    LevelParser.writeLevelToStream(currentLevel,out);
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(this,
                            "Fehler beim Speichern: " + ex.getMessage(),
                            "Fehler", JOptionPane.ERROR_MESSAGE);
                }
            }
            });



        levelReset.addActionListener(e->{
            InputStream in = new ByteArrayInputStream(savedLevel.toByteArray());
            currentLevel = LevelParser.parseStreamToLevel(in);
            selectedShape=null;
            levelVis();
        });
        levelE.addActionListener(e->{
            levelEdit = new LevelEditor(this);
            levelE.setEnabled(false);
        });
        return top;
    }
    public void deHighlight(){
        slp.unHighlight();
    }

    private JScrollPane getBottom() {
        if(shap!=null)remove(shap);
        ShapeListPanel listPanel = new ShapeListPanel(currentLevel.getAllowedShapes(),this);
        slp = listPanel;
        return new JScrollPane(listPanel, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

    }

    public void setSelectedShape(Shape selectedShape) {
        this.selectedShape = selectedShape;
    }

   public void levelVis(){

        level.removeAll();

        if(currentLevel!=null){
            if(currentLevel.isWon()){
                status.setText("Level gelöst!");
                level.add(status, BorderLayout.CENTER);
                status.setVisible(true);
                remove(shap);
                return;
            }else if(!currentLevel.canMakeAnyMove()){
                status.setText("Level fehlgeschlagen! Kein Zug mehr möglich");
                level.add(status, BorderLayout.CENTER);
                status.setVisible(true);
                remove(shap);
                return;
            }
            level.add(new LevelPanel(currentLevel,this), BorderLayout.CENTER);
            level.revalidate();
            level.repaint();

            shap = getBottom();
            add(shap, BorderLayout.SOUTH);
            shap.revalidate();
            shap.repaint();


        }else {
            level.add(status, BorderLayout.CENTER);
        }



    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(TCrushGui::new);
    }
}
