package lld.practice.tik_tac_toe.utils;

public class Position {
    int row;
    int col;
    public Position(int row,int col){
        this.row = row;
        this.col = col;
    }

    @Override
    public String toString(){
        return "( "+ row +", "+ col + " )";
    }

    @Override
    public boolean equals(Object obj){
        if(obj==this) return true;
        if( !(obj instanceof Position)) return false;
        Position other = (Position) obj;
        return this.row == other.row && this.col == other.col;
    }

    @Override
    public int hashCode(){
        return 30*row+col;
    }
}
