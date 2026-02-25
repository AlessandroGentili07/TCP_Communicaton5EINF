package Server;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MainServer {
    public static void main(String[] args) {

        System.out.println("Server: inizio esecuzione");

        try {
            // 1 istanzio il socket del server
            ServerSocket server = new ServerSocket(3000);
            System.out.println("Server: in attesa di client");
            // 2 invoco il metodo accept
            Socket clientSocket = server.accept();
            System.out.println("Server: il client si è connesso");

            // creo gli stream di lettura e scrittura
            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter pw = new PrintWriter(clientSocket.getOutputStream(), true);

            // ciclo di scambi: leggo richiesta e invio risposta
            String messaggio;
            while ((messaggio = br.readLine()) != null) {
                System.out.println("Il client ha scritto: " + messaggio);
                pw.println("Risposta a: " + messaggio);
            }

            System.out.println("Server: il client ha chiuso la connessione");

            // chiusura risorse
            br.close();
            pw.close();
            clientSocket.close();
            server.close();
        } catch (IOException e) {
            System.err.println("Errore: " + e.getMessage());
        }
    }
}