package jpp.tcrush.gamelogic.field;

import jpp.tcrush.gamelogic.utils.Coordinate2D;
import jpp.tcrush.gamelogic.utils.Move;

import java.util.Collection;
import java.util.Optional;

public class Cell implements GameFieldElement{
    private Coordinate2D pos;
    private Optional<GameFieldItem> item;
    private Optional<GameFieldElement> pre;
    private Optional<GameFieldElement> suc;

    public Cell(Coordinate2D pos, GameFieldItem item){
        this.pos=pos;
        this.item=Optional.ofNullable(item);
        pre=Optional.empty();
        suc=Optional.empty();

    }


    @Override
    public Optional<GameFieldItem> getItem() {
        return item;
    }

    @Override
    public GameFieldElementType getType() {
        return GameFieldElementType.CELL;
    }

    @Override
    public Optional<GameFieldElement> getPredecessor() {
        return pre;
    }

    @Override
    public Optional<GameFieldElement> getSuccessor() {
        return suc;
    }

    @Override
    public Coordinate2D getPos() {
        return pos;
    }

    @Override
    public void setItem(Optional<GameFieldItem> item) {
        this.item=item;
    }

    @Override
    public void setPredecessor(GameFieldElement field) {
        if(field==null) throw new IllegalArgumentException();
        pre = Optional.of(field);
    }

    @Override
    public void setSuccessor(GameFieldElement field) {
        if(field == null) throw new IllegalArgumentException();
        suc = Optional.of(field);
    }

    @Override
    public void update(Collection<Move> move) {
        if(getItem().isEmpty()) return;
        if(suc.isPresent()&& suc.get().getItem().isEmpty() ){
            suc.get().setItem(this.item);
            this.item=Optional.empty();

            suc.get().fallThru(move, this);
            if(pre.isPresent()) pre.get().update(move);
        }
    }

    @Override
    public void fallThru(Collection<Move> move, GameFieldElement origin) {
        if (suc.isPresent() && suc.get().getItem().isEmpty()) {
            suc.get().setItem(this.item);
            this.item = Optional.empty();
            suc.get().fallThru(move, origin);
        } else {

            move.add(new Move(origin.getPos(), getPos()));
        }
    }


    @Override
    public String toString() {
        if(item.isEmpty()) return "n";
        switch (item.get().getType()){
            case BLUE -> {
                return "b";
            }

            case GREEN -> {
                return "g";
            }
            case RED -> {
                return "r";
            }
            case YELLOW -> {
                return "y";
            }
            case PURPLE -> {
                return "p";
            }
            case BLACK -> {
                return "B";
            }
            case ORANGE -> {
                return "o";
            }
        }
        return "n";
    }
}
