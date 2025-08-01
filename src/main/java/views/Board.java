package views;

import controllers.Logic;
import users.Server;
import users.Client;
import javax.swing.*;
import java.awt.*;

public class Board extends JFrame {

    public BoardPanel boardPanel;

    protected final JButton column1 = new JButton("1");
    protected final JButton column2 = new JButton("2");
    protected final JButton column3 = new JButton("3");
    protected final JButton column4 = new JButton("4");
    protected final JButton column5 = new JButton("5");
    protected final JButton column6 = new JButton("6");
    protected final JButton column7 = new JButton("7");
    protected final JButton reset = new JButton("Reset");

    private JTextArea gameLog;

    private Logic logic;

    private Boolean isServer = null;

    public Board(boolean isServer) {
        this.isServer = isServer;
        initGUI();
    }

    public void setLogic(Logic logic) {
        this.logic = logic;
        addListeners();
    }

    public void initGUI() {
        setTitle("Connect Four - Responsive Board");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenDimensions = toolkit.getScreenSize();
        setSize(screenDimensions.width / 2, screenDimensions.height / 2);
        setLocation(screenDimensions.width / 4, screenDimensions.height / 4);

        // Main layout
        getContentPane().setLayout(new BorderLayout());

        // Board panel
        boardPanel = new BoardPanel();

        // Game log setup with smaller width
        gameLog = new JTextArea(10, 15); // reduced width
        gameLog.setLineWrap(true);
        gameLog.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(gameLog);

        // Use JSplitPane to divide board and log
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, boardPanel, scrollPane);
        splitPane.setResizeWeight(1.0); // board gets extra space
        splitPane.setDividerSize(5);
        splitPane.setOneTouchExpandable(true);
        getContentPane().add(splitPane, BorderLayout.CENTER);

        // Bottom buttons
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(column1);
        buttons.add(column2);
        buttons.add(column3);
        buttons.add(column4);
        buttons.add(column5);
        buttons.add(column6);
        buttons.add(column7);
        buttons.add(reset);
        getContentPane().add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void addListeners() {
        column1.addActionListener((e -> { logic.moveMade(0);
            logic.communicateToUser(0); }));
        column2.addActionListener((e -> { logic.moveMade(1);
            logic.communicateToUser(1); }));
        column3.addActionListener((e -> { logic.moveMade(2);
            logic.communicateToUser(2); }));
        column4.addActionListener((e -> { logic.moveMade(3);
            logic.communicateToUser(3); }));
        column5.addActionListener((e -> { logic.moveMade(4);
            logic.communicateToUser(4); }));
        column6.addActionListener((e -> { logic.moveMade(5);
            logic.communicateToUser(5); }));
        column7.addActionListener((e -> { logic.moveMade(6);
            logic.communicateToUser(6); }));
        reset.addActionListener((e -> { logic.communicateToUser(7);
        logic.resetBoard(); }));
    }

    public void enableButtons(boolean enable) {
        column1.setEnabled(enable);
        column2.setEnabled(enable);
        column3.setEnabled(enable);
        column4.setEnabled(enable);
        column5.setEnabled(enable);
        column6.setEnabled(enable);
        column7.setEnabled(enable);
        reset.setEnabled(enable);
    }

    public void appendToLog(String message) {
        gameLog.append(message + "\n");
    }

    public void clearLog() {
        gameLog.setText("");
    }

    public static class BoardPanel extends JPanel {

        private int rows;
        private int cols;
        private int circleDiameter;
        private int startY;
        private int startX;
        private char[][] grid =
                {{' ', ' ', ' ', ' ', ' ', ' ', ' '},
                        {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                        {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                        {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                        {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                        {' ', ' ', ' ', ' ', ' ', ' ', ' '}};

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            cols = 7;
            rows = 6;

            // Calculate max dimensions available for the board
            int panelWidth = getWidth();
            int panelHeight = getHeight();

            // Choose the limiting dimension to ensure the board fits both horizontally and vertically
            int boardWidth = (int) (panelWidth * 0.9);
            int boardHeight = (int) (panelHeight * 0.9);

            // Calculate diameter of each circle
            int cellWidth = boardWidth / cols;
            int cellHeight = boardHeight / rows;
            circleDiameter = Math.min(cellWidth, cellHeight) - 10; // 10px padding

            // Adjust board width and height to match circle layout
            boardWidth = cols * (circleDiameter + 10);
            boardHeight = rows * (circleDiameter + 10);

            // Center the board
            startX = (panelWidth - boardWidth) / 2;
            startY = (panelHeight - boardHeight) / 2;

            // Draw the blue background board
            g.setColor(Color.BLUE);
            g.fillRect(startX, startY, boardWidth, boardHeight);

            // Draw white circles

            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    int x = startX + col * (circleDiameter + 10) + 5;
                    int y = startY + row * (circleDiameter + 10) + 5;

                    char cell = grid[row][col];
                    if (cell == 'R') {
                        g.setColor(Color.RED);
                    } else if (cell == 'Y') {
                        g.setColor(Color.YELLOW);
                    } else {
                        g.setColor(Color.WHITE);
                    }

                    g.fillOval(x, y, circleDiameter, circleDiameter);
                }
            }
        }

        public void addCounter(int row, int col, char colour) {
            if (row >= 0 && row < rows && col >= 0 && col < cols) {
                if (colour == 'R') {
                    grid[row][col] = 'R';
                } else if (colour == 'Y') {
                    grid[row][col] = 'Y';
                }
                repaint(); // Triggers paintComponent
            }
        }

        public void clearBoard() {
            grid = new char[][]
                    {{' ', ' ', ' ', ' ', ' ', ' ', ' '},
                            {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                            {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                            {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                            {' ', ' ', ' ', ' ', ' ', ' ', ' '},
                            {' ', ' ', ' ', ' ', ' ', ' ', ' '}};
            repaint();
        }
    }
}
