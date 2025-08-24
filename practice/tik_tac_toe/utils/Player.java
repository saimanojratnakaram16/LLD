package lld.practice.tik_tac_toe.utils;

import lld.practice.tik_tac_toe.commonEnum.Symbol;
import lld.practice.tik_tac_toe.playerStrategies.PlayerStrategy;

public class Player {
    Symbol symbol;
    PlayerStrategy playerStrategy;

    public Player(Symbol symbol, PlayerStrategy strategy){
        this.symbol = symbol;
        this.playerStrategy = strategy;
    }

    public Symbol getSymbol(){
        return this.symbol;
    }

    public Position makeMove(Board b){
        return playerStrategy.makeMove(b);
    }

    public PlayerStrategy getPlayerStrategy(){
        return playerStrategy;
    }
}
