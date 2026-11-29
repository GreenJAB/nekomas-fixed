package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.greenjab.nekomasfixed.registry.block.entity.TermitehiveBlockEntity;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import java.util.List;

public record TermitesComponent(List<TermitehiveBlockEntity.TermiteData> termites) {
	public static final Codec<TermitesComponent> CODEC = TermitehiveBlockEntity.TermiteData.LIST_CODEC.xmap(TermitesComponent::new, TermitesComponent::termites);
	public static final StreamCodec<ByteBuf, TermitesComponent> PACKET_CODEC = TermitehiveBlockEntity.TermiteData.PACKET_CODEC
			.apply(ByteBufCodecs.list())
			.map(TermitesComponent::new, TermitesComponent::termites);
	public static final TermitesComponent DEFAULT = new TermitesComponent(List.of());
}
