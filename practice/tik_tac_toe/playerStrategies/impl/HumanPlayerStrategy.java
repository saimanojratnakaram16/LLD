package lld.practice.tik_tac_toe.playerStrategies.impl;

import lld.practice.tik_tac_toe.utils.Board;
import lld.practice.tik_tac_toe.utils.Position;
import lld.practice.tik_tac_toe.playerStrategies.PlayerStrategy;

import java.util.Scanner;

public class HumanPlayerStrategy implements PlayerStrategy {
    Scanner scanner = new Scanner(System.in);
    String playerName;

    public HumanPlayerStrategy(String name){
        this.playerName = name;
    }

    public Position makeMove(Board board){
        while(true){
            try{
                int row = scanner.nextInt();
                int col = scanner.nextInt();

                Position move = new Position(row,col);
                if(board.isValidMove(move)){
                    return move;
                }
                System.out.println("Invalid Move try again");
            }catch (Exception e){
                System.out.println(
                        "Invalid input. Please enter row and column as numbers.");
                scanner.nextLine();
            }
        }

    }
}
