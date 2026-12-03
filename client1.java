import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.net.Socket;

public class Client1 {

public static void main(String[] args) {
try (
Socket socket = new Socket(&quot;localhost&quot;, 6789);
BufferedReader tastiera = new BufferedReader(
new InputStreamReader(System.in)
);
BufferedReader ingresso = new BufferedReader(
new InputStreamReader(socket.getInputStream())
);
PrintWriter uscita = new PrintWriter(
socket.getOutputStream(),
true
)
) {
System.out.println(&quot;Client 1 connesso.&quot;);
System.out.println(&quot;Comandi: QUADRATO n, DOPPIO n, CONTA,
EXIT&quot;);

String comando;
while (true) {
System.out.print(&quot;&gt; &quot;);
comando = tastiera.readLine();
// Se termina l&#39;input, chiude la connessione.

if (comando == null) {
break;
}

uscita.println(comando);
String risposta = ingresso.readLine();
if (risposta == null) {
System.out.println(&quot;Server disconnesso.&quot;);
break;
}

System.out.println(risposta);
if (comando.trim().equalsIgnoreCase(&quot;EXIT&quot;)) {
break;
}
}
} catch (IOException e) {
System.out.println(&quot;Errore client 1: &quot; + e.getMessage());
}
}
}