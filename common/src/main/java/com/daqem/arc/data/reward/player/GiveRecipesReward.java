package com.daqem.arc.data.reward.player;

import com.daqem.arc.api.action.result.ActionResult;
import com.daqem.arc.api.reward.AbstractReward;
import com.daqem.arc.api.reward.IRewardSerializer;
import com.daqem.arc.api.reward.IRewardType;
import com.daqem.arc.data.ActionData;
import com.google.gson.JsonObject;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.Collection;
import java.util.List;

public class GiveRecipesReward extends AbstractReward {

    private final List<Identifier> recipes;

    public GiveRecipesReward(double chance, int priority, List<Identifier> recipes) {
        super(chance, priority);
        this.recipes = recipes;
    }

    @Override
    public ActionResult apply(ActionData actionData) {
        if (actionData.getPlayer().arc$getPlayer() instanceof ServerPlayer player) {
            Collection<RecipeHolder<?>> recipesToUnlock = player.level().getServer().getRecipeManager().getRecipes().stream()
                    .filter(recipe -> this.recipes.contains(recipe.id().identifier()))
                    .toList();
            player.awardRecipes(recipesToUnlock);
        }
        return new ActionResult();
    }

    @Override
    public IRewardType<?> getType() {
        return IRewardType.GIVE_RECIPES;
    }

    public static class Serializer implements IRewardSerializer<GiveRecipesReward> {

        @Override
        public GiveRecipesReward fromJson(JsonObject jsonObject, double chance, int priority) {
            return new GiveRecipesReward(
                    chance,
                    priority,
                    getIdentifiers(jsonObject, "recipes")
            );
        }

        @Override
        public GiveRecipesReward fromNetwork(RegistryFriendlyByteBuf friendlyByteBuf, double chance, int priority) {
            return new GiveRecipesReward(chance, priority, Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()).decode(friendlyByteBuf));
        }

        @Override
        public void toNetwork(RegistryFriendlyByteBuf friendlyByteBuf, GiveRecipesReward type) {
            IRewardSerializer.super.toNetwork(friendlyByteBuf, type);
            Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()).encode(friendlyByteBuf, type.recipes);
        }
    }
}