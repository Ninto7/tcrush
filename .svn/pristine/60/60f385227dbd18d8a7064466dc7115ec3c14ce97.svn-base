package jpp.tcrush.gamelogic.field;

import jpp.tcrush.gamelogic.utils.Coordinate2D;
import jpp.tcrush.gamelogic.utils.Move;

import java.util.Collection;
import java.util.Optional;

public class Fallthrough implements GameFieldElement{
    Coordinate2D pos;

    public Fallthrough(Coordinate2D pos){
        this.pos=pos;
    }


    @Override
    public Optional<GameFieldItem> getItem() {
        throw new UnsupportedOperationException();
    }

    @Override
    public GameFieldElementType getType() {
        return GameFieldElementType.FALLTHROUGH;
    }

    @Override
    public Optional<GameFieldElement> getPredecessor() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Optional<GameFieldElement> getSuccessor() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Coordinate2D getPos() {
        return pos;
    }

    @Override
    public void setItem(Optional<GameFieldItem> item) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void setPredecessor(GameFieldElement field) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void setSuccessor(GameFieldElement field) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void update(Collection<Move> move) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void fallThru(Collection<Move> move, GameFieldElement origin) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String toString() {
        return "+";
    }
}
