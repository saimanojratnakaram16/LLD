package lld.practice.tik_tac_toe.gameState;

import lld.practice.tik_tac_toe.gameState.context.GameContext;
import lld.practice.tik_tac_toe.utils.Player;

public interface GameState {

    void next(GameContext gameContext, Player player, boolean hasWon);

    boolean isGameOver();
}
