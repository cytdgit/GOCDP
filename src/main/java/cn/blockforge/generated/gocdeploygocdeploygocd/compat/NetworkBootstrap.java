package cn.blockforge.generated.gocdeploygocdeploygocd.compat;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = "gocdeploy_gocdeploy_gocd")
public class NetworkBootstrap {
    @SubscribeEvent
    public static void onRegister(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(ShimPayload.TYPE_C2S, ShimPayload.CODEC_C2S, (p, c) -> ShimPayload.dispatch(p, c, NetworkDirection.PLAY_TO_SERVER));
        registrar.playToClient(ShimPayload.TYPE_S2C, ShimPayload.CODEC_S2C, (p, c) -> ShimPayload.dispatch(p, c, NetworkDirection.PLAY_TO_CLIENT));
    }
}
