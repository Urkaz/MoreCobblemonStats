![logo](https://raw.githubusercontent.com/Urkaz/MoreCobblemonStats/refs/heads/main/external_resources/more_cobblemon_stats.png)

> **Note for Modrinth Users:** When installing, the mod will suggest specific versions for all dependencies, but you can update them to newer versions if needed!

## New Stats

8 new Statistics for base Cobblemon, and more than 40 for the most used and best Cobblemon addons.

<details>
<summary>Stats List</summary>

* [Cobblemon (>=1.8.0)](https://modrinth.com/mod/cobblemon)
    * Poké Balls Thrown
    * Poké Balls Thrown Hit
    * Pokémon Defeated
    * Pokémon Terastalized
    * Pokémon Mega Evolved
    * Pokémon Forme Changes
    * Pokémon Z-Moves Used
    * Pokémon Pokédex Seen
* [Cobbledollars (>=2.0.0+Beta-6.1)](https://modrinth.com/mod/cobbledollars)
    * Cobbledollars Earned
    * Cobbledollars Lost
* [CobbleSafari (>=0.3.5)](https://modrinth.com/mod/cobblesafari)
    * Hoopa Rings Traversed
    * Safari Expeditions
    * Underground Treasures Found
    * (Visits to dimensions through Hoopa Rings):
        * Underground Adventures
        * Distortion World Visits
    * Secret Base Flags Stolen
    * Reward Balloons Looted
* [Cobblemon Quick Battle (>=1.3.8)](https://modrinth.com/mod/cobblemon-quick-battle)
    * Pokémon Quick Battles
    * Pokémon Quick Battles Won
    * Pokémon Quick Battles Started
* [Cobblemon Mega Showdown (>=1.1.2)](https://modrinth.com/mod/cobblemon-mega-showdown)
    * Pokémon Dynamaxed
    * Pokémon Ultra Burst Used
* [Cobblemon Rustling Spots (>=5.0)](https://modrinth.com/mod/cobblemon-rustling-spots)
    * Rustling Spots Examined
* [Cobblemon Marks Quests (>=1.0.3)](https://www.curseforge.com/minecraft/mc-mods/cobblemon-marks-quests/)
    * Pokémon Marks Obtained
* [Cobblemon: Research Tasks (>=2.0)](https://modrinth.com/mod/cobblemon-research-tasks) (Fabric Only)
    * Taks Completed
    * Entries Completed: _(by claiming the completed reward)_
* [Cobblemon Ultra-Beasts (>=4.2)](https://www.curseforge.com/minecraft/mc-mods/cobblemon-ultra-beasts)
    * Ultra Wormholes Entered
* [Cobblemon Snap (>=1.1.3)](https://modrinth.com/mod/cobblemon-snap)
    * Photos Taken: _(by just taking photos)_
    * Photos Registered: _(photos taken that contained a Pokémon)_
    * Snapdex Entries: _(entries considered "captured" in the Snapdex)_
    * Total Pokémon Captured: _(total count of Pokémon that appeared in photos)_
* [PokeBike (>=4.1.1)](https://modrinth.com/mod/pokebike)
    * Distance by Bike
* [Cobblemon Expeditions (>=1.8.3)](https://modrinth.com/mod/cobblemon_expeditions)
    * Expeditions Started
    * Expeditions Canceled
    * Expeditions Finished
    * Expeditions With Failed Result
    * Expeditions With Partial Result
    * Expeditions With Great Result
    * Expeditions With Successful Result
* [Cobblemon: Shadowed Hearts (>=2.0.0)](https://modrinth.com/mod/cobblemon-shadowed-hearts)
    * Shadow Pokémon Defeated
    * Shadow Pokémon Caught
    * Shadow Pokémon Purified
    * Shadow Pokémon Snagged
* [Cobblemon Battle Tower (>=1.11.24)](https://modrinth.com/mod/cobblemon-battle-tower)
    * Battles Won
    * Battles Lost
    * Runs Forfeited
    * Total Floors Completed
    * Total BP Earned
    * Best Win Streak
    * Highest Floor Reached
* [Cobblemon Wonder Trade (>=1.2.2)](https://modrinth.com/mod/cobblemon-wonder-trade)
    * Wonder Trades

</details>

## FTB Quests

You can use any of the new stats natively with FTB Quests! No special quest nodes or extra mods.

<details>
<summary>FTB Quests</summary>

FTB Quests native integration with "Stat" quest type:

![FTB Quests native integration with "Stat" quest type.](https://cdn.modrinth.com/data/67ZupZ7K/images/e8fca5b2576723a17e01e6b2b9bc38e51f5102af.png)

</details>

## Compatibility Enhancements

The mod also adds a few fixes and enhancements to other Cobblemon addons to improve the compatibility between them.

<details>
<summary>Enhancements</summary>

* [Cobblemon](https://modrinth.com/mod/cobblemon)
    * Fixed cobblemon:dex_entries stat incrementing twice on each new entry registered.
* [CobbleSafari](https://modrinth.com/mod/cobblesafari)
    * Incubators count for "Pokémon Eggs Hatched".
    * Wild Eggs count for "Pokémon Eggs Collected"
* [Cobblemon Quick Battle](https://modrinth.com/mod/cobblemon-quick-battle)
    * Triggers BATTLE_FAINTED events so other mods could handle the defeat.
* [Cobblemon: Research Tasks](https://modrinth.com/mod/cobblemon-research-tasks) (Fabric Only)
    * Correctly handles evolution through UI with the Pokémon inside the PokéBall.
* [Cobblemon Wonder Trade](https://modrinth.com/mod/cobblemon-wonder-trade)
    * Awards cobblemon:traded stat.
* [Cobblemon: Shadowed Hearts](https://modrinth.com/mod/cobblemon-shadowed-hearts)
    * Added an extra check to only trigger Snag if it's a Trainer Pokémon.
* [Cobblemon Snap](https://modrinth.com/mod/cobblemon-snap)
    * Records Pokémon captured in photos as "Seen" in the base Cobblemon Pokédex.
    * Fixes incorrect shiny odd calculation for Research Bonuses. _(Snap <=1.1.2 only)_

</details>

## Cobblemon 1.7 Compatible Versions

This mod targets Cobblemon 1.8. If you are still on Cobblemon 1.7, use the `cb1.7.3` releases with the following dependency versions instead:

<details>
<summary>Cobblemon 1.7.3 Dependency Versions</summary>

* [Cobblemon (>=1.7.3 <1.8.0)](https://modrinth.com/mod/cobblemon)
* [Cobbledollars (>=2.0.0+Beta-6.1)](https://modrinth.com/mod/cobbledollars)
* [CobbleSafari (<=0.3.4)](https://modrinth.com/mod/cobblesafari)
* [Cobblemon Quick Battle (>=1.3.8)](https://modrinth.com/mod/cobblemon-quick-battle)
* [Cobblemon Mega Showdown (>=1.9.9)](https://modrinth.com/mod/cobblemon-mega-showdown)
* [Cobblemon Rustling Spots (<=4.3)](https://modrinth.com/mod/cobblemon-rustling-spots)
* [Cobblemon Marks Quests (<=1.0.2)](https://www.curseforge.com/minecraft/mc-mods/cobblemon-marks-quests/)
* [Cobblemon: Research Tasks (>=2.0)](https://modrinth.com/mod/cobblemon-research-tasks) (Fabric Only)
* [Cobblemon Ultra-Beasts (<=3.1)](https://www.curseforge.com/minecraft/mc-mods/cobblemon-ultra-beasts) (Fabric Only)
* [Cobblemon Snap (>=1.1.2)](https://modrinth.com/mod/cobblemon-snap)
* [PokeBike (>4)](https://modrinth.com/mod/pokebike)
* [Cobblemon Expeditions (>=1.8.3)](https://modrinth.com/mod/cobblemon_expeditions)
* [Cobblemon: Shadowed Hearts (=1.0.6-Hotfix-SNAPSHOT Fabric / =1.0.6-SNAPSHOT NeoForge)](https://modrinth.com/mod/cobblemon-shadowed-hearts)
* [Cobblemon Battle Tower (>=1.11.24)](https://modrinth.com/mod/cobblemon-battle-tower)
* [Cobblemon Wonder Trade (>=1.2.2)](https://modrinth.com/mod/cobblemon-wonder-trade)

</details>
