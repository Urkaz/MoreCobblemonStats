package com.urkaz.morecobblemonstats.mixin.cobblemon;

import com.cobblemon.mod.common.api.pokedex.PokedexEntryProgress;
import com.cobblemon.mod.common.api.pokedex.PokedexManager;
import com.cobblemon.mod.common.api.pokedex.SpeciesDexRecord;
import com.cobblemon.mod.common.util.PlayerExtensionsKt;
import com.urkaz.morecobblemonstats.extensions.ServerPlayerExtensions;
import com.urkaz.morecobblemonstats.stats.MCS_Stats;
import com.urkaz.morecobblemonstats.stats.cobblemon.MCS_CobblemonStats;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Mixin(PokedexManager.class)
public class PokedexManagerMixin {

    // Triggered on every species record update (battle, pokedex scan, catch), so the stat stays in sync.
    @Inject(method = "onSpeciesRecordUpdated", at = @At(value = "TAIL"))
    void mcs$recalculateEncountered(SpeciesDexRecord speciesDexRecord, CallbackInfo ci) {
        PokedexManager self = (PokedexManager) (Object) this;
        ServerPlayer player = PlayerExtensionsKt.getPlayer(self.getUuid());
        if (player == null) return;

        // Recalculate seen across all species records
        AtomicInteger seen = new AtomicInteger();
        Map<ResourceLocation, SpeciesDexRecord> speciesRecords = self.getSpeciesRecords();
        speciesRecords.values().forEach(dexRecord -> {
            if (dexRecord.getKnowledge().ordinal() >= PokedexEntryProgress.ENCOUNTERED.ordinal())
                seen.getAndIncrement();
        });

        ((ServerPlayerExtensions) player).mcs$setStat(MCS_Stats.getStat(MCS_CobblemonStats.DEX_ENCOUNTERED), seen.intValue());
    }
}
