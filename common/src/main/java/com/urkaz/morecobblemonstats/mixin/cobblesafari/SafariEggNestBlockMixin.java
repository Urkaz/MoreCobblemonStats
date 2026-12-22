package com.urkaz.morecobblemonstats.mixin.cobblesafari;

import com.cobblemon.mod.common.api.events.CobblemonEvents;
import com.cobblemon.mod.common.api.events.pokemon.CollectEggEvent;
import com.cobblemon.mod.common.api.pokemon.PokemonProperties;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.urkaz.morecobblemonstats.stats.cobblesafari.MCS_CobbleSafariStats;
import maxigregrze.cobblesafari.block.misc.SafariEggNestBlock;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Restriction(require = {@Condition(MCS_CobbleSafariStats.MOD_ID)})
@Mixin(SafariEggNestBlock.class)
public class SafariEggNestBlockMixin {

    @ModifyReturnValue(method = "useWithoutItem", at = @At("RETURN"))
    private InteractionResult mcs$hatchEggPre(InteractionResult original, BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (original == InteractionResult.CONSUME) {
            ServerPlayer serverPlayer = (ServerPlayer) player;
            CobblemonEvents.COLLECT_EGG.post(new CollectEggEvent(
                    new PokemonProperties(),
                    new Pokemon(),
                    new Pokemon(),
                    serverPlayer));
        }
        return original;
    }
}
