package cn.blockforge.generated.gocdeploygocdeploygocd.client;

import cn.blockforge.generated.gocdeploygocdeploygocd.GeneratedMod;
import cn.blockforge.generated.gocdeploygocdeploygocd.NukeMenu;
import cn.blockforge.generated.gocdeploygocdeploygocd.NukeNetwork;
import cn.blockforge.generated.gocdeploygocdeploygocd.NukeRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(modid = GeneratedMod.MOD_ID, value = Dist.CLIENT)
public final class NukeClient {
    @SubscribeEvent public static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // Menu registration moved to RegisterMenuScreensEvent
            NukeNetwork.clientReceiver = snapshot -> {
                Minecraft minecraft = Minecraft.getInstance();
                if (minecraft.player != null && minecraft.player.containerMenu instanceof NukeMenu menu
                        && menu.containerId == snapshot.container()) {
                    menu.clientSnapshot = snapshot;
                    menu.clientUpdate++;
                }
            };
        });
    }
    @SubscribeEvent public static void registerModels(ModelEvent.RegisterGeometryLoaders event) {
        event.register(ResourceLocation.fromNamespaceAndPath(GeneratedMod.MOD_ID, "nuke_bbmodel"), new NukeModelLoader());
    }
    private NukeClient() { }
}
