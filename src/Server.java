import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;


public class Server {
    public static void run() throws IOException {
              int port = 8010;
        ServerSocket socket =  new ServerSocket(port);
        socket.setSoTimeout(10000);
        while (true){
            try{
                System.out.println("server is listning on port "+port);
                Socket acceptConnection  =  socket.accept();
                System.out.println("Connection estiblished  from client  "+acceptConnection.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceptConnection.getOutputStream());
                BufferedReader fromClient = new BufferedReader(new InputStreamReader((acceptConnection.getInputStream())));
                toClient.println("hello from the server ");
                toClient.close();
                fromClient.close();
                acceptConnection.close();

            }catch (IOException ex){
                ex.printStackTrace();
            }
        }

    }

    public static void main(String[] args) {
        Server main =  new Server();
        try{
           main.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}