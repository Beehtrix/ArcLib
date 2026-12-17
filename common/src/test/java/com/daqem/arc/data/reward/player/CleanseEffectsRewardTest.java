package com.daqem.arc.data.reward.player;

import com.daqem.arc.api.action.result.ActionResult;
import com.daqem.arc.api.player.ArcPlayer;
import com.daqem.arc.data.ActionData;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.player.Player;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CleanseEffectsRewardTest {

    static {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private static MobEffectInstance effectOf(MobEffectCategory category) {
        MobEffectInstance instance = mock(MobEffectInstance.class);
        MobEffect effect = mock(MobEffect.class);
        when(effect.getCategory()).thenReturn(category);
        Holder<MobEffect> holder = Holder.direct(effect);
        when(instance.getEffect()).thenReturn(holder);
        return instance;
    }

    @Test
    void removesMatchingEffectsWhenTheActiveEffectsCollectionIsBackedByASet() {
        MobEffectInstance firstHarmful = effectOf(MobEffectCategory.HARMFUL);
        MobEffectInstance secondHarmful = effectOf(MobEffectCategory.HARMFUL);
        MobEffectInstance beneficial = effectOf(MobEffectCategory.BENEFICIAL);

        Set<MobEffectInstance> active = new HashSet<>(List.of(firstHarmful, secondHarmful, beneficial));
        Player player = mock(Player.class);
        when(player.getActiveEffects()).thenReturn(active);
        when(player.removeEffect(any())).thenAnswer(invocation -> {
            Holder<MobEffect> holder = invocation.getArgument(0);
            return active.removeIf(effect -> effect.getEffect() == holder);
        });

        ArcPlayer arcPlayer = mock(ArcPlayer.class);
        when(arcPlayer.arc$getPlayer()).thenReturn(player);
        ActionData actionData = new ActionData(arcPlayer, null, Map.of());

        ActionResult result = new CleanseEffectsReward(1.0, 0, false, true, false).apply(actionData);

        assertNotNull(result);
        assertEquals(Set.of(beneficial), active);
    }
}
