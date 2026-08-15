package jpp.tcrush.gamelogic;

import jpp.tcrush.gamelogic.utils.Coordinate2D;

import java.util.*;
import java.util.stream.Collectors;

public class Shape {
    private int amount;
    private List<Coordinate2D> points;
    private String name;


    public Shape(List<Coordinate2D> points,String name, int amount){
        if(points==null|| name ==null|| amount<=0|| points.isEmpty()) throw new IllegalArgumentException();
        this.amount=amount;
        this.points=points;
        this.name=name;
    }
    public Shape(List<Coordinate2D> points, int amount){
        if(points==null|| amount<=0|| points.isEmpty()) throw new IllegalArgumentException();
        this.amount=amount;
        this.points=points;
        this.name= null;
    }
    public Shape(Shape other){
        this.amount = other.getAmount();
        this.points=other.getPoints();
        this.name=other.name;
    }

    public List<Coordinate2D> getPoints() {
        return Collections.unmodifiableList(points);
    }

    public int getAmount() {
        return amount;
    }
    public boolean reduceAmount(){
        amount--;
        return amount>0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shape shape = (Shape) o;
        Set<String> thisPoints = this.points.stream()
                .map(p -> p.getX() + "," + p.getY())
                .collect(Collectors.toSet());
        Set<String> otherPoints = shape.points.stream()
                .map(p -> p.getX() + "," + p.getY())
                .collect(Collectors.toSet());

        return thisPoints.equals(otherPoints);
    }

    @Override
    public int hashCode() {
        return this.points.stream()
                .map(p -> p.getX() + "," + p.getY())
                .collect(Collectors.toSet())
                .hashCode();
    }

    @Override
    public String toString() {
        if(name!=null){
            return amount+":"+name;
        }else {
            String s=amount+":";
            for(Coordinate2D c: points){
                s=s+"("+c.getX()+","+c.getY()+");";
            }
            return s;
        }

    }

    public static Shape getPointShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        return new Shape(l,"point", amount);
    }
    public static Shape getsRowShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(-1,0));
        return new Shape(l,"sRow", amount);
    }
    public static Shape getsColumnShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(0,1));
        return new Shape(l,"sColumn", amount);
    }
    public static Shape getRowShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(1,0));
        l.add(new Coordinate2D(-1,0));
        return new Shape(l,"row", amount);
    }
    public static Shape getColumnShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(0,1));
        l.add(new Coordinate2D(0,2));
        return new Shape(l,"column", amount);
    }
    public static Shape getUpTShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(0,1));
        l.add(new Coordinate2D(1,0));
        l.add(new Coordinate2D(-1,0));
        return new Shape(l,"upT", amount);
    }
    public static Shape getDownTShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(0,1));
        l.add(new Coordinate2D(1,1));
        l.add(new Coordinate2D(-1,1));
        return new Shape(l,"downT", amount);
    }
    public static Shape getRightTShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(0,1));
        l.add(new Coordinate2D(1,1));
        l.add(new Coordinate2D(0,2));
        return new Shape(l,"rightT", amount);
    }
    public static Shape getLeftTShape(int amount){
        List<Coordinate2D> l = new ArrayList<>();
        l.add(new Coordinate2D(0,0));
        l.add(new Coordinate2D(0,1));
        l.add(new Coordinate2D(-1,1));
        l.add(new Coordinate2D(0,2));
        return new Shape(l,"leftT", amount);
    }



}
