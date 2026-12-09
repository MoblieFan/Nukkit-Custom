package cn.nukkit.network.protocol;

import cn.nukkit.network.protocol.types.PacketCompressionAlgorithm;
import lombok.ToString;

@ToString
public class NetworkSettingsPacket extends DataPacket {

    public int compressionThreshold;
    public PacketCompressionAlgorithm compressionAlgorithm;
    public boolean clientThrottleEnabled;
    public byte clientThrottleThreshold;
    public float clientThrottleScalar;
    /**
     * @since v2259
     * 0 = Default, 1 = Fast, 2 = Balanced
     */
    public byte sctpRecoveryProfile;

    @Override
    public byte pid() {
        return ProtocolInfo.NETWORK_SETTINGS_PACKET;
    }

    @Override
    public void encode() {
        this.reset();
        this.putLShort(this.compressionThreshold);
        if (protocol >= ProtocolInfo.v1_19_30) {
            this.putLShort(this.compressionAlgorithm.ordinal());
            this.putBoolean(this.clientThrottleEnabled);
            this.putByte(this.clientThrottleThreshold);
            this.putLFloat(this.clientThrottleScalar);
        }
        if (protocol >= ProtocolInfo.v1_26_70) {
            this.putByte(this.sctpRecoveryProfile);
        }
    }

    @Override
    public void decode() {
        throw new UnsupportedOperationException();
    }
}
