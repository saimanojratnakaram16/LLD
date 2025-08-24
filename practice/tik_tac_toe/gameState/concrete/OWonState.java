package lld.practice.tik_tac_toe.gameState.concrete;

import lld.practice.tik_tac_toe.gameState.GameState;
import lld.practice.tik_tac_toe.gameState.context.GameContext;
import lld.practice.tik_tac_toe.utils.Player;

public class OWonState implements GameState {
    @Override
    public void next(GameContext context, Player player, boolean hasWon) {
        // Game over, no next state
    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}
