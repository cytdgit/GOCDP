package cn.blockforge.generated.gocdeploygocdeploygocd.compat;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;

public class NetworkHooks {
    public static void openScreen(ServerPlayer player, MenuProvider provider, BlockPos pos) {
        player.openMenu(provider, pos);
    }
    public static void openScreen(ServerPlayer player, MenuProvider provider) {
        player.openMenu(provider);
    }
}
