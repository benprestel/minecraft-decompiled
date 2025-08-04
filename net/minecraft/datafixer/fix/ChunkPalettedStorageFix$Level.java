/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntList;
/*     */ import it.unimi.dsi.fastutil.ints.IntListIterator;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.stream.Stream;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Level
/*     */ {
/*     */   private int sidesToUpgrade;
/*     */   private final ChunkPalettedStorageFix.Section[] sections;
/*     */   private final Dynamic<?> level;
/*     */   private final int x;
/*     */   private final int z;
/*     */   private final Int2ObjectMap<Dynamic<?>> blockEntities;
/*     */   
/*     */   public Level(Dynamic<?> chunkTag) {
/* 193 */     this.sections = new ChunkPalettedStorageFix.Section[16]; this.blockEntities = (Int2ObjectMap<Dynamic<?>>)new Int2ObjectLinkedOpenHashMap(16); this.level = chunkTag;
/* 194 */     this.x = chunkTag.get("xPos").asInt(0) << 4;
/* 195 */     this.z = chunkTag.get("zPos").asInt(0) << 4;
/* 196 */     chunkTag.get("TileEntities").asStreamOpt().ifSuccess(stream -> stream.forEach(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     boolean bl = chunkTag.get("convertedFromAlphaFormat").asBoolean(false);
/* 206 */     chunkTag.get("Sections").asStreamOpt().ifSuccess(stream -> stream.forEach(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 212 */     for (ChunkPalettedStorageFix.Section section : this.sections)
/* 213 */     { if (section != null)
/* 214 */         for (ObjectIterator<Int2ObjectMap.Entry<IntList>> objectIterator = section.inPlaceUpdates.int2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { IntListIterator<Integer> intListIterator; Int2ObjectMap.Entry<IntList> entry = objectIterator.next();
/* 215 */           int i = section.y << 12;
/* 216 */           switch (entry.getIntKey())
/*     */           { case 2:
/* 218 */               for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue();
/* 219 */                 j |= i;
/* 220 */                 Dynamic<?> dynamic = getBlock(j);
/* 221 */                 if ("minecraft:grass_block".equals(ChunkPalettedStorageFix.getName(dynamic))) {
/* 222 */                   String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.UP)));
/* 223 */                   if ("minecraft:snow".equals(string) || "minecraft:snow_layer".equals(string)) {
/* 224 */                     setBlock(j, ChunkPalettedStorageFix.Mapping.SNOWY_GRASS_BLOCK_STATE);
/*     */                   }
/*     */                 }  }
/*     */             
/*     */             
/*     */             case 3:
/* 230 */               for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue();
/* 231 */                 j |= i;
/* 232 */                 Dynamic<?> dynamic = getBlock(j);
/* 233 */                 if ("minecraft:podzol".equals(ChunkPalettedStorageFix.getName(dynamic))) {
/* 234 */                   String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.UP)));
/* 235 */                   if ("minecraft:snow".equals(string) || "minecraft:snow_layer".equals(string)) {
/* 236 */                     setBlock(j, ChunkPalettedStorageFix.Mapping.SNOWY_PODZOL_STATE);
/*     */                   }
/*     */                 }  }
/*     */             
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             case 110:
/* 315 */               for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue();
/* 316 */                 j |= i;
/* 317 */                 Dynamic<?> dynamic = getBlock(j);
/* 318 */                 if ("minecraft:mycelium".equals(ChunkPalettedStorageFix.getName(dynamic))) {
/* 319 */                   String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.UP)));
/* 320 */                   if ("minecraft:snow".equals(string) || "minecraft:snow_layer".equals(string)) {
/* 321 */                     setBlock(j, ChunkPalettedStorageFix.Mapping.SNOWY_MYCELIUM_STATE);
/*     */                   }
/*     */                 }  }
/*     */             
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             case 25:
/*     */               for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) {
/*     */                 int j = ((Integer)intListIterator.next()).intValue();
/*     */                 j |= i;
/*     */                 Dynamic<?> dynamic = removeBlockEntity(j);
/*     */                 if (dynamic != null) {
/*     */                   String string = Boolean.toString(dynamic.get("powered").asBoolean(false)) + Boolean.toString(dynamic.get("powered").asBoolean(false));
/*     */                   setBlock(j, ChunkPalettedStorageFix.Mapping.NOTE_BLOCK_IDS_TO_STATES.getOrDefault(string, ChunkPalettedStorageFix.Mapping.NOTE_BLOCK_IDS_TO_STATES.get("false0")));
/*     */                 } 
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             case 26:
/*     */               for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) {
/*     */                 int j = ((Integer)intListIterator.next()).intValue();
/*     */                 j |= i;
/*     */                 Dynamic<?> dynamic = getBlockEntity(j);
/*     */                 Dynamic<?> dynamic2 = getBlock(j);
/*     */                 if (dynamic != null) {
/*     */                   int k = dynamic.get("color").asInt(0);
/*     */                   if (k != 14 && k >= 0 && k < 16) {
/*     */                     String string2 = ChunkPalettedStorageFix.getProperty(dynamic2, "facing") + ChunkPalettedStorageFix.getProperty(dynamic2, "facing") + ChunkPalettedStorageFix.getProperty(dynamic2, "occupied") + ChunkPalettedStorageFix.getProperty(dynamic2, "part");
/*     */                     if (ChunkPalettedStorageFix.Mapping.BED_IDS_TO_STATES.containsKey(string2)) {
/*     */                       setBlock(j, ChunkPalettedStorageFix.Mapping.BED_IDS_TO_STATES.get(string2));
/*     */                     }
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             case 176:
/*     */             case 177:
/* 396 */               for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue();
/* 397 */                 j |= i;
/* 398 */                 Dynamic<?> dynamic = getBlockEntity(j);
/* 399 */                 Dynamic<?> dynamic2 = getBlock(j);
/* 400 */                 if (dynamic != null)
/* 401 */                 { int k = dynamic.get("Base").asInt(0);
/* 402 */                   if (k != 15 && k >= 0 && k < 16)
/* 403 */                   { String string2 = ChunkPalettedStorageFix.getProperty(dynamic2, (entry.getIntKey() == 176) ? "rotation" : "facing") + "_" + ChunkPalettedStorageFix.getProperty(dynamic2, (entry.getIntKey() == 176) ? "rotation" : "facing");
/* 404 */                     if (ChunkPalettedStorageFix.Mapping.BANNER_IDS_TO_STATES.containsKey(string2))
/* 405 */                       setBlock(j, ChunkPalettedStorageFix.Mapping.BANNER_IDS_TO_STATES.get(string2));  }  }  } 
/*     */             case 86: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if ("minecraft:carved_pumpkin".equals(ChunkPalettedStorageFix.getName(dynamic))) { String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.DOWN))); if ("minecraft:grass_block".equals(string) || "minecraft:dirt".equals(string))
/*     */                     setBlock(j, ChunkPalettedStorageFix.Mapping.PUMPKIN_STATE);  }  } 
/*     */             case 140: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = removeBlockEntity(j); if (dynamic != null) { String string = dynamic.get("Item").asString("") + dynamic.get("Item").asString(""); setBlock(j, ChunkPalettedStorageFix.Mapping.PLANT_TO_FLOWER_POT_STATES.getOrDefault(string, ChunkPalettedStorageFix.Mapping.PLANT_TO_FLOWER_POT_STATES.get("minecraft:air0"))); }  } 
/*     */             case 144: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlockEntity(j); if (dynamic != null) { String string2, string = String.valueOf(dynamic.get("SkullType").asInt(0)); String string3 = ChunkPalettedStorageFix.getProperty(getBlock(j), "facing"); if ("up".equals(string3) || "down".equals(string3)) { string2 = string + string; } else { string2 = string + string; }  dynamic.remove("SkullType"); dynamic.remove("facing"); dynamic.remove("Rot"); setBlock(j, ChunkPalettedStorageFix.Mapping.SKULL_IDS_TO_STATES.getOrDefault(string2, ChunkPalettedStorageFix.Mapping.SKULL_IDS_TO_STATES.get("0north"))); }  } 
/*     */             case 64: case 71: case 193: case 194: case 195: case 196: case 197: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if (ChunkPalettedStorageFix.getName(dynamic).endsWith("_door")) { Dynamic<?> dynamic2 = getBlock(j); if ("lower".equals(ChunkPalettedStorageFix.getProperty(dynamic2, "half"))) { int k = adjacentTo(j, ChunkPalettedStorageFix.Facing.UP); Dynamic<?> dynamic3 = getBlock(k); String string4 = ChunkPalettedStorageFix.getName(dynamic2); if (string4.equals(ChunkPalettedStorageFix.getName(dynamic3))) { String string5 = ChunkPalettedStorageFix.getProperty(dynamic2, "facing"); String string6 = ChunkPalettedStorageFix.getProperty(dynamic2, "open"); String string7 = bl ? "left" : ChunkPalettedStorageFix.getProperty(dynamic3, "hinge"); String string8 = bl ? "false" : ChunkPalettedStorageFix.getProperty(dynamic3, "powered"); setBlock(j, ChunkPalettedStorageFix.Mapping.DOOR_IDS_TO_STATES.get(string4 + string4 + "lower" + string5 + string7 + string6)); setBlock(k, ChunkPalettedStorageFix.Mapping.DOOR_IDS_TO_STATES.get(string4 + string4 + "upper" + string5 + string7 + string6)); }  }  }  } 
/*     */             case 175: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if ("upper".equals(ChunkPalettedStorageFix.getProperty(dynamic, "half"))) { Dynamic<?> dynamic2 = getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.DOWN)); String string3 = ChunkPalettedStorageFix.getName(dynamic2); switch (string3) { case "minecraft:sunflower": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_SUNFLOWER_STATE);
/*     */                     case "minecraft:lilac": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_LILAC_STATE);
/*     */                     case "minecraft:tall_grass": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_TALL_GRASS_STATE);
/*     */                     case "minecraft:large_fern": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_LARGE_FERN_STATE);
/*     */                     case "minecraft:rose_bush":
/*     */                       setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_ROSE_BUSH_STATE);
/*     */                     case "minecraft:peony":
/* 418 */                       setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_PEONY_STATE); }  }  }  }  }   }  } @Nullable private Dynamic<?> getBlockEntity(int packedLocalPos) { return (Dynamic)this.blockEntities.get(packedLocalPos); }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Dynamic<?> removeBlockEntity(int packedLocalPos) {
/* 423 */     return (Dynamic)this.blockEntities.remove(packedLocalPos);
/*     */   }
/*     */   
/*     */   public static int adjacentTo(int packedLocalPos, ChunkPalettedStorageFix.Facing direction) {
/* 427 */     switch (direction.getAxis().ordinal()) { default: throw new MatchException(null, null);
/*     */       case 0:
/* 429 */         i = (packedLocalPos & 0xF) + direction.getDirection().getOffset();
/* 430 */         return (i < 0 || i > 15) ? -1 : (packedLocalPos & 0xFFFFFFF0 | i);
/*     */       
/*     */       case 1:
/* 433 */         i = (packedLocalPos >> 8) + direction.getDirection().getOffset();
/* 434 */         return (i < 0 || i > 255) ? -1 : (packedLocalPos & 0xFF | i << 8);
/*     */       case 2:
/*     */         break; }
/* 437 */      int i = (packedLocalPos >> 4 & 0xF) + direction.getDirection().getOffset();
/* 438 */     return (i < 0 || i > 15) ? -1 : (packedLocalPos & 0xFFFFFF0F | i << 4);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void setBlock(int packedLocalPos, Dynamic<?> dynamic) {
/* 444 */     if (packedLocalPos < 0 || packedLocalPos > 65535)
/* 445 */       return;  ChunkPalettedStorageFix.Section section = getSection(packedLocalPos);
/* 446 */     if (section == null)
/* 447 */       return;  section.setBlock(packedLocalPos & 0xFFF, dynamic);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private ChunkPalettedStorageFix.Section getSection(int packedLocalPos) {
/* 454 */     int i = packedLocalPos >> 12;
/* 455 */     return (i < this.sections.length) ? this.sections[i] : null;
/*     */   }
/*     */   
/*     */   public Dynamic<?> getBlock(int packedLocalPos) {
/* 459 */     if (packedLocalPos < 0 || packedLocalPos > 65535)
/*     */     {
/*     */ 
/*     */       
/* 463 */       return ChunkPalettedStorageFix.Mapping.AIR_STATE; } 
/*     */     ChunkPalettedStorageFix.Section section = getSection(packedLocalPos);
/*     */     return (section == null) ? ChunkPalettedStorageFix.Mapping.AIR_STATE : section.getBlock(packedLocalPos & 0xFFF);
/*     */   }
/*     */   public Dynamic<?> transform() {
/* 468 */     Dynamic<?> dynamic = this.level;
/* 469 */     if (this.blockEntities.isEmpty()) {
/* 470 */       dynamic = dynamic.remove("TileEntities");
/*     */     } else {
/* 472 */       dynamic = dynamic.set("TileEntities", dynamic.createList(this.blockEntities.values().stream()));
/*     */     } 
/*     */     
/* 475 */     Dynamic<?> dynamic2 = dynamic.emptyMap();
/* 476 */     List<Dynamic<?>> list = Lists.newArrayList();
/*     */     
/* 478 */     for (ChunkPalettedStorageFix.Section section : this.sections) {
/* 479 */       if (section != null) {
/* 480 */         list.add(section.transform());
/* 481 */         dynamic2 = dynamic2.set(String.valueOf(section.y), dynamic2.createIntList(Arrays.stream(section.innerPositions.toIntArray())));
/*     */       } 
/*     */     } 
/*     */     
/* 485 */     Dynamic<?> dynamic3 = dynamic.emptyMap();
/* 486 */     dynamic3 = dynamic3.set("Sides", dynamic3.createByte((byte)this.sidesToUpgrade));
/* 487 */     dynamic3 = dynamic3.set("Indices", dynamic2);
/* 488 */     return dynamic.set("UpgradeData", dynamic3).set("Sections", dynamic3.createList(list.stream()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkPalettedStorageFix$Level.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */