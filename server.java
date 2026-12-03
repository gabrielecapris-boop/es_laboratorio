import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

public static void main(String[] args) {
// Il server accetta due connessioni, poi smette di accettarne altre.
try (ServerSocket server = new ServerSocket(6789)) {
System.out.println(&quot;Server avviato sulla porta 6789.&quot;);

for (int i = 1; i &lt;= 2; i++) {
System.out.println(&quot;In attesa del client &quot; + i + &quot;...&quot;);
Socket socket = server.accept();
System.out.println(&quot;Client &quot; + i + &quot; connesso.&quot;);

// Un thread indipendente per ogni client.
Thread thread = new Thread(new GestoreClient(socket, i));
thread.start();
}

System.out.println(&quot;Due client accettati.&quot;);
} catch (IOException e) {
System.out.println(&quot;Errore del server: &quot; + e.getMessage());
}
}
}

class GestoreClient implements Runnable {

private final Socket socket;
private final int numeroClient;
// Ogni oggetto GestoreClient possiede il proprio contatore.
private int contatore = 0;

public GestoreClient(Socket socket, int numeroClient) {
this.socket = socket;
this.numeroClient = numeroClient;
}

@Override
public void run() {
try (
Socket connessione = socket;
BufferedReader ingresso = new BufferedReader(
new InputStreamReader(connessione.getInputStream())
);
PrintWriter uscita = new PrintWriter(
connessione.getOutputStream(),
true
)
) {

String riga;
while ((riga = ingresso.readLine()) != null) {
String[] parti = riga.trim().split(&quot;\\s+&quot;);
String comando = parti[0].toUpperCase();

if (comando.equals(&quot;EXIT&quot;)) {
if (parti.length != 1) {
uscita.println(&quot;ERRORE: usa EXIT&quot;);
continue;
}
uscita.println(&quot;Connessione chiusa.&quot;);
break;
}

if (comando.equals(&quot;CONTA&quot;)) {
if (parti.length != 1) {
uscita.println(&quot;ERRORE: usa CONTA&quot;);
} else {
uscita.println(&quot;Operazioni eseguite: &quot; + contatore);
}
continue;
}

if (comando.equals(&quot;QUADRATO&quot;) ||
comando.equals(&quot;DOPPIO&quot;)) {

if (parti.length != 2) {
uscita.println(&quot;ERRORE: specifica un numero intero.&quot;);
continue;
}
try {

// Usiamo long al posto di int per accettare numeri più grandi

long numero = Long.parseLong(parti[1]);
long risultato;
if (comando.equals(&quot;QUADRATO&quot;)) {
risultato = Math.multiplyExact(numero, numero);
} else {
risultato = Math.multiplyExact(numero, 2);
}
contatore++;
uscita.println(&quot;Risultato: &quot; + risultato);
} catch (NumberFormatException e) {
uscita.println(&quot;ERRORE: numero intero non valido.&quot;);
} catch (ArithmeticException e) {
uscita.println(&quot;ERRORE: risultato troppo grande.&quot;);
}
continue;
}

uscita.println(&quot;ERRORE: comando sconosciuto.&quot;);

}
} catch (IOException e) {
System.out.println(&quot;Errore client &quot; + numeroClient + &quot;: &quot; +
e.getMessage());
}

System.out.println(&quot;Client &quot; + numeroClient + &quot; disconnesso.&quot;);
}
}