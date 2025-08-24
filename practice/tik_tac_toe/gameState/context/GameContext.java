package lld.practice.tik_tac_toe.gameState.context;

import lld.practice.tik_tac_toe.gameState.GameState;
import lld.practice.tik_tac_toe.gameState.concrete.XTurnState;
import lld.practice.tik_tac_toe.utils.Player;

public class GameContext {
    private GameState currentState;

    public GameContext(){
            this.currentState = new XTurnState();
    }

    public void setCurrState(GameState state){
        this.currentState = state;
    }

    public void next(Player player, boolean hasWon){
        currentState.next(this,player,hasWon);
    }

    public boolean isGameOver(){
        return currentState.isGameOver();
    }

    public GameState getCurrState(){
        return this.currentState;
    }

}
