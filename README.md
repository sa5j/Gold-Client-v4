# Gold client 0.4.0 (Meteor addon, Minecraft 26.2, Fabric)
Upload everything in this folder to your GitHub repo (replace the old files, and delete the files that no longer
exist: SusChunksFinder, SusCategory, GoldSky, SusCommand), wait for the build in the Actions tab, download
gold-client-jar -> gold-client-0.4.0.jar into .minecraft/mods.

In game: Meteor GUI (Shift) -> Gold category:
 Deep Scan, Amethyst ESP, Better Freelook, Better Freecam, Gold GUI.
Chat command: .deepscan list / clear / export
HUD editor: add "gold-addon-text" (shimmering "Gold Client" label) and drag it to the bottom.

## What changed in 0.4.0
- Amethyst ESP (new): boxes every fully grown amethyst cluster and the geode around them.
- Deep Scan (rewritten): base-only detection. A chunk is flagged by one strong sign (beacon, hopper, shulker,
  ender chest, signs...) or by several different weak signs (many chests, spawner, rotated deepslate, building
  blocks...). Natural structures (mineshaft, stronghold, village, ancient city, fortress) are filtered out.
- Sus Chunks Finder, Gold Sky and the .sus command: removed.
- Better Freecam: blocks your real player cannot reach are never broken while in freecam.
- Gold GUI (rewritten): rounded dark-gold panels, centered module names, shimmering "Gold Client" at the bottom,
  pop in / pop out animation.
