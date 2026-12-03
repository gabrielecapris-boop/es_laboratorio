import java.io.*;
import java.net.*;

public class Main {
  static String elabora(String richiesta) {
    if (richiesta.equalsIgnoreCase("EXIT")) return "BYE";
    String[] parti = richiesta.trim().split("\\s+");
    try {
      if (parti[0].equalsIgnoreCase("SOMMA") && parti.length == 3) {
        return "RISULTATO " + (Integer.parseInt(parti[1]) + Integer.parseInt(parti[2]));
      }
      if (parti[0].equalsIgnoreCase("MEDIA") && parti.length == 4) {
        double x = Double.parseDouble(parti[1]);
        double y = Double.parseDouble(parti[2]);
        double z = Double.parseDouble(parti[3]);
        return "RISULTATO " + ((x + y + z) / 3);
      }
      return "ERRORE comando non valido";
    } catch (NumberFormatException e) {
      return "ERRORE numero non valido";
    }
  }

  public static void main(String[] args) throws Exception {
    try (ServerSocket server = new ServerSocket(0)) {
      Thread worker = new Thread(() -> {
        try (Socket peer = server.accept();
             BufferedReader in = new BufferedReader(new InputStreamReader(peer.getInputStream()));
             PrintWriter out = new PrintWriter(peer.getOutputStream(), true)) {
          String richiesta;
          while ((richiesta = in.readLine()) != null) {
            out.println(elabora(richiesta));
            if (richiesta.equalsIgnoreCase("EXIT")) break;
          }
        } catch (Exception e) { System.out.println("Server: " + e); }
      });
      worker.start();

      try (Socket client = new Socket("localhost", server.getLocalPort());
           BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
           PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
        for (String cmd : new String[] {"SOMMA 12 8", "MEDIA 10 20 30", "SOMMA x 4", "EXIT"}) {
          out.println(cmd);
          System.out.println("CLIENT > " + cmd);
          System.out.println("SERVER > " + in.readLine());
        }
      }
      worker.join();
    }
  }
}