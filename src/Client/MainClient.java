package Client;

import java.io.*;
import java.net.Socket;

public class MainClient {
        public static void main(String[] args) {

                System.out.println("Client: avvio del client");
                try {
                        // istanzio il socket del client
                        Socket socket = new Socket("localhost", 3000);
                        System.out.println("Client: il client si è connesso al server");

                        // creo gli stream di scrittura e lettura
                        PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
                        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                        // piu scambi: invio messaggio e leggo risposta
                        String[] messaggi = {"Ciao server", "Come stai?", "Arrivederci"};

                        for (String msg : messaggi) {
                                pw.println(msg);
                                System.out.println("Client ha inviato: " + msg);

                                String risposta = br.readLine();
                                System.out.println("Server ha risposto: " + risposta);
                        }

                        // chiusura risorse
                        br.close();
                        pw.close();
                        socket.close();
                } catch (IOException e) {
                        System.err.println("Errore: " + e.getMessage());
                }
        }
}