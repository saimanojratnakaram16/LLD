package lld.practice.tik_tac_toe;

import lld.practice.tik_tac_toe.playerStrategies.PlayerStrategy;
import lld.practice.tik_tac_toe.playerStrategies.impl.HumanPlayerStrategy;

public class PlayGame {
    public static void main(String[] args) {
        PlayerStrategy playerXStrategy = new HumanPlayerStrategy("Player X");
        PlayerStrategy playerOStrategy = new HumanPlayerStrategy("Player O");
        TicTacToeGame game = new TicTacToeGame(playerXStrategy, playerOStrategy, 3, 3);
        game.play();
    }
}
