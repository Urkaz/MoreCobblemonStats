package com.urkaz.morecobblemonstats.mixin.cobblesafari;

import com.urkaz.morecobblemonstats.stats.MCS_Stats;
import com.urkaz.morecobblemonstats.stats.cobblesafari.MCS_CobbleSafariStats;
import maxigregrze.cobblesafari.entity.BalloonEntity;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Restriction(require = {@Condition(MCS_CobbleSafariStats.MOD_ID)})
@Mixin(BalloonEntity.class)
public class BalloonEntityMixin {

    @Inject(
            method = "mobInteract",
            at = @At(value = "INVOKE",
                    target = "Lmaxigregrze/cobblesafari/entity/BalloonEntity;dropBalloonLoot()V")
    )
    private void mcs$dropBalloonLoot(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.awardStat(MCS_Stats.getStat(MCS_CobbleSafariStats.SAFARI_BALLOON_DROP));
        }
    }
}
