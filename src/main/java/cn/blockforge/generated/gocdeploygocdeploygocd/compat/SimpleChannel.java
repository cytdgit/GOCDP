package cn.blockforge.generated.gocdeploygocdeploygocd.compat;

import java.util.*;
import java.util.function.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public class SimpleChannel {
    public static final List<SimpleChannel> ALL_CHANNELS = new ArrayList<>();
    public final int channelId;
    public final Map<Integer, Registered> messages = new HashMap<>();
    public final Map<Class<?>, Registered> classMessages = new HashMap<>();

    public static class Registered {
        public final int id;
        public final Class<?> clazz;
        public final BiConsumer<Object, FriendlyByteBuf> encoder;
        public final Function<FriendlyByteBuf, Object> decoder;
        public final BiConsumer<Object, Supplier<NetworkEvent.Context>> handler;
        public Registered(int id, Class<?> clazz, BiConsumer<Object, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, Object> decoder, BiConsumer<Object, Supplier<NetworkEvent.Context>> handler) {
            this.id = id; this.clazz = clazz; this.encoder = encoder; this.decoder = decoder; this.handler = handler;
        }
        public Object decode(FriendlyByteBuf buf) {
            return decoder.apply(buf);
        }
    }

    public SimpleChannel() {
        this.channelId = ALL_CHANNELS.size();
        ALL_CHANNELS.add(this);
    }

    @SuppressWarnings("unchecked")
    public <MSG> SimpleChannel registerMessage(int id, Class<MSG> clazz, BiConsumer<MSG, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, MSG> decoder, BiConsumer<MSG, Supplier<NetworkEvent.Context>> handler) {
        Registered r = new Registered(id, clazz,
            (msg, buf) -> encoder.accept((MSG) msg, buf),
            buf -> decoder.apply(buf),
            (msg, ctx) -> handler.accept((MSG) msg, ctx));
        messages.put(id, r);
        classMessages.put(clazz, r);
        return this;
    }

    public <MSG> SimpleChannel registerMessage(int id, Class<MSG> clazz, BiConsumer<MSG, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, MSG> decoder, BiConsumer<MSG, Supplier<NetworkEvent.Context>> handler, Optional<NetworkDirection> direction) {
        return registerMessage(id, clazz, encoder, decoder, handler);
    }

    public <MSG> void sendToServer(MSG msg) {
        Registered r = classMessages.get(msg.getClass());
        if (r != null) net.neoforged.neoforge.network.PacketDistributor.sendToServer(new ShimPayload(ShimPayload.TYPE_C2S, channelId, r.id, msg));
    }
    public <MSG> void sendToAll(MSG msg) {
        Registered r = classMessages.get(msg.getClass());
        if (r != null) net.neoforged.neoforge.network.PacketDistributor.sendToAllPlayers(new ShimPayload(ShimPayload.TYPE_S2C, channelId, r.id, msg));
    }
    public <MSG> void sendToPlayer(ServerPlayer player, MSG msg) {
        Registered r = classMessages.get(msg.getClass());
        if (r != null) net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(player, new ShimPayload(ShimPayload.TYPE_S2C, channelId, r.id, msg));
    }
    public <MSG> void sendToDimension(ResourceKey<Level> dim, MSG msg) {
        Registered r = classMessages.get(msg.getClass());
        if (r == null) return;
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) {
            for (ServerPlayer p : server.getPlayerList().getPlayers()) {
                if (p.level().dimension().equals(dim)) {
                    net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(p, new ShimPayload(ShimPayload.TYPE_S2C, channelId, r.id, msg));
                }
            }
        }
    }
    public <MSG> void send(PacketDistributor.PacketTarget target, MSG msg) {
        target.send(this, msg);
    }
}
