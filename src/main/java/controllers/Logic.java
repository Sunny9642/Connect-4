package controllers;

import models.BoardData;
import views.Board;
import users.Server;
import users.Client;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Logic {

    private Board board;

    private Server server;
    private Client client;

    private char boardColour = 'R';
    private char userColour;

    public Logic(Board board, Server server) {
        this.board = board;
        this.server = server;
        userColour = 'R';
    }

    public Logic(Board board, Client client) {
        this.board = board;
        this.client = client;
        userColour = 'Y';
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    private BoardData data = new BoardData();

    private Board.BoardPanel panel;

    private boolean game_ended = false;

    public void moveMade(int column) {
        if (!game_ended) {
            int row = data.moveResult(column);
            if (row == -1) {
                board.appendToLog("Invalid move, try again");
            }
            else {
                board.boardPanel.addCounter(row, column, boardColour);
                if (data.horizontalWin()) {
                    game_ended = true;
                    if (boardColour == 'R') {
                        board.appendToLog("Red wins horizontally!");
                    } else {
                        board.appendToLog("Yellow wins horizontally!");
                    }
                }
                if (data.verticalWin()) {
                    game_ended = true;
                    if (boardColour == 'R') {
                        board.appendToLog("Red wins vertically!");
                    } else {
                        board.appendToLog("Yellow wins vertically!");
                    }
                }
                if (data.diagonalWin()) {
                    game_ended = true;
                    if (boardColour == 'R') {
                        board.appendToLog("Red wins diagonally!");
                    } else {
                        board.appendToLog("Yellow wins diagonally!");
                    }
                }
                if (!game_ended) {
                    if (boardColour == 'R') {
                        boardColour = 'Y';
                        board.appendToLog("Yellow's turn");
                        TheirTurn();

                    } else if (boardColour == 'Y') {
                        boardColour = 'R';
                        board.appendToLog("Red's turn");
                        TheirTurn();
                    }
                }
            }
        }
    }

    public void communicateToUser(int column) {
        if (client != null) {
            client.sendMove(column);
        } else if (server != null) {
            server.sendMove(column);
        }
    }

    public void dualReset() {
        client.sendMove(7);
        server.sendMove(7);
    }

    public void TheirTurn() {
        board.enableButtons(boardColour == userColour);
    }

    public void resetBoard() {
        data.resetBoard();
        board.boardPanel.clearBoard();
        board.clearLog();
        game_ended = false;
        boardColour = 'R';
        TheirTurn();
    }

}