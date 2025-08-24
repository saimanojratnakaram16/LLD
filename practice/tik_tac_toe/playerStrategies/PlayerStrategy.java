package lld.practice.tik_tac_toe.playerStrategies;

import lld.practice.tik_tac_toe.utils.Board;
import lld.practice.tik_tac_toe.utils.Position;

public interface PlayerStrategy {

    Position makeMove(Board board);
}
