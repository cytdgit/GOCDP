package cn.blockforge.generated.gocdeploygocdeploygocd.compat;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class NetworkEvent {
    public static class Context {
        private final IPayloadContext ctx;
        private final NetworkDirection direction;
        public Context(IPayloadContext ctx, NetworkDirection direction) {
            this.ctx = ctx; this.direction = direction;
        }
        public void enqueueWork(Runnable runnable) { ctx.enqueueWork(runnable); }
        public void setPacketHandled(boolean handled) {}
        public NetworkDirection getDirection() { return direction; }
        public ServerPlayer getSender() {
            return ctx.player() instanceof ServerPlayer p ? p : null;
        }
    }
}
