package models;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BoardData {

    public BoardData() {}

    private char[][] board =
            {{' ',' ',' ',' ',' ',' ',' '},
            {' ',' ',' ',' ',' ',' ',' '},
            {' ',' ',' ',' ',' ',' ',' '},
            {' ',' ',' ',' ',' ',' ',' '},
            {' ',' ',' ',' ',' ',' ',' '},
            {' ',' ',' ',' ',' ',' ',' '}};
    private int last_row;
    private int last_column;
    private boolean is_red = true;

    public void resetBoard() {
        board = new char[][]
                {{' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' '}};
    }

    private Set<List<Integer>> diagonal1 = Set.of(
            List.of(0, 0), List.of(0, 1), List.of(0, 2),
            List.of(1, 0), List.of(1, 1),
            List.of(2, 0),
            List.of(3, 6),
            List.of(4, 5), List.of(4, 6),
            List.of(5, 4), List.of(5, 5), List.of(5, 6));

    private Set<List<Integer>> diagonal2 = Set.of(
            List.of(0, 6), List.of(0, 5), List.of(0, 4),
            List.of(1, 6), List.of(1, 5),
            List.of(2, 6),
            List.of(3, 0),
            List.of(4, 1), List.of(4, 0),
            List.of(5, 2), List.of(5, 1), List.of(5, 0));

    public int moveResult(int column) {
        for (int i = 5; i >= 0; i--) {
            if (board[i][column] == ' ') {
                last_row = i;
                last_column = column;
                if (is_red) {
                    board[i][column] = 'R';
                    is_red = false;
                }
                else {
                    board[i][column] = 'Y';
                    is_red = true;
                }
                return i;
            }
        }
        return -1;
    }

    public boolean verticalWin() {
        char colour = board[last_row][last_column];
        int streak = 0;
        for (int i = 0; i < 6; i++) {
            if (board[i][last_column] == colour) {
                streak++;
            }
            else {
                streak = 0;
            }
            if (streak == 4) {
                return true;
            }
        }
        return false;
    }

    public boolean horizontalWin() {
        char colour = board[last_row][last_column];
        int streak = 0;
        for  (int i = 0; i < 7; i++) {
            if ((board[last_row][i] == colour)) {
                streak++;
            }
            else {
                streak = 0;
            }
            if (streak == 4) {
                return true;
            }
        }
        return false;
    }

    public boolean diagonalWin() {
        char colour = board[last_row][last_column];
        int streak = 1;
        List<Integer> last_position = new ArrayList<>();
        int checking_row = last_row + 1;
        int checking_column = last_column - 1;
        last_position.add(last_row);
        last_position.add(last_column);

        while (checking_row < 6 && checking_column >= 0 && board[checking_row][checking_column] == colour) {
            streak++;
            checking_row++;
            checking_column--;
        }
        checking_row = last_row - 1;
        checking_column = last_column + 1;
        while (checking_row >= 0 && checking_column < 7 && board[checking_row][checking_column] == colour) {
            streak++;
            checking_row--;
            checking_column++;
        }
        if (streak >= 4) {
            return true;
        }
        streak = 1;
        checking_row = last_row + 1;
        checking_column = last_column + 1;
        while (checking_row < 6 && checking_column < 7 && board[checking_row][checking_column] == colour) {
            streak++;
            checking_row++;
            checking_column++;
        }
        checking_row = last_row - 1;
        checking_column = last_column - 1;
        while (checking_row >= 0 && checking_column >= 0 && board[checking_row][checking_column] == colour) {
            streak++;
            checking_row--;
            checking_column--;
        }
        if (streak >= 4) {
            return true;
        }
        return false;
    }
}

/**
 * buggy loop in vert win
 * while ((last_row +  streak) < board.length) {
 *             if (board[last_row +  streak][last_column] == colour) {
 *                 streak++;
 *             }
 *             if (streak == 4) {
 *                 return true;
 *             }
 *         }
 *
 * buggy diagonal win code
 * if (!(diagonal1.contains(last_position))) {
 *             while ((checking_row != 5) && (checking_column != 0)) {
 *                 checking_row++;
 *                 checking_column--;
 *             }
 *             while ((checking_row != 0) && (checking_column != 6)) {
 *                 if (board[checking_row][checking_column] == colour) {
 *                     streak++;
 *                 }
 *                 else {
 *                     streak = 0;
 *                 }
 *                 if (streak == 4) {
 *                     return true;
 *                 }
 *                 checking_row--;
 *                 checking_column++;
 *             }
 *
 *         }
 *
 *         else if (!(diagonal2.contains(last_position))) {
 *             while ((checking_row != 5) && (checking_column != 6)) {
 *                 checking_row++;
 *                 checking_column++;
 *             }
 *             while ((checking_row != 0) && (checking_column != 0)) {
 *                 if (board[checking_row][checking_column] == colour) {
 *                     streak++;
 *                 }
 *                 else {
 *                     streak = 0;
 *                 }
 *                 if (streak == 4) {
 *                     return true;
 *                 }
 *                 checking_row--;
 *                 checking_column--;
 *             }
 *         }
 */