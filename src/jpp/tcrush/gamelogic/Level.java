package jpp.tcrush.gamelogic;

import jpp.tcrush.gamelogic.field.*;
import jpp.tcrush.gamelogic.utils.Coordinate2D;
import jpp.tcrush.gamelogic.utils.Move;

import java.util.*;

public class Level {
    private Map<Coordinate2D, GameFieldElement> fieldMap;
    private List<Shape> allowedShapes;

    public Level(Map<Coordinate2D, GameFieldElement> fieldMap, List<Shape> allowedShapes){
        if(fieldMap==null||allowedShapes==null||allowedShapes.isEmpty()||fieldMap.isEmpty()) throw new IllegalArgumentException();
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

        int width = maxX - minX + 1;
        int height = maxY - minY + 1;

        if (width < 2 || height < 2) {
            throw new IllegalArgumentException("Spielfeld muss mindestens 2x2 groß sein");
        }

        if (fieldMap.size() != width * height) {
            throw new IllegalArgumentException("Spielfeld muss ein gefülltes Rechteck bilden");
        }


        this.fieldMap=fieldMap;
        this.allowedShapes=allowedShapes;
    }
   /* public Level(Level other){
        this.fieldMap = new HashMap<>();
        for (Map.Entry<Coordinate2D,GameFieldElement> entry: other.fieldMap.entrySet()){
            Coordinate2D cor= new Coordinate2D(entry.getKey().getX(),entry.getKey().getY());
            switch (entry.getValue().getType()){
                case GameFieldElementType.FALLTHROUGH -> {
                    this.fieldMap.put(cor, new Fallthrough(cor));
                }
                case GameFieldElementType.BLOCK -> {
                    this.fieldMap.put(cor, new Block(cor));
                }
                case GameFieldElementType.CELL -> {
                    if(entry.getValue().getItem().isPresent()) {
                        this.fieldMap.put(cor, new Cell(cor, entry.getValue().getItem().get()));
                    }else {
                        this.fieldMap.put(cor, new Cell(cor, null));
                    }
                }
            }
        }
        this.allowedShapes = new ArrayList<>();
        for(Shape s: other.allowedShapes){
            this.allowedShapes.add(new Shape(s));
        }
    }*/

    public int getHeight(){
        int h=0;
        for(Coordinate2D c: fieldMap.keySet()){
            if(c.getY()>h) h=c.getY();
        }
        return h+1;
    }

    public int getWidth(){
        int h=0;
        for(Coordinate2D c: fieldMap.keySet()){
            if(c.getX()>h) h=c.getX();
        }
        return h+1;
    }

    public Map<Coordinate2D,GameFieldElement> getField(){
        return Collections.unmodifiableMap(fieldMap);
    }

    public List<Shape> getAllowedShapes(){
        return Collections.unmodifiableList(allowedShapes);
    }

    public Optional<Collection<Coordinate2D>> fit(Shape shape, Coordinate2D position){
        if(shape==null||position==null) throw new IllegalArgumentException();
        List<Coordinate2D> l =shape.getPoints();
        Collection<Coordinate2D> c= new ArrayList<>();
        Coordinate2D start = new Coordinate2D(position.getX()+l.getFirst().getX(), position.getY()-l.getFirst().getY());
        if(!fieldMap.containsKey(start)) return Optional.empty();
        if(fieldMap.get(start).getType()!= GameFieldElementType.CELL) return Optional.empty();
        if(fieldMap.get(start).getItem().isEmpty()) return Optional.empty();
        GameFieldItem item = fieldMap.get(start).getItem().get();
        for(Coordinate2D pos: l){
            Coordinate2D cord= new Coordinate2D(position.getX()+pos.getX(), position.getY()-pos.getY());
            if(!fieldMap.containsKey(cord)) return Optional.empty();
            if(fieldMap.get(cord).getType()!= GameFieldElementType.CELL) return Optional.empty();
            if(fieldMap.get(cord).getItem().isEmpty()) return Optional.empty();
            if(fieldMap.get(cord).getItem().get().getType()== item.getType()){
                c.add(cord);
            }else return Optional.empty();
        }
        return Optional.of(c);

    }

    public Collection<Move> setShapeAndUpdate(Shape shape, Coordinate2D position){
        if(shape==null||position==null||fit(shape,position).isEmpty()|| !getAllowedShapes().contains(shape)) throw new IllegalArgumentException();
        //System.out.println(position.toString());
        Collection<Coordinate2D> c = fit(shape,position).get();
        Collection<Move> m =new ArrayList<>();
        for (Coordinate2D coord:c){
            fieldMap.get(coord).setItem(Optional.empty());
        }
        for (Coordinate2D coord:c){
            if(fieldMap.get(coord).getPredecessor().isPresent()){
                fieldMap.get(coord).getPredecessor().get().update(m);
            }
        }
        Shape toRemove=null;
        for (Shape s: allowedShapes){
            if(s.equals(shape)){
                if(!s.reduceAmount()) toRemove=s;
                break;
            }

        }
        if (toRemove!=null) allowedShapes.remove(toRemove);
        return m;
    }

    public boolean isWon(){
        for (GameFieldElement e: fieldMap.values()){
            if(e.getType() == GameFieldElementType.CELL){
                if (e.getItem().isPresent()) return false;
            }
        }
        return true;
    }

    public boolean canMakeAnyMove(){
        for(Shape s:allowedShapes){
            for (Coordinate2D c: fieldMap.keySet()){
                if(fit(s,c).isPresent()) return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String s="TCrush-LevelDefinition:\n";
        for (int i = 0; i < getHeight(); i++) {
            for (int j = 0; j < getWidth(); j++) {
                s=s+fieldMap.get(new Coordinate2D(j,i)).toString();
            }
            s=s+"\n";
        }
        s=s+"\nShapes:";
        for (Shape shape:allowedShapes){
            s=s+"\n"+shape.toString();
        }
        return s;
    }
}
