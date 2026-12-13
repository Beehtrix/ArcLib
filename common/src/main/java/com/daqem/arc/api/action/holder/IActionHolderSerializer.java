package com.daqem.arc.api.action.holder;

import com.daqem.arc.api.action.IAction;
import com.daqem.arc.api.action.IActionSerializer;
import com.daqem.arc.data.serializer.ArcSerializer;
import com.daqem.arc.registry.ArcRegistry;
import com.google.gson.JsonObject;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.util.List;

public interface IActionHolderSerializer<T extends IActionHolder> extends ArcSerializer {

    StreamCodec<RegistryFriendlyByteBuf, IActionHolder> STREAM_CODEC = StreamCodec.of(
            (buf, action) -> toNetwork(action, buf),
            IActionHolderSerializer::fromNetwork
    );

    T fromJson(JsonObject jsonObject, Identifier location);

    T fromNetwork(RegistryFriendlyByteBuf friendlyByteBuf, Identifier location);

    static IActionHolder fromNetwork(RegistryFriendlyByteBuf friendlyByteBuf) {
        Identifier resourceLocation = friendlyByteBuf.readIdentifier();
        Identifier resourceLocation2 = friendlyByteBuf.readIdentifier();
        return ArcRegistry.ACTION_HOLDER.getOptional(resourceLocation).orElseThrow(
                () -> new IllegalArgumentException("Unknown action holder serializer " + resourceLocation)
        ).getSerializer().fromNetwork(resourceLocation2, friendlyByteBuf);
    }

    static <T extends IActionHolder> void toNetwork(T actionHolder, RegistryFriendlyByteBuf friendlyByteBuf) {
        friendlyByteBuf.writeIdentifier(ArcRegistry.ACTION_HOLDER.getKey(actionHolder.getType()));
        friendlyByteBuf.writeIdentifier(actionHolder.getIdentifier());
        ((IActionHolderSerializer<T>)actionHolder.getSerializer()).toNetwork(friendlyByteBuf, actionHolder);

    }

    default T fromJson(Identifier location, JsonObject jsonObject) {
        return fromJson(jsonObject, location);
    }

    default T fromNetwork(Identifier location, RegistryFriendlyByteBuf friendlyByteBuf) {
        var actionHolder = fromNetwork(friendlyByteBuf, location);
        List<IAction> actions = IActionSerializer.STREAM_CODEC.apply(ByteBufCodecs.list()).decode(friendlyByteBuf);
        actionHolder.addActions(actions);
        return actionHolder;
    }

    default void toNetwork(RegistryFriendlyByteBuf friendlyByteBuf, T type) {
        List<IAction> actions = type.getActions();
        IActionSerializer.STREAM_CODEC.apply(ByteBufCodecs.list()).encode(friendlyByteBuf, actions);
    }
}
