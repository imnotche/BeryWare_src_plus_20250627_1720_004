package meteordevelopment.meteorclient.managers.server;

import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import meteordevelopment.meteorclient.MeteorClient;

/**
 * @author h_ypi
 * @since 1.0
 */

public class NetworkManager {
    public NetworkManager(){
        MeteorClient.EVENT_BUS.subscribe(this);
    }

    private int packetSequence = 0;

    public void sendPacket(final Packet<?> p) {
        if (MeteorClient.mc.getNetworkHandler() != null) {
            MeteorClient.mc.getNetworkHandler().sendPacket(p);
        }
    }

    public void sendSequencedPacket(SequencedPacketCreator creator) {
        int sequence = packetSequence++;
        Packet<ServerPlayPacketListener> packet = creator.create(sequence);
        sendPacket(packet);
    }

    @FunctionalInterface
    public interface SequencedPacketCreator {
        Packet<ServerPlayPacketListener> create(int sequence);
    }
}
