import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClientUDPViscomi {

    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress indirizzoServer = InetAddress.getByName("localhost");
            int portaServer = 9876;

            Scanner input = new Scanner(System.in);
            System.out.print("Inserisci un messaggio: ");
            String messaggio = input.nextLine();

            byte[] bufferInvio = messaggio.getBytes();
            DatagramPacket packetInvio =
                    new DatagramPacket(bufferInvio, bufferInvio.length,
                            indirizzoServer, portaServer);
            socket.send(packetInvio);

            byte[] bufferRicezione = new byte[1024];
            DatagramPacket packetRisposta =
                    new DatagramPacket(bufferRicezione, bufferRicezione.length);
            socket.receive(packetRisposta);

            String risposta = new String(
                    packetRisposta.getData(), 0, packetRisposta.getLength());

            System.out.println("rispsta dal server: " + risposta);

            socket.close();
            input.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
