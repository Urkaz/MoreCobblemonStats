# Mod Versions

**This is a note to my future self**. If you are not me, please ignore this file.

Updating the mod is a mess because the hundred different versions and combinations available between all mods.

Each time the mod needs to be updated:

* First update all "Runtime Versions" to the latest available and test everything to see if it keeps working.
  * If it works: fine! There is nothing to update!
  * If not: then fix the errors and update the needed "Compile Versions" and "Declared Minimum" for each problematic mod, but keep the rest.

It the update is to a new major Cobblemon version (like 1.7 -> 1.8):

* Create a new branch for the old version (eg. cb1.7).
* Update release-please-config.json with:
```
{
  "release-type": "simple",
  "include-component-in-tag": true,    <- this!
  "packages": {
    ".": {
      "component": "cb1.7",            <- and this!
      "extra-files": ["gradle-version.properties"]
    }
  }
}
  ```
* Update all mods all "Runtime Versions" to the latest available for that Cobblemon release.
* Update all version ranges where needed (some mods may need now pinned versions, while others will need <= instead of >=).

* Set the release please component BEFORE cutting the first release on that branch, not after.
* From now on, NEVER merge that branch back into main with a plain merge commit. Always use `git merge --squash <branch>` or cherry-pick individual commits or it will break "Release Please" ability to correctly create the changelog and PRs... *sigh*

# Current Mod Versions for 1.8

| Mod | Compile Version | Runtime Version | Declared Minimum |
|---|---|---|---|
| Cobblemon | 1.8.0 | 1.8.4 | \>=1.8.0 |
| Cobbledollars | 2.0.0+Beta-6.1 | - | \>=2.0.0 |
| CobbleSafari | 0.3.5 | 0.4.1 | \>=0.3.5 |
| Quick Battle | 1.3.8 | - | \>=1.3.8 |
| Mega Showdown | 1.1.2 | 1.3.3 | \>=1.1.2 |
| Rustling Spots | 5.0 | 6.1.2 | \>=5.0 |
| MarksQuests | 1.0.3 | - | \>=1.0.3 |
| Research Tasks | 2.0 | - | \>=2.0 |
| Cobblemon Snap | 1.1.3 | - | \>=1.1.3 |
| PokeBike | 4.1.1 | - | \>=4.1.1 |
| Expeditions | 1.8.3 | - | \>=1.8.3 |
| Shadowed Hearts | 2.0.0 | 2.0.1 | \>=2.0.0 |
| Battle Tower | 1.11.24 | - | \>=1.11.24 |
| Ultra-Beasts | 4.0 | 4.2 | \>=4.2 |
| Wonder Trade | 1.2.2 | - | \>=1.2.2 |
