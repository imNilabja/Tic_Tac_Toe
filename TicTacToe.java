package TicTacToe;
//Player-name,mark
//Board-mark,isFilled,hasWon
//Game-play

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

class Player {
    String name;
    Character mark;

    public Player(String name, Character mark) {
        this.name = name;
        this.mark = mark;
    }

}

class Board {
    int size;
    char[][] grid;

    public Board(int size) {
        this.size = size;
        grid = new char[size][size];

        for (int i = 0; i < size; i++) {
            Arrays.fill(grid[i], '.');
        }
    }

    public void printGrid() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println("");
        }
    }

    public boolean mark(int r, int c, char mark) {
        if (r < 0 || r >= size || c < 0 || c >= size || grid[r][c] != '.') {
            return false;
        }
        grid[r][c] = mark;
        return true;
    }

    public boolean isFilled() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == '.') {
                    return false;

                }
            }
        }
        return true;
    }

    public boolean hasWon(int r, int c, char mark) {
        boolean isRow = true, isCol = true, diagonal = true, antiDiagonal = true;

        for (int i = 0; i < size; i++) {
            if (grid[r][i] != mark)
                isRow = false;
            if (grid[i][c] != mark)
                isCol = false;
            if (grid[i][i] != mark)
                diagonal = false;
            if (grid[i][size - i - 1] != mark)
                antiDiagonal = false;
        }

        return isCol || isRow || diagonal || antiDiagonal;
    }
}

class Game {
    ArrayList<Player> players;
    Board board;
    Random rand = new Random();

    public Game(ArrayList<Player> players, Board board) {
        this.board = board;
        this.players = players;
    }

    public void play() {

        boolean won = false;

        while (!board.isFilled() && !won) {
            for (Player player : players) {
                int row = 0;
                int col = 0;
                boolean marked = false;
                System.out.println(player.name + " is choosing...");
                while (!marked) {
                    row = rand.nextInt(board.size);
                    col = rand.nextInt(board.size);
                    marked = board.mark(row, col, player.mark);
                }
                board.printGrid();

                if (board.hasWon(row, col, player.mark)) {
                    won = true;
                    System.out.println(player.name + " has won!!!");
                    break;
                } else if (board.isFilled()) {
                    System.out.println("Game is Draw!!!");
                    break;
                }
            }
        }
    }
}

public class TicTacToe {
    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player("Nil", 'X'));
        players.add(new Player("Rimil", 'O'));
        Board board = new Board(3);
        Game newGame = new Game(players, board);
        newGame.play();
    }

}