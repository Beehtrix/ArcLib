package com.daqem.arc.api.action;

import com.daqem.arc.api.action.holder.IActionHolderType;
import com.daqem.arc.api.condition.ICondition;
import com.daqem.arc.api.condition.IConditionSerializer;
import com.daqem.arc.api.reward.IReward;
import com.daqem.arc.api.reward.IRewardSerializer;
import com.daqem.arc.data.RegistryOpsContext;
import com.daqem.arc.data.serializer.ArcSerializer;
import com.daqem.arc.registry.ArcRegistry;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.util.GsonHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public interface IActionSerializer<T extends IAction> extends ArcSerializer {

    StreamCodec<RegistryFriendlyByteBuf, IAction> STREAM_CODEC = StreamCodec.of(
            (buf, action) -> toNetwork(action, buf),
            IActionSerializer::fromNetwork
    );

    T fromJson(Identifier location, JsonObject jsonObject, Identifier actionHolderLocation, IActionHolderType<?> actionHolderType, List<IReward> rewards, List<ICondition> conditions);

    T fromNetwork(Identifier location, RegistryFriendlyByteBuf friendlyByteBuf, Identifier actionHolderLocation, IActionHolderType<?> actionHolderType, List<IReward> rewards, List<ICondition> conditions);

    static IAction fromNetwork(RegistryFriendlyByteBuf friendlyByteBuf) {
        Identifier resourceLocation = friendlyByteBuf.readIdentifier();
        Identifier resourceLocation2 = friendlyByteBuf.readIdentifier();
        return ArcRegistry.ACTION.getOptional(resourceLocation).orElseThrow(
                () -> new IllegalArgumentException("Unknown action serializer " + resourceLocation)
        ).getSerializer().fromNetwork(resourceLocation2, friendlyByteBuf);
    }

    @SuppressWarnings("unchecked")
    static <T extends IAction> void toNetwork(T action, RegistryFriendlyByteBuf friendlyByteBuf) {
        friendlyByteBuf.writeIdentifier(Objects.requireNonNull(ArcRegistry.ACTION.getKey(action.getType())));
        friendlyByteBuf.writeIdentifier(action.getIdentifier());
        ((IActionSerializer<T>) action.getSerializer()).toNetwork(friendlyByteBuf, action);

    }

    default T fromJson(Identifier location, JsonObject jsonObject) {
        List<IReward> rewards = new ArrayList<>();
        if (jsonObject.has("rewards")) {
            jsonObject.getAsJsonArray("rewards").forEach(jsonElement -> {
                Identifier rewardTypeLocation = getIdentifier(jsonElement.getAsJsonObject(), "type");
                rewards.add(ArcRegistry.REWARD.getOptional(rewardTypeLocation)
                        .orElseThrow(() -> new JsonParseException("Unknown reward type: " + rewardTypeLocation))
                        .getSerializer().fromJson(location, jsonElement.getAsJsonObject()));
            });
        }

        List<ICondition> conditions = new ArrayList<>();
        if (jsonObject.has("conditions")) {
            jsonObject.getAsJsonArray("conditions").forEach(jsonElement -> {
                Identifier conditionTypeLocation = getIdentifier(jsonElement.getAsJsonObject(), "type");
                conditions.add(ArcRegistry.CONDITION.getOptional(conditionTypeLocation)
                        .orElseThrow(() -> new JsonParseException("Unknown condition type: " + conditionTypeLocation))
                        .getSerializer().fromJson(location, jsonElement.getAsJsonObject()));
            });
        }

        JsonObject holderObject = GsonHelper.getAsJsonObject(jsonObject, "holder");

        return fromJson(location, jsonObject,
                getIdentifier(holderObject, "id"),
                ArcRegistry.ACTION_HOLDER.byNameCodec().decode(RegistryOpsContext.getOps(JsonOps.INSTANCE), holderObject.get("type")).result()
                        .orElseThrow(() -> new JsonParseException("Invalid action holder type")).getFirst(),
                rewards, conditions);
    }

    default T fromNetwork(Identifier location, RegistryFriendlyByteBuf friendlyByteBuf) {
        Identifier actionHolderLocation = friendlyByteBuf.readIdentifier();
        IActionHolderType<?> actionHolderType = ArcRegistry.ACTION_HOLDER.getOptional(friendlyByteBuf.readIdentifier()).orElse(null);

        int rewardCount = friendlyByteBuf.readVarInt();
        List<IReward> rewards = new ArrayList<>(Math.min(rewardCount, 65536));
        for (int i = 0; i < rewardCount; i++) {
            rewards.add(IRewardSerializer.fromNetwork(friendlyByteBuf));
        }

        int conditionCount = friendlyByteBuf.readVarInt();
        List<ICondition> conditions = new ArrayList<>(Math.min(conditionCount, 65536));
        for (int i = 0; i < conditionCount; i++) {
            conditions.add(IConditionSerializer.fromNetwork(friendlyByteBuf));
        }

        return fromNetwork(location, friendlyByteBuf, actionHolderLocation, actionHolderType, rewards, conditions);
    }

    default void toNetwork(RegistryFriendlyByteBuf friendlyByteBuf, T type) {
        friendlyByteBuf.writeIdentifier(type.getActionHolderLocation());
        friendlyByteBuf.writeIdentifier(type.getActionHolderType().getIdentifier());
        List<IReward> rewards = type.getRewards();
        friendlyByteBuf.writeVarInt(rewards.size());
        for (IReward reward : rewards) {
            IRewardSerializer.toNetwork(reward, friendlyByteBuf, type.getIdentifier());
        }
        List<ICondition> conditions = type.getConditions();
        friendlyByteBuf.writeVarInt(conditions.size());
        for (ICondition condition : conditions) {
            IConditionSerializer.toNetwork(condition, friendlyByteBuf, type.getIdentifier());
        }
    }
}
