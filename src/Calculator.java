import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Calculator {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        System.out.println("[Server] Mở Calculator Server tại cổng " + PORT);
        System.out.println("[Server] Đang chờ client kết nối...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            Socket socket = serverSocket.accept();

            System.out.println("[Server] Client đã kết nối từ "
                    + socket.getInetAddress() + ":" + socket.getPort());

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true
            );

            String line;

            while ((line = in.readLine()) != null) {

                System.out.println("[Client]: " + line);

                String[] arr = line.split(" ");

                double a = Double.parseDouble(arr[0]);
                double b = Double.parseDouble(arr[2]);

                double result = switch (arr[1]) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    case "/" -> a / b;
                    default -> Double.NaN;
                };

                System.out.println("[Server]: " + result);

                out.println(result);
            }

            System.out.println("[Server] Client đã ngắt kết nối.");

        } catch (IOException e) {
            System.err.println("[Server] Lỗi: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("[Server] Server đã tắt.");
    }
}