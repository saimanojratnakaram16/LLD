package lld.practice.tik_tac_toe.gameState.concrete;

import lld.practice.tik_tac_toe.commonEnum.Symbol;
import lld.practice.tik_tac_toe.gameState.GameState;
import lld.practice.tik_tac_toe.gameState.context.GameContext;
import lld.practice.tik_tac_toe.utils.Player;

public class XTurnState implements GameState {

    @Override
    public void next(GameContext gameContext, Player player, boolean hasWon){
        if(hasWon){
            gameContext.setCurrState(player.getSymbol()== Symbol.X ? new XWonState() : new OWonState());
        }else {
            gameContext.setCurrState(new OTurnState());
        }
    }

    @Override
    public boolean isGameOver(){
        return false;
    }

}
