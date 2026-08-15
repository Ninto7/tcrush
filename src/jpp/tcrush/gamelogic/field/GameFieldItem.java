package jpp.tcrush.gamelogic.field;

import jpp.tcrush.gamelogic.utils.Coordinate2D;
import jpp.tcrush.gamelogic.utils.Move;

public class GameFieldItem {
    private final GameFieldItemType type;
    private boolean isOnMove;
    private Coordinate2D pos;

    public GameFieldItem(GameFieldItemType type){
        this.type=type;
        isOnMove=false;
    }

    public GameFieldItemType getType() {
        return type;
    }

    public void startMove(Coordinate2D startPosition){
        if(startPosition== null)throw new IllegalArgumentException();
        if(isOnMove) throw new IllegalStateException();
        isOnMove=true;
        pos=startPosition;
    }

    public Move endMove(Coordinate2D endPosition){
        if(endPosition==null) throw new IllegalArgumentException();
        if (!isOnMove) throw new IllegalStateException();
        isOnMove=false;
        return new Move(pos,endPosition);

    }
    public boolean isOnMove(){
        return isOnMove;
    }

}
