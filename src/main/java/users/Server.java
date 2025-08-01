package users;
import java.net.*;
import java.io.*;
import controllers.Logic;
import views.Board;

public class Server {

    Socket socket;
    ServerSocket serverSocket;
    InputStream inputStream;
    OutputStream outputStream;
    BufferedReader bufferedReader;
    BufferedWriter bufferedWriter;

    private Logic logic;

    public void start() throws IOException {

        serverSocket = new ServerSocket(1234);

        try {
            socket = serverSocket.accept();
            inputStream = socket.getInputStream();
            outputStream = socket.getOutputStream();

            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream));

            String inputLine;

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendMove(int column) {
        try {
            bufferedWriter.write(Integer.toString(column));
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void recieveMove() throws IOException {
        int column = Integer.valueOf(bufferedReader.readLine());
        logic.moveMade(column);
    }

    public void setup() {
        Board board = new Board(true);
        this.logic = new Logic(board, this);
        board.setLogic(this.logic);
        logic.TheirTurn();
    }

    public void listen() {
        new Thread(() -> {
            try {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    int column = Integer.parseInt(line);
                    if (column == 7) {
                        logic.resetBoard();
                    }
                    else {
                        logic.moveMade(column);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) throws IOException {
        Server server = new Server();
        try {
            server.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
        server.setup();
        server.listen();
    }

}