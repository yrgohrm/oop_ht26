import java.io.*;
import java.net.*;

public class Ex1SimpleServerThread {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(12345)) {
            while (true) {
                // the program will wait here until someone connects
                Socket connectionToClient = server.accept();
                Thread.ofVirtual().start(() -> handleClient(connectionToClient));
            }
        }
    }

    private static void handleClient(Socket socket) {
        try (Socket connectionToClient = socket) {
            System.out.println("accepted");
    
            try { Thread.sleep(1000); } catch (InterruptedException _) { Thread.currentThread().interrupt(); }

            InputStream is = connectionToClient.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
    
            OutputStream os = connectionToClient.getOutputStream();
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os));
    
            System.out.println(reader.readLine());
            writer.write("Pong\n");
            writer.flush();
        }
        catch (IOException ex) {
            System.err.println(ex.getMessage());
        }
    }
}