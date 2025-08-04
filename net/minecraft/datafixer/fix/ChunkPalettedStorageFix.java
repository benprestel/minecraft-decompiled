/*      */ package net.minecraft.datafixer.fix;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Maps;
/*      */ import com.mojang.datafixers.DataFixUtils;
/*      */ import com.mojang.datafixers.schemas.Schema;
/*      */ import com.mojang.datafixers.types.Type;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import com.mojang.serialization.Dynamic;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*      */ import it.unimi.dsi.fastutil.ints.IntList;
/*      */ import it.unimi.dsi.fastutil.ints.IntListIterator;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.util.Arrays;
/*      */ import java.util.BitSet;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.function.Supplier;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.datafixer.FixUtil;
/*      */ import net.minecraft.datafixer.TypeReferences;
/*      */ import net.minecraft.util.collection.Int2ObjectBiMap;
/*      */ import net.minecraft.util.math.WordPackedArray;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ public class ChunkPalettedStorageFix extends DataFix {
/*      */   private static final int field_29871 = 128;
/*      */   private static final int field_29872 = 64;
/*      */   private static final int field_29873 = 32;
/*      */   private static final int field_29874 = 16;
/*      */   private static final int field_29875 = 8;
/*      */   private static final int field_29876 = 4;
/*      */   private static final int field_29877 = 2;
/*      */   private static final int field_29878 = 1;
/*      */   static final Logger LOGGER = LogUtils.getLogger();
/*      */   private static final int field_29870 = 4096;
/*      */   
/*      */   public ChunkPalettedStorageFix(Schema schema, boolean bl) {
/*   47 */     super(schema, bl);
/*      */   }
/*      */   
/*      */   public static String getName(Dynamic<?> dynamic) {
/*   51 */     return dynamic.get("Name").asString("");
/*      */   }
/*      */   
/*      */   public static String getProperty(Dynamic<?> dynamic, String propertyKey) {
/*   55 */     return dynamic.get("Properties").get(propertyKey).asString("");
/*      */   }
/*      */   
/*      */   public static int addTo(Int2ObjectBiMap<Dynamic<?>> int2ObjectBiMap, Dynamic<?> dynamic) {
/*   59 */     int i = int2ObjectBiMap.getRawId(dynamic);
/*   60 */     if (i == -1) {
/*   61 */       i = int2ObjectBiMap.add(dynamic);
/*      */     }
/*      */     
/*   64 */     return i;
/*      */   }
/*      */   
/*      */   private Dynamic<?> fixChunk(Dynamic<?> chunkDynamic) {
/*   68 */     Optional<? extends Dynamic<?>> optional = chunkDynamic.get("Level").result();
/*   69 */     if (optional.isPresent() && ((Dynamic)optional.get()).get("Sections").asStreamOpt().result().isPresent())
/*   70 */       return chunkDynamic.set("Level", (new Level(optional.get())).transform()); 
/*   71 */     return chunkDynamic;
/*      */   }
/*      */ 
/*      */   
/*      */   public TypeRewriteRule makeRule() {
/*   76 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/*   77 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.CHUNK);
/*   78 */     return writeFixAndRead("ChunkPalettedStorageFix", type, type2, this::fixChunk);
/*      */   }
/*      */   
/*      */   public static int getSideToUpgradeFlag(boolean west, boolean east, boolean north, boolean south) {
/*   82 */     int i = 0;
/*   83 */     if (north) {
/*   84 */       if (east) {
/*   85 */         i |= 0x2;
/*   86 */       } else if (west) {
/*   87 */         i |= 0x80;
/*      */       } else {
/*   89 */         i |= 0x1;
/*      */       } 
/*   91 */     } else if (south) {
/*   92 */       if (west) {
/*   93 */         i |= 0x20;
/*   94 */       } else if (east) {
/*   95 */         i |= 0x8;
/*      */       } else {
/*   97 */         i |= 0x10;
/*      */       } 
/*   99 */     } else if (east) {
/*  100 */       i |= 0x4;
/*  101 */     } else if (west) {
/*  102 */       i |= 0x40;
/*      */     } 
/*      */     
/*  105 */     return i;
/*      */   }
/*      */   
/*      */   private static class ChunkNibbleArray {
/*      */     private static final int CONTENTS_LENGTH = 2048;
/*      */     private static final int field_29880 = 4;
/*      */     private final byte[] contents;
/*      */     
/*      */     public ChunkNibbleArray() {
/*  114 */       this.contents = new byte[2048];
/*      */     }
/*      */     
/*      */     public ChunkNibbleArray(byte[] contents) {
/*  118 */       this.contents = contents;
/*  119 */       if (contents.length != 2048) {
/*  120 */         throw new IllegalArgumentException("ChunkNibbleArrays should be 2048 bytes not: " + contents.length);
/*      */       }
/*      */     }
/*      */     
/*      */     public int get(int x, int y, int z) {
/*  125 */       int i = getRawIndex(y << 8 | z << 4 | x);
/*  126 */       return usesLowNibble(y << 8 | z << 4 | x) ? (this.contents[i] & 0xF) : (this.contents[i] >> 4 & 0xF);
/*      */     }
/*      */     
/*      */     private boolean usesLowNibble(int index) {
/*  130 */       return ((index & 0x1) == 0);
/*      */     }
/*      */     
/*      */     private int getRawIndex(int index) {
/*  134 */       return index >> 1;
/*      */     }
/*      */   }
/*      */   
/*      */   public enum Facing
/*      */   {
/*      */     DOWN((String)Direction.NEGATIVE, Axis.Y),
/*      */     UP((String)Direction.POSITIVE, Axis.Y),
/*      */     NORTH((String)Direction.NEGATIVE, Axis.Z),
/*      */     SOUTH((String)Direction.POSITIVE, Axis.Z),
/*      */     WEST((String)Direction.NEGATIVE, Axis.X),
/*      */     EAST((String)Direction.POSITIVE, Axis.X);
/*      */     private final Axis axis;
/*      */     private final Direction direction;
/*      */     
/*      */     Facing(Direction direction, Axis axis) {
/*  150 */       this.axis = axis;
/*  151 */       this.direction = direction;
/*      */     }
/*      */     
/*      */     public Direction getDirection() {
/*  155 */       return this.direction;
/*      */     }
/*      */     
/*      */     public Axis getAxis() {
/*  159 */       return this.axis;
/*      */     }
/*      */ 
/*      */     
/*      */     public enum Axis
/*      */     {
/*      */       X, Y, Z;
/*      */     }
/*      */     
/*      */     public enum Direction
/*      */     {
/*      */       POSITIVE(1),
/*      */       NEGATIVE(-1);
/*      */       private final int offset;
/*      */       
/*      */       Direction(int offset) {
/*  175 */         this.offset = offset;
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       public int getOffset()
/*      */       {
/* 1057 */         return this.offset; } } } public enum Direction { POSITIVE(1), NEGATIVE(-1); private final int offset; Direction(int offset) { this.offset = offset; } public int getOffset() { return this.offset; } } private static final class Level { private int sidesToUpgrade; private final ChunkPalettedStorageFix.Section[] sections; private final Dynamic<?> level; private final int x; private final int z; private final Int2ObjectMap<Dynamic<?>> blockEntities; public Level(Dynamic<?> chunkTag) { this.sections = new ChunkPalettedStorageFix.Section[16]; this.blockEntities = (Int2ObjectMap<Dynamic<?>>)new Int2ObjectLinkedOpenHashMap(16); this.level = chunkTag; this.x = chunkTag.get("xPos").asInt(0) << 4; this.z = chunkTag.get("zPos").asInt(0) << 4; chunkTag.get("TileEntities").asStreamOpt().ifSuccess(stream -> stream.forEach(())); boolean bl = chunkTag.get("convertedFromAlphaFormat").asBoolean(false); chunkTag.get("Sections").asStreamOpt().ifSuccess(stream -> stream.forEach(())); for (ChunkPalettedStorageFix.Section section : this.sections) { if (section != null) for (ObjectIterator<Int2ObjectMap.Entry<IntList>> objectIterator = section.inPlaceUpdates.int2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { IntListIterator<Integer> intListIterator; Int2ObjectMap.Entry<IntList> entry = objectIterator.next(); int i = section.y << 12; switch (entry.getIntKey()) { case 2: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if ("minecraft:grass_block".equals(ChunkPalettedStorageFix.getName(dynamic))) { String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.UP))); if ("minecraft:snow".equals(string) || "minecraft:snow_layer".equals(string)) setBlock(j, ChunkPalettedStorageFix.Mapping.SNOWY_GRASS_BLOCK_STATE);  }  } case 3: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if ("minecraft:podzol".equals(ChunkPalettedStorageFix.getName(dynamic))) { String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.UP))); if ("minecraft:snow".equals(string) || "minecraft:snow_layer".equals(string)) setBlock(j, ChunkPalettedStorageFix.Mapping.SNOWY_PODZOL_STATE);  }  } case 110: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if ("minecraft:mycelium".equals(ChunkPalettedStorageFix.getName(dynamic))) { String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.UP))); if ("minecraft:snow".equals(string) || "minecraft:snow_layer".equals(string)) setBlock(j, ChunkPalettedStorageFix.Mapping.SNOWY_MYCELIUM_STATE);  }  } case 25: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = removeBlockEntity(j); if (dynamic != null) { String string = Boolean.toString(dynamic.get("powered").asBoolean(false)) + Boolean.toString(dynamic.get("powered").asBoolean(false)); setBlock(j, ChunkPalettedStorageFix.Mapping.NOTE_BLOCK_IDS_TO_STATES.getOrDefault(string, ChunkPalettedStorageFix.Mapping.NOTE_BLOCK_IDS_TO_STATES.get("false0"))); }  } case 26: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlockEntity(j); Dynamic<?> dynamic2 = getBlock(j); if (dynamic != null) { int k = dynamic.get("color").asInt(0); if (k != 14 && k >= 0 && k < 16) { String string2 = ChunkPalettedStorageFix.getProperty(dynamic2, "facing") + ChunkPalettedStorageFix.getProperty(dynamic2, "facing") + ChunkPalettedStorageFix.getProperty(dynamic2, "occupied") + ChunkPalettedStorageFix.getProperty(dynamic2, "part"); if (ChunkPalettedStorageFix.Mapping.BED_IDS_TO_STATES.containsKey(string2)) setBlock(j, ChunkPalettedStorageFix.Mapping.BED_IDS_TO_STATES.get(string2));  }  }  } case 176: case 177: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlockEntity(j); Dynamic<?> dynamic2 = getBlock(j); if (dynamic != null) { int k = dynamic.get("Base").asInt(0); if (k != 15 && k >= 0 && k < 16) { String string2 = ChunkPalettedStorageFix.getProperty(dynamic2, (entry.getIntKey() == 176) ? "rotation" : "facing") + "_" + ChunkPalettedStorageFix.getProperty(dynamic2, (entry.getIntKey() == 176) ? "rotation" : "facing"); if (ChunkPalettedStorageFix.Mapping.BANNER_IDS_TO_STATES.containsKey(string2)) setBlock(j, ChunkPalettedStorageFix.Mapping.BANNER_IDS_TO_STATES.get(string2));  }  }  } case 86: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if ("minecraft:carved_pumpkin".equals(ChunkPalettedStorageFix.getName(dynamic))) { String string = ChunkPalettedStorageFix.getName(getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.DOWN))); if ("minecraft:grass_block".equals(string) || "minecraft:dirt".equals(string)) setBlock(j, ChunkPalettedStorageFix.Mapping.PUMPKIN_STATE);  }  } case 140: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = removeBlockEntity(j); if (dynamic != null) { String string = dynamic.get("Item").asString("") + dynamic.get("Item").asString(""); setBlock(j, ChunkPalettedStorageFix.Mapping.PLANT_TO_FLOWER_POT_STATES.getOrDefault(string, ChunkPalettedStorageFix.Mapping.PLANT_TO_FLOWER_POT_STATES.get("minecraft:air0"))); }  } case 144: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlockEntity(j); if (dynamic != null) { String string2, string = String.valueOf(dynamic.get("SkullType").asInt(0)); String string3 = ChunkPalettedStorageFix.getProperty(getBlock(j), "facing"); if ("up".equals(string3) || "down".equals(string3)) { string2 = string + string; } else { string2 = string + string; }  dynamic.remove("SkullType"); dynamic.remove("facing"); dynamic.remove("Rot"); setBlock(j, ChunkPalettedStorageFix.Mapping.SKULL_IDS_TO_STATES.getOrDefault(string2, ChunkPalettedStorageFix.Mapping.SKULL_IDS_TO_STATES.get("0north"))); }  } case 64: case 71: case 193: case 194: case 195: case 196: case 197: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if (ChunkPalettedStorageFix.getName(dynamic).endsWith("_door")) { Dynamic<?> dynamic2 = getBlock(j); if ("lower".equals(ChunkPalettedStorageFix.getProperty(dynamic2, "half"))) { int k = adjacentTo(j, ChunkPalettedStorageFix.Facing.UP); Dynamic<?> dynamic3 = getBlock(k); String string4 = ChunkPalettedStorageFix.getName(dynamic2); if (string4.equals(ChunkPalettedStorageFix.getName(dynamic3))) { String string5 = ChunkPalettedStorageFix.getProperty(dynamic2, "facing"); String string6 = ChunkPalettedStorageFix.getProperty(dynamic2, "open"); String string7 = bl ? "left" : ChunkPalettedStorageFix.getProperty(dynamic3, "hinge"); String string8 = bl ? "false" : ChunkPalettedStorageFix.getProperty(dynamic3, "powered"); setBlock(j, ChunkPalettedStorageFix.Mapping.DOOR_IDS_TO_STATES.get(string4 + string4 + "lower" + string5 + string7 + string6)); setBlock(k, ChunkPalettedStorageFix.Mapping.DOOR_IDS_TO_STATES.get(string4 + string4 + "upper" + string5 + string7 + string6)); }  }  }  } case 175: for (intListIterator = ((IntList)entry.getValue()).iterator(); intListIterator.hasNext(); ) { int j = ((Integer)intListIterator.next()).intValue(); j |= i; Dynamic<?> dynamic = getBlock(j); if ("upper".equals(ChunkPalettedStorageFix.getProperty(dynamic, "half"))) { Dynamic<?> dynamic2 = getBlock(adjacentTo(j, ChunkPalettedStorageFix.Facing.DOWN)); String string3 = ChunkPalettedStorageFix.getName(dynamic2); switch (string3) { case "minecraft:sunflower": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_SUNFLOWER_STATE);case "minecraft:lilac": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_LILAC_STATE);case "minecraft:tall_grass": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_TALL_GRASS_STATE);case "minecraft:large_fern": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_LARGE_FERN_STATE);case "minecraft:rose_bush": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_ROSE_BUSH_STATE);case "minecraft:peony": setBlock(j, ChunkPalettedStorageFix.Mapping.UPPER_HALF_PEONY_STATE); }  }  }  }  }   }  } @Nullable private Dynamic<?> getBlockEntity(int packedLocalPos) { return (Dynamic)this.blockEntities.get(packedLocalPos); } @Nullable private Dynamic<?> removeBlockEntity(int packedLocalPos) { return (Dynamic)this.blockEntities.remove(packedLocalPos); } public static int adjacentTo(int packedLocalPos, ChunkPalettedStorageFix.Facing direction) { switch (direction.getAxis().ordinal()) { default: throw new MatchException(null, null);case 0: i = (packedLocalPos & 0xF) + direction.getDirection().getOffset(); return (i < 0 || i > 15) ? -1 : (packedLocalPos & 0xFFFFFFF0 | i);case 1: i = (packedLocalPos >> 8) + direction.getDirection().getOffset(); return (i < 0 || i > 255) ? -1 : (packedLocalPos & 0xFF | i << 8);case 2: break; }  int i = (packedLocalPos >> 4 & 0xF) + direction.getDirection().getOffset(); return (i < 0 || i > 15) ? -1 : (packedLocalPos & 0xFFFFFF0F | i << 4); } private void setBlock(int packedLocalPos, Dynamic<?> dynamic) { if (packedLocalPos < 0 || packedLocalPos > 65535) return;  ChunkPalettedStorageFix.Section section = getSection(packedLocalPos); if (section == null) return;  section.setBlock(packedLocalPos & 0xFFF, dynamic); } @Nullable private ChunkPalettedStorageFix.Section getSection(int packedLocalPos) { int i = packedLocalPos >> 12; return (i < this.sections.length) ? this.sections[i] : null; } public Dynamic<?> getBlock(int packedLocalPos) { if (packedLocalPos < 0 || packedLocalPos > 65535) return ChunkPalettedStorageFix.Mapping.AIR_STATE;  ChunkPalettedStorageFix.Section section = getSection(packedLocalPos); return (section == null) ? ChunkPalettedStorageFix.Mapping.AIR_STATE : section.getBlock(packedLocalPos & 0xFFF); } public Dynamic<?> transform() { Dynamic<?> dynamic = this.level; if (this.blockEntities.isEmpty()) { dynamic = dynamic.remove("TileEntities"); } else { dynamic = dynamic.set("TileEntities", dynamic.createList(this.blockEntities.values().stream())); }  Dynamic<?> dynamic2 = dynamic.emptyMap(); List<Dynamic<?>> list = Lists.newArrayList(); for (ChunkPalettedStorageFix.Section section : this.sections) { if (section != null) { list.add(section.transform()); dynamic2 = dynamic2.set(String.valueOf(section.y), dynamic2.createIntList(Arrays.stream(section.innerPositions.toIntArray()))); }  }  Dynamic<?> dynamic3 = dynamic.emptyMap(); dynamic3 = dynamic3.set("Sides", dynamic3.createByte((byte)this.sidesToUpgrade)); dynamic3 = dynamic3.set("Indices", dynamic2); return dynamic.set("UpgradeData", dynamic3).set("Sections", dynamic3.createList(list.stream())); } } private static class Mapping { private static void skull(Map<String, Dynamic<?>> map, int id, String entity, String type) { map.put("" + id + "north", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "north"))); map.put("" + id + "east", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "east"))); map.put("" + id + "south", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "south"))); map.put("" + id + "west", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "west"))); for (int i = 0; i < 16; i++) map.put("" + id + id, FixUtil.createBlockState("minecraft:" + entity + "_" + type, Map.of("rotation", String.valueOf(i))));  } private static void door(Map<String, Dynamic<?>> map, String id) { String string = "minecraft:" + id; map.put("minecraft:" + id + "eastlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "eastlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "eastlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "eastlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "eastlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "eastlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "eastlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "eastlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "eastupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "eastupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "eastupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "eastupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "eastupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "eastupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "eastupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "eastupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "northlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "northlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "northlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "northlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "northlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "northlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "northlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "northlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "northupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "northupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "northupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "northupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "northupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "northupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "northupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "northupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "southlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "southlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "southlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "southlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "southlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "southlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "southlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "southlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "southupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "southupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "southupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "southupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "southupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "southupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "southupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "southupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "westlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "westlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "westlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "westlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "westlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "westlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "westlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "westlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "westupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "westupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "westupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "westupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "true", "powered", "true"))); map.put("minecraft:" + id + "westupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "false", "powered", "false"))); map.put("minecraft:" + id + "westupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "false", "powered", "true"))); map.put("minecraft:" + id + "westupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "true", "powered", "false"))); map.put("minecraft:" + id + "westupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "true", "powered", "true"))); } private static void bed(Map<String, Dynamic<?>> map, int id, String color) { map.put("southfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "south", "occupied", "false", "part", "foot"))); map.put("westfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "west", "occupied", "false", "part", "foot"))); map.put("northfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "north", "occupied", "false", "part", "foot"))); map.put("eastfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "east", "occupied", "false", "part", "foot"))); map.put("southfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "south", "occupied", "false", "part", "head"))); map.put("westfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "west", "occupied", "false", "part", "head"))); map.put("northfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "north", "occupied", "false", "part", "head"))); map.put("eastfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "east", "occupied", "false", "part", "head"))); map.put("southtruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "south", "occupied", "true", "part", "head"))); map.put("westtruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "west", "occupied", "true", "part", "head"))); map.put("northtruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "north", "occupied", "true", "part", "head"))); map.put("easttruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "east", "occupied", "true", "part", "head"))); } private static void banner(Map<String, Dynamic<?>> map, int id, String color) { for (int i = 0; i < 16; i++) map.put("" + i + "_" + i, FixUtil.createBlockState("minecraft:" + color + "_banner", Map.of("rotation", String.valueOf(i))));  map.put("north_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "north"))); map.put("south_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "south"))); map.put("west_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "west"))); map.put("east_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "east"))); } static final BitSet field_52401 = new BitSet(256); static final BitSet field_52402 = new BitSet(256); static final Dynamic<?> PUMPKIN_STATE = FixUtil.createBlockState("minecraft:pumpkin"); static final Dynamic<?> SNOWY_PODZOL_STATE = FixUtil.createBlockState("minecraft:podzol", Map.of("snowy", "true")); static final Dynamic<?> SNOWY_GRASS_BLOCK_STATE = FixUtil.createBlockState("minecraft:grass_block", Map.of("snowy", "true")); static final Dynamic<?> SNOWY_MYCELIUM_STATE = FixUtil.createBlockState("minecraft:mycelium", Map.of("snowy", "true")); static final Dynamic<?> UPPER_HALF_SUNFLOWER_STATE = FixUtil.createBlockState("minecraft:sunflower", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_LILAC_STATE = FixUtil.createBlockState("minecraft:lilac", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_TALL_GRASS_STATE = FixUtil.createBlockState("minecraft:tall_grass", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_LARGE_FERN_STATE = FixUtil.createBlockState("minecraft:large_fern", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_ROSE_BUSH_STATE = FixUtil.createBlockState("minecraft:rose_bush", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_PEONY_STATE = FixUtil.createBlockState("minecraft:peony", Map.of("half", "upper")); static final Map<String, Dynamic<?>> PLANT_TO_FLOWER_POT_STATES; static final Map<String, Dynamic<?>> SKULL_IDS_TO_STATES; static final Map<String, Dynamic<?>> DOOR_IDS_TO_STATES; static final Map<String, Dynamic<?>> NOTE_BLOCK_IDS_TO_STATES; private static final Int2ObjectMap<String> COLORS_BY_IDS; static final Map<String, Dynamic<?>> BED_IDS_TO_STATES; static final Map<String, Dynamic<?>> BANNER_IDS_TO_STATES; static { PLANT_TO_FLOWER_POT_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { map.put("minecraft:air0", FixUtil.createBlockState("minecraft:flower_pot")); map.put("minecraft:red_flower0", FixUtil.createBlockState("minecraft:potted_poppy")); map.put("minecraft:red_flower1", FixUtil.createBlockState("minecraft:potted_blue_orchid")); map.put("minecraft:red_flower2", FixUtil.createBlockState("minecraft:potted_allium")); map.put("minecraft:red_flower3", FixUtil.createBlockState("minecraft:potted_azure_bluet")); map.put("minecraft:red_flower4", FixUtil.createBlockState("minecraft:potted_red_tulip")); map.put("minecraft:red_flower5", FixUtil.createBlockState("minecraft:potted_orange_tulip")); map.put("minecraft:red_flower6", FixUtil.createBlockState("minecraft:potted_white_tulip")); map.put("minecraft:red_flower7", FixUtil.createBlockState("minecraft:potted_pink_tulip")); map.put("minecraft:red_flower8", FixUtil.createBlockState("minecraft:potted_oxeye_daisy")); map.put("minecraft:yellow_flower0", FixUtil.createBlockState("minecraft:potted_dandelion")); map.put("minecraft:sapling0", FixUtil.createBlockState("minecraft:potted_oak_sapling")); map.put("minecraft:sapling1", FixUtil.createBlockState("minecraft:potted_spruce_sapling")); map.put("minecraft:sapling2", FixUtil.createBlockState("minecraft:potted_birch_sapling")); map.put("minecraft:sapling3", FixUtil.createBlockState("minecraft:potted_jungle_sapling")); map.put("minecraft:sapling4", FixUtil.createBlockState("minecraft:potted_acacia_sapling")); map.put("minecraft:sapling5", FixUtil.createBlockState("minecraft:potted_dark_oak_sapling")); map.put("minecraft:red_mushroom0", FixUtil.createBlockState("minecraft:potted_red_mushroom")); map.put("minecraft:brown_mushroom0", FixUtil.createBlockState("minecraft:potted_brown_mushroom")); map.put("minecraft:deadbush0", FixUtil.createBlockState("minecraft:potted_dead_bush")); map.put("minecraft:tallgrass2", FixUtil.createBlockState("minecraft:potted_fern")); map.put("minecraft:cactus0", FixUtil.createBlockState("minecraft:potted_cactus")); }); SKULL_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { skull(map, 0, "skeleton", "skull"); skull(map, 1, "wither_skeleton", "skull"); skull(map, 2, "zombie", "head"); skull(map, 3, "player", "head"); skull(map, 4, "creeper", "head"); skull(map, 5, "dragon", "head"); }); DOOR_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { door(map, "oak_door"); door(map, "iron_door"); door(map, "spruce_door"); door(map, "birch_door"); door(map, "jungle_door"); door(map, "acacia_door"); door(map, "dark_oak_door"); }); NOTE_BLOCK_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { for (int i = 0; i < 26; i++) { map.put("true" + i, FixUtil.createBlockState("minecraft:note_block", Map.of("powered", "true", "note", String.valueOf(i)))); map.put("false" + i, FixUtil.createBlockState("minecraft:note_block", Map.of("powered", "false", "note", String.valueOf(i)))); }  }); COLORS_BY_IDS = (Int2ObjectMap<String>)DataFixUtils.make(new Int2ObjectOpenHashMap(), map -> { map.put(0, "white"); map.put(1, "orange"); map.put(2, "magenta"); map.put(3, "light_blue"); map.put(4, "yellow"); map.put(5, "lime"); map.put(6, "pink"); map.put(7, "gray"); map.put(8, "light_gray"); map.put(9, "cyan"); map.put(10, "purple"); map.put(11, "blue"); map.put(12, "brown"); map.put(13, "green"); map.put(14, "red"); map.put(15, "black"); }); BED_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { ObjectIterator<Int2ObjectMap.Entry<String>> objectIterator = COLORS_BY_IDS.int2ObjectEntrySet().iterator(); while (objectIterator.hasNext()) { Int2ObjectMap.Entry<String> entry = objectIterator.next(); if (!Objects.equals(entry.getValue(), "red")) bed(map, entry.getIntKey(), (String)entry.getValue());  }  }); BANNER_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { ObjectIterator<Int2ObjectMap.Entry<String>> objectIterator = COLORS_BY_IDS.int2ObjectEntrySet().iterator(); while (objectIterator.hasNext()) { Int2ObjectMap.Entry<String> entry = objectIterator.next(); if (!Objects.equals(entry.getValue(), "white")) banner(map, 15 - entry.getIntKey(), (String)entry.getValue());  }  }); field_52402.set(2); field_52402.set(3); field_52402.set(110); field_52402.set(140); field_52402.set(144); field_52402.set(25); field_52402.set(86); field_52402.set(26); field_52402.set(176); field_52402.set(177); field_52402.set(175); field_52402.set(64); field_52402.set(71); field_52402.set(193); field_52402.set(194); field_52402.set(195); field_52402.set(196); field_52402.set(197); field_52401.set(54); field_52401.set(146); field_52401.set(25); field_52401.set(26); field_52401.set(51); field_52401.set(53); field_52401.set(67); field_52401.set(108); field_52401.set(109); field_52401.set(114); field_52401.set(128); field_52401.set(134); field_52401.set(135); field_52401.set(136); field_52401.set(156); field_52401.set(163); field_52401.set(164); field_52401.set(180); field_52401.set(203); field_52401.set(55); field_52401.set(85); field_52401.set(113); field_52401.set(188); field_52401.set(189); field_52401.set(190); field_52401.set(191); field_52401.set(192); field_52401.set(93); field_52401.set(94); field_52401.set(101); field_52401.set(102); field_52401.set(160); field_52401.set(106); field_52401.set(107); field_52401.set(183); field_52401.set(184); field_52401.set(185); field_52401.set(186); field_52401.set(187); field_52401.set(132); field_52401.set(139); field_52401.set(199); } static final Dynamic<?> AIR_STATE = FixUtil.createBlockState("minecraft:air"); } private static class Section { public Dynamic<?> transform() { dynamic = this.section; if (!this.hasBlocks) return dynamic;  dynamic = dynamic.set("Palette", dynamic.createList(this.paletteData.stream())); int i = Math.max(4, DataFixUtils.ceillog2(this.seenStates.size())); WordPackedArray wordPackedArray = new WordPackedArray(i, 4096); for (int j = 0; j < this.states.length; j++) wordPackedArray.set(j, this.states[j]);  dynamic = dynamic.set("BlockStates", dynamic.createLongList(Arrays.stream(wordPackedArray.getAlignedArray()))); dynamic = dynamic.remove("Blocks"); dynamic = dynamic.remove("Data"); return dynamic.remove("Add"); }
/*      */ 
/*      */     
/*      */     private final Int2ObjectBiMap<Dynamic<?>> paletteMap;
/*      */     private final List<Dynamic<?>> paletteData;
/*      */     private final Dynamic<?> section;
/*      */     private final boolean hasBlocks;
/*      */     final Int2ObjectMap<IntList> inPlaceUpdates;
/*      */     final IntList innerPositions;
/*      */     public final int y;
/*      */     private final Set<Dynamic<?>> seenStates;
/*      */     private final int[] states;
/*      */     
/*      */     public Section(Dynamic<?> section) {
/*      */       this.paletteMap = Int2ObjectBiMap.create(32);
/*      */       this.inPlaceUpdates = (Int2ObjectMap<IntList>)new Int2ObjectLinkedOpenHashMap();
/*      */       this.innerPositions = (IntList)new IntArrayList();
/*      */       this.seenStates = Sets.newIdentityHashSet();
/*      */       this.states = new int[4096];
/*      */       this.paletteData = Lists.newArrayList();
/*      */       this.section = section;
/*      */       this.y = section.get("Y").asInt(0);
/*      */       this.hasBlocks = section.get("Blocks").result().isPresent();
/*      */     }
/*      */     
/*      */     public Dynamic<?> getBlock(int index) {
/*      */       if (index < 0 || index > 4095)
/*      */         return ChunkPalettedStorageFix.Mapping.AIR_STATE; 
/*      */       Dynamic<?> dynamic = (Dynamic)this.paletteMap.get(this.states[index]);
/*      */       return (dynamic == null) ? ChunkPalettedStorageFix.Mapping.AIR_STATE : dynamic;
/*      */     }
/*      */     
/*      */     public void setBlock(int pos, Dynamic<?> dynamic) {
/*      */       if (this.seenStates.add(dynamic))
/*      */         this.paletteData.add("%%FILTER_ME%%".equals(ChunkPalettedStorageFix.getName(dynamic)) ? ChunkPalettedStorageFix.Mapping.AIR_STATE : dynamic); 
/*      */       this.states[pos] = ChunkPalettedStorageFix.addTo(this.paletteMap, dynamic);
/*      */     }
/*      */     
/*      */     public int visit(int sidesToUpgrade) {
/*      */       if (!this.hasBlocks)
/*      */         return sidesToUpgrade; 
/*      */       ByteBuffer byteBuffer = this.section.get("Blocks").asByteBufferOpt().result().get();
/*      */       ChunkPalettedStorageFix.ChunkNibbleArray chunkNibbleArray = this.section.get("Data").asByteBufferOpt().map(byteBuffer -> new ChunkPalettedStorageFix.ChunkNibbleArray(DataFixUtils.toArray(byteBuffer))).result().orElseGet(ChunkNibbleArray::new);
/*      */       ChunkPalettedStorageFix.ChunkNibbleArray chunkNibbleArray2 = this.section.get("Add").asByteBufferOpt().map(byteBuffer -> new ChunkPalettedStorageFix.ChunkNibbleArray(DataFixUtils.toArray(byteBuffer))).result().orElseGet(ChunkNibbleArray::new);
/*      */       this.seenStates.add(ChunkPalettedStorageFix.Mapping.AIR_STATE);
/*      */       ChunkPalettedStorageFix.addTo(this.paletteMap, ChunkPalettedStorageFix.Mapping.AIR_STATE);
/*      */       this.paletteData.add(ChunkPalettedStorageFix.Mapping.AIR_STATE);
/*      */       for (int i = 0; i < 4096; i++) {
/*      */         int j = i & 0xF;
/*      */         int k = i >> 8 & 0xF;
/*      */         int l = i >> 4 & 0xF;
/*      */         int m = chunkNibbleArray2.get(j, k, l) << 12 | (byteBuffer.get(i) & 0xFF) << 4 | chunkNibbleArray.get(j, k, l);
/*      */         if (ChunkPalettedStorageFix.Mapping.field_52402.get(m >> 4))
/*      */           addInPlaceUpdate(m >> 4, i); 
/*      */         if (ChunkPalettedStorageFix.Mapping.field_52401.get(m >> 4)) {
/*      */           int n = ChunkPalettedStorageFix.getSideToUpgradeFlag((j == 0), (j == 15), (l == 0), (l == 15));
/*      */           if (n == 0) {
/*      */             this.innerPositions.add(i);
/*      */           } else {
/*      */             sidesToUpgrade |= n;
/*      */           } 
/*      */         } 
/*      */         setBlock(i, BlockStateFlattening.lookupState(m));
/*      */       } 
/*      */       return sidesToUpgrade;
/*      */     }
/*      */     
/*      */     private void addInPlaceUpdate(int section, int index) {
/*      */       IntArrayList intArrayList;
/*      */       IntList intList = (IntList)this.inPlaceUpdates.get(section);
/*      */       if (intList == null) {
/*      */         intArrayList = new IntArrayList();
/*      */         this.inPlaceUpdates.put(section, intArrayList);
/*      */       } 
/*      */       intArrayList.add(index);
/*      */     } }
/*      */ 
/*      */   
/*      */   public enum Axis {
/*      */     X, Y, Z;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkPalettedStorageFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */