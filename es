import java.io.*;
import java.net.*;


public class Main {
  public class Server {
    static void gestisci(Socket p) {
      try (p) {
        var in = new BufferedReader(
        new InputStreamReader(p.getInputStream()));
        var out = new PrintWriter(p.getOutputStream(),true);
        String richiesta;
        while ((richiesta = in.readLine()) != null) {
          if (richiesta.equalsIgnoreCase("EXIT")) {
          out.println("BYE"); break;
          }
          String[] parti = richiesta.trim().split("\\s+");
          int conta=0;
          try {
            if (parti[0].equalsIgnoreCase("QUADRATO") && parti.length == 2) {
              int x = Integer.parseInt(parti[1]);
              conta++;
              out.println("RISULTATO " + (x*x));
            } else if (parti[0].equalsIgnoreCase("DOPPIO") && parti.length == 2) {
              conta++;
              double x = Double.parseDouble(parti[1]);
              out.println("RISULTATO " + (x*2));
            } else if (parti[0].equalsIgnoreCase("CONTA") && parti.length == 1){
              out.println("CONTA " + (conta));
            }else out.println("ERRORE comando non valido");
          } catch (NumberFormatException e) {
          out.println("ERRORE numero non valido");
        }
      }
      public static void main(String[] a) throws Exception {
        try (ServerSocket ss = new ServerSocket(6789)) {
          System.out.println("Server pronto sulla porta 6789");
          for (int i = 1; i <= 2; i++) {
            Socket p = ss.accept();
            final int numero = i;
            Thread t = new Thread(() -> gestisci(p), "Worker-"+numero);
            t.start();
          }
        }
      }
    }
  }
 
 


  public class Client1 {
    public static void main(String[] a) throws Exception {
      try (Socket c = new Socket("localhost",6789)) {
        var out = new PrintWriter(c.getOutputStream(),true);
        var in = new BufferedReader(
        new InputStreamReader(c.getInputStream()));
        String[] richieste = {"QUADRATO 7", "DOPPIO 6",
        "CONTA", "EXIT"};
        for (String cmd : richieste) {
        out.println(cmd);
        System.out.println(cmd + " => " + in.readLine());
        }
      }
    }
  }


  public class Client2 {
    public static void main(String[] a) throws Exception {
      try (Socket c = new Socket("localhost",6789)) {
        var out = new PrintWriter(c.getOutputStream(),true);
        var in = new BufferedReader(
        new InputStreamReader(c.getInputStream()));
        String[] richieste = {"DOPPIO 11", "QUADRATO x",
        "CONTA", "EXIT"};
        for (String cmd : richieste) {
        out.println(cmd);
        System.out.println(cmd + " => " + in.readLine());
        }
      }
    }
  }
}
}