package jpp.tcrush.parse;

import jpp.tcrush.gamelogic.Shape;
import jpp.tcrush.gamelogic.field.GameFieldElement;
import jpp.tcrush.gamelogic.field.GameFieldElementType;
import jpp.tcrush.gamelogic.field.GameFieldItem;
import jpp.tcrush.gamelogic.field.GameFieldItemType;
import jpp.tcrush.gamelogic.utils.Coordinate2D;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ParserUtils {


    public static Coordinate2D parseStringToCoordinate(String s){
        Pattern p = Pattern.compile("^\\((-?\\d+),(-?\\d+)\\)");
        Matcher m = p.matcher(s.trim());
        if(m.matches()){
            return new Coordinate2D(Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2)));
        }else throw new InputMismatchException();
    }
    public static Shape parseStringToShape(String s){
        Pattern name = Pattern.compile("^(\\d+):(point|sRow|sColumn|row|column|upT|downT|rightT|leftT)");
        Pattern zahl = Pattern.compile("^(\\d+):((\\(-?\\d+,-?\\d+\\);)+)$");
        Matcher mname = name.matcher(s.trim());
        Matcher mzahl = zahl.matcher(s.trim());
        if(mname.matches()){
            switch (mname.group(2)){
                case "point" -> {
                    return Shape.getPointShape(Integer.parseInt(mname.group(1)));
                }
                case "sRow" -> {
                    return Shape.getsRowShape(Integer.parseInt(mname.group(1)));
                }
                case "sColumn" -> {
                    return Shape.getsColumnShape(Integer.parseInt(mname.group(1)));
                }
                case "row" -> {
                    return Shape.getRowShape(Integer.parseInt(mname.group(1)));
                }
                case "column" -> {
                    return Shape.getColumnShape(Integer.parseInt(mname.group(1)));
                }
                case "upT" -> {
                    return Shape.getUpTShape(Integer.parseInt(mname.group(1)));
                }
                case "downT" -> {
                    return Shape.getDownTShape(Integer.parseInt(mname.group(1)));
                }
                case "rightT" -> {
                    return Shape.getRightTShape(Integer.parseInt(mname.group(1)));
                }
                case "leftT" -> {
                    return Shape.getLeftTShape(Integer.parseInt(mname.group(1)));
                }
                case null, default -> throw new InputMismatchException();
            }
        } else if (mzahl.matches()) {

            String part = mzahl.group(2);
            Pattern p = Pattern.compile("\\((-?\\d+),(-?\\d+)\\);");
            Matcher m = p.matcher(part.trim());
            List<Coordinate2D> l = new ArrayList<>();
            while (m.find()){
                l.add(new Coordinate2D(Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2))));
            }
            return new Shape(l,Integer.parseInt(mzahl.group(1)));

        } else throw new InputMismatchException();
    }

    public static Map<Coordinate2D, GameFieldElement> parseStringToFieldMap(String s){
        Map<Coordinate2D, GameFieldElement> map = new HashMap<>();
        Pattern p = Pattern.compile("(([bgrypBon#+]+)\n?)+");
        Matcher m = p.matcher(s);
        if(m.matches()){
            String[] lines = s.split("\n");
            for(int y =0; y<lines.length;y++){
                String line = lines[y].trim();
                for(int x=0; x<line.length();x++){
                    switch (line.charAt(x)){
                        case 'b'-> {
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(new GameFieldItem(GameFieldItemType.BLUE),new Coordinate2D(x,y)));
                        }
                        case 'g' ->{
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(new GameFieldItem(GameFieldItemType.GREEN),new Coordinate2D(x,y)));
                        }
                        case 'r' -> {
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(new GameFieldItem(GameFieldItemType.RED),new Coordinate2D(x,y)));
                        }
                        case 'y' -> {
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(new GameFieldItem(GameFieldItemType.YELLOW),new Coordinate2D(x,y)));
                        }
                        case 'p' -> {
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(new GameFieldItem(GameFieldItemType.PURPLE),new Coordinate2D(x,y)));
                        }
                        case 'B' -> {
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(new GameFieldItem(GameFieldItemType.BLACK),new Coordinate2D(x,y)));
                        }
                        case 'o' -> {
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(new GameFieldItem(GameFieldItemType.ORANGE),new Coordinate2D(x,y)));
                        }
                        case 'n' -> {
                            map.put(new Coordinate2D(x,y),GameFieldElement.createCell(null,new Coordinate2D(x,y)));
                        }
                        case '#' ->{
                            map.put(new Coordinate2D(x,y),GameFieldElement.createBlock(new Coordinate2D(x,y)));
                        }
                        case '+' ->{
                            map.put(new Coordinate2D(x,y), GameFieldElement.createFallthrough(new Coordinate2D(x,y)));
                        }

                    }
                }
            }
            int[] val= checkMap(map);
            for (int y = 0; y < val[3]; y++) {
                for (int x = 0; x < val[1]+1; x++) {

                    Coordinate2D c = new Coordinate2D(x,y);
                    Coordinate2D suc = new Coordinate2D(x,y+1);
                    GameFieldElement g = map.get(c);
                    if(g.getType()!= GameFieldElementType.CELL) continue;
                    GameFieldElement sucs = map.get(suc);
                    while (sucs.getType()==GameFieldElementType.FALLTHROUGH){
                        suc = new Coordinate2D(x,sucs.getPos().getY()+1);
                        sucs=map.get(suc);
                    }
                    if(!(sucs.getType()== GameFieldElementType.BLOCK)){
                        g.setSuccessor(sucs);
                        sucs.setPredecessor(g);
                    }

                }
            }
            return map;


        }else throw new InputMismatchException();

    }
    public static int[] checkMap(Map<Coordinate2D,GameFieldElement> map){
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (Coordinate2D c : map.keySet()) {
            minX = Math.min(minX, c.getX());
            maxX = Math.max(maxX, c.getX());
            minY = Math.min(minY, c.getY());
            maxY = Math.max(maxY, c.getY());
        }

        int width = maxX - minX + 1;
        int height = maxY - minY + 1;

        if (width < 2 || height < 2) {
            throw new InputMismatchException("Spielfeld muss mindestens 2x2 groß sein");
        }

        if (map.size() != width * height) {
            throw new InputMismatchException("Spielfeld muss ein gefülltes Rechteck bilden");
        }

        for(Coordinate2D c: map.keySet()){
            if(c.getY() == minY && map.get(c).getType() == GameFieldElementType.FALLTHROUGH){
                throw new InputMismatchException("Fallthrough ganz Oben");
            }
            if(c.getY() == maxY && map.get(c).getType() == GameFieldElementType.FALLTHROUGH){
                throw new InputMismatchException("Fallthrough ganz Unten");
            }
            if(map.get(c).getType() == GameFieldElementType.FALLTHROUGH && map.get(new Coordinate2D(c.getX(),c.getY()-1)).getType()==GameFieldElementType.BLOCK){
                throw new InputMismatchException("Fallthrough unter Block");
            }
            if(map.get(c).getType() == GameFieldElementType.FALLTHROUGH && map.get(new Coordinate2D(c.getX(),c.getY()+1)).getType()==GameFieldElementType.BLOCK){
                throw new InputMismatchException("Fallthrough über Block");
            }
        }
        int[] val = new int[4];
        val[0] = minX;
        val[1]= maxX;
        val[2]=minY;
        val[3] = maxY;
        return val;

    }

}
