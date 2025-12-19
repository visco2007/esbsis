import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ServerUDPViscomi {

    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(9876);
            System.out.println("Servr UDP avviato sulla porta 9876");

            byte[] bufferRicezione = new byte[1024];

            while (true) {

                DatagramPacket packetRicevuto =
                        new DatagramPacket(bufferRicezione, bufferRicezione.length);
                socket.receive(packetRicevuto);

                String messaggio = new String(
                        packetRicevuto.getData(), 0, packetRicevuto.getLength());

                String risposta = messaggio.toUpperCase();
                byte[] bufferInvio = risposta.getBytes();

                InetAddress indirizzoClient = packetRicevuto.getAddress();
                int portaClient = packetRicevuto.getPort();

                DatagramPacket packetRisposta =
                        new DatagramPacket(bufferInvio, bufferInvio.length,
                                indirizzoClient, portaClient);
                socket.send(packetRisposta);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
