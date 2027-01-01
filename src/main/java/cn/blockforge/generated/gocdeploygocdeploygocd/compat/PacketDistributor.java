package cn.blockforge.generated.gocdeploygocdeploygocd.compat;

import java.util.function.Supplier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public class PacketDistributor {
    public interface PacketTarget {
        void send(SimpleChannel channel, Object msg);
    }
    public static final TargetWithPlayer PLAYER = new TargetWithPlayer();
    public static final TargetWithDimension DIMENSION = new TargetWithDimension();
    public static final TargetNoArg ALL = new TargetNoArg(0);
    public static final TargetNoArg SERVER = new TargetNoArg(1);

    public static class TargetWithPlayer {
        public PacketTarget with(Supplier<ServerPlayer> player) {
            return (ch, msg) -> { ServerPlayer p = player.get(); if (p != null) ch.sendToPlayer(p, msg); };
        }
    }
    public static class TargetWithDimension {
        public PacketTarget with(Supplier<ResourceKey<Level>> dim) {
            return (ch, msg) -> ch.sendToDimension(dim.get(), msg);
        }
    }
    public static class TargetNoArg {
        private final int mode;
        public TargetNoArg(int mode) { this.mode = mode; }
        public PacketTarget noArg() {
            return (ch, msg) -> { if (mode == 0) ch.sendToAll(msg); else ch.sendToServer(msg); };
        }
    }
}
