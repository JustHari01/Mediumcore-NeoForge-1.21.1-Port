// Ported to NeoForge 1.21.1 by JustHari01 on 2026-12-29. See NOTICE.md.
package com.github.alexmodguy.mediumcore;
import com.github.alexmodguy.mediumcore.client.ClientProxy;
import com.github.alexmodguy.mediumcore.packet.SyncMediumcoreGameRuleMessage;
import org.apache.logging.log4j.*;
import org.apache.commons.lang3.tuple.Pair;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.network.PacketDistributor;
@Mod("mediumcore")
public class Mediumcore {
    public static final Logger LOGGER = LogManager.getLogger("mediumcore");
    public static CommonProxy PROXY;
    public static final ModConfigSpec CONFIG_SPEC;
    public static final MediumcoreConfig CONFIG;

    static {
        {
            final Pair<MediumcoreConfig, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(MediumcoreConfig::new);
            CONFIG = specPair.getLeft();
            CONFIG_SPEC = specPair.getRight();
        }
    }


    public Mediumcore(net.neoforged.bus.api.IEventBus bus, net.neoforged.fml.ModContainer container) {
        PROXY = net.neoforged.fml.loading.FMLEnvironment.dist.isClient() ? new ClientProxy() : new CommonProxy();
        container.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, CONFIG_SPEC);
        bus.addListener((net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent e) -> e.enqueueWork(() -> {
            GameRuleRegistry.setup();
            PROXY.commonInit();
            PROXY.clientInit();
        }));
        bus.addListener((net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent e) ->
            e.registrar("1").playToClient(SyncMediumcoreGameRuleMessage.TYPE, SyncMediumcoreGameRuleMessage.CODEC,
                (msg,ctx) -> PROXY.setGameRuleLocalValue(msg.enabled())));
    }
    public static void sendMSGToAll(net.minecraft.server.MinecraftServer server, SyncMediumcoreGameRuleMessage msg) {
        PacketDistributor.sendToAllPlayers(msg);
    }
}
