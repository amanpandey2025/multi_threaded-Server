package MultipleThreaded;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
           public Consumer<Socket> getConsumer(){
               return (clientSocket)->{
                   try{
                       PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                       toClient.println("hy from server");
                       toClient.close();
                       clientSocket.close();
                   }catch (IOException e){
                       e.printStackTrace();
                   }
               };
           }



    public static void main(String[] args) {
        int port = 8010;
        Server server = new Server();
        try{
            ServerSocket socket = new ServerSocket(port);//port is defined here
            socket.setSoTimeout(10000);// we have set the time for 10s
            System.out.println("server is listening on port "+port);
            //code for listening till time out
            while (true){
                try {
                    Socket acceptedSocket = socket.accept();// here we accept the socket
                    Thread thread = new Thread(()->server.getConsumer().accept(acceptedSocket));
                    thread.start();

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
