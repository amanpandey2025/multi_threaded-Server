package MultipleThreaded;

import java.net.ServerSocket;
import java.net.Socket;

public class Client {
    public Runnable getRunnable(){
        return new Runnable() {
            @Override
            public void run() {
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
        } ;

    }
    public static void main(String[] args) {
        Client client = new Client();
        for (int i = 0; i <100 ; i++) {
            try {
                  Thread thread  = new Thread(client.getRunnable());
                  thread.start();
            }catch (Exception e){

            }
        }
    }
}
