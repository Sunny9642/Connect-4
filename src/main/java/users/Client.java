package users;
import java.net.*;
import java.io.*;
import controllers.Logic;
import views.Board;

public class Client {

    Socket socket;
    InputStream inputStream;
    OutputStream outputStream;
    BufferedReader bufferedReader;
    BufferedWriter bufferedWriter;

    private Logic logic;

    public void start() {

        try {
            socket = new Socket("127.0.0.1", 1234);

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
        Board board = new Board(false);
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
        Client client = new Client();
        client.start();
        client.setup();
        client.listen();

    }
}