package cn.blockforge.generated.gocdeploygocdeploygocd;

import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(GeneratedMod.MOD_ID)
public final class GeneratedMod {
    public static final String MOD_ID = "gocdeploy_gocdeploy_gocd";

    public GeneratedMod(net.neoforged.fml.ModContainer modContainer) {
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, RitualConfig.COMMON);
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.CLIENT, RitualConfig.CLIENT);
        ScarData.register();
        RitualNetwork.register();
        NukeRegistry.register(modContainer.getEventBus());
    }
}
