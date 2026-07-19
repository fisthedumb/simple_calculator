import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        System.out.println("[Client] Kết nối tới " + HOST + ":" + PORT + "...");

        try (Socket socket = new Socket(HOST, PORT)) {

            System.out.println("[Client] Đã kết nối! Gõ tin nhắn, gõ 'bye' để thoát.");

            BufferedReader serverIn = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Đọc từ bàn phím
            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in)
            );

            String userInput;
            while (true) {
                System.out.print("> ");
                userInput = keyboard.readLine();

                if (userInput == null || userInput.isBlank()) continue;

                out.println(userInput);                  // gửi server
                String reply = serverIn.readLine();      // chờ server trả lời

                if (reply == null) {
                    System.out.println("[Client] Server đã đóng.");
                    break;
                }
                System.out.println("[Server]: " + reply);

                if ("bye".equalsIgnoreCase(userInput)) break;
            }
        } catch (Exception e) {
            System.err.println("[Client] Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}