// Ported to NeoForge 1.21.1 by JustHari01 on 2026-12-29. See NOTICE.md.
package com.github.alexmodguy.mediumcore.packet;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.*;
import net.minecraft.resources.ResourceLocation;
public record SyncMediumcoreGameRuleMessage(boolean enabled) implements CustomPacketPayload {
    public static final Type<SyncMediumcoreGameRuleMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("mediumcore","rule"));
    public static final StreamCodec<io.netty.buffer.ByteBuf,SyncMediumcoreGameRuleMessage> CODEC =
        ByteBufCodecs.BOOL.map(SyncMediumcoreGameRuleMessage::new, SyncMediumcoreGameRuleMessage::enabled);
    public Type<SyncMediumcoreGameRuleMessage> type() { return TYPE; }
}
