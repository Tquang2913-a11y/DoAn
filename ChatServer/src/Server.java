import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {
        try {
            // 1. Mở cổng server
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println("SERVER DANG CHAY...");

            // 2. Chờ client 1 kết nối
            Socket client1 = serverSocket.accept();
            System.out.println("Client 1 da ket noi");

            // 3. Chờ client 2 kết nối
            Socket client2 = serverSocket.accept();
            System.out.println("Client 2 da ket noi");

            // 4. Tạo luồng gửi/nhận cho client 1
            DataInputStream in1 = new DataInputStream(client1.getInputStream());
            DataOutputStream out1 = new DataOutputStream(client1.getOutputStream());

            // 5. Tạo luồng gửi/nhận cho client 2
            DataInputStream in2 = new DataInputStream(client2.getInputStream());
            DataOutputStream out2 = new DataOutputStream(client2.getOutputStream());

            // 6. Client 1 → Client 2
            new Thread(() -> {
                try {
                    while (true) {
                        String msg = in1.readUTF();
                        out2.writeUTF("Client 1: " + msg);
                    }
                } catch (Exception e) {
                    System.out.println("Client 1 mat ket noi");
                }
            }).start();

            // 7. Client 2 → Client 1
            new Thread(() -> {
                try {
                    while (true) {
                        String msg = in2.readUTF();
                        out1.writeUTF("Client 2: " + msg);
                    }
                } catch (Exception e) {
                    System.out.println("Client 2 mat ket noi");
                }
            }).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
