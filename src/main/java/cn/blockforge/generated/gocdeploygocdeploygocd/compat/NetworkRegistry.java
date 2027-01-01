package cn.blockforge.generated.gocdeploygocdeploygocd.compat;

import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;

public class NetworkRegistry {
    public static SimpleChannel newSimpleChannel(ResourceLocation name, Supplier<String> version, Predicate<String> clientAccepted, Predicate<String> serverAccepted) {
        return new SimpleChannel();
    }
}
