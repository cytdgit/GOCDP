package cn.blockforge.generated.gocdeploygocdeploygocd.compat;
import java.util.function.Supplier;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ShimPayload(CustomPacketPayload.Type<ShimPayload> type, int channelId, int msgId, Object data) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ShimPayload> TYPE_C2S = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("gocdeploy_gocdeploy_gocd", "shim_c2s"));
    public static final CustomPacketPayload.Type<ShimPayload> TYPE_S2C = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("gocdeploy_gocdeploy_gocd", "shim_s2c"));

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() { return type; }

    public void encode(RegistryFriendlyByteBuf buf) {
        buf.writeVarInt(channelId);
        buf.writeVarInt(msgId);
        SimpleChannel ch = SimpleChannel.ALL_CHANNELS.get(channelId);
        SimpleChannel.Registered r = ch.messages.get(msgId);
        r.encoder.accept(data, buf);
    }

    public static ShimPayload decode(RegistryFriendlyByteBuf buf, CustomPacketPayload.Type<ShimPayload> type) {
        int chId = buf.readVarInt();
        int msgId = buf.readVarInt();
        SimpleChannel ch = SimpleChannel.ALL_CHANNELS.get(chId);
        SimpleChannel.Registered r = ch.messages.get(msgId);
        Object msg = r.decode(buf);
        return new ShimPayload(type, chId, msgId, msg);
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, ShimPayload> CODEC_C2S =
        StreamCodec.ofMember(ShimPayload::encode, buf -> decode(buf, TYPE_C2S));
    public static final StreamCodec<RegistryFriendlyByteBuf, ShimPayload> CODEC_S2C =
        StreamCodec.ofMember(ShimPayload::encode, buf -> decode(buf, TYPE_S2C));

    public static void dispatch(ShimPayload payload, IPayloadContext ctx, NetworkDirection dir) {
        SimpleChannel ch = SimpleChannel.ALL_CHANNELS.get(payload.channelId());
        SimpleChannel.Registered r = ch.messages.get(payload.msgId());
        r.handler.accept(payload.data(), () -> new NetworkEvent.Context(ctx, dir));
    }
}
