package models;

import java.util.Scanner;

public class Human extends Player {
    private Scanner scanner = new Scanner(System.in);

    public Human(String name, Symbol symbol) {
        super(name, symbol, PlayerType.HUMAN);
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println("In which row, do you need to make the move?");
        int row = scanner.nextInt();

        System.out.println("In which column, do you need to make the move?");
        int column = scanner.nextInt();

        return new Move(this, new Cell(row, column));
    }
}
