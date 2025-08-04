/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.types.templates.List;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ProtoChunkTickListFix
/*     */   extends DataFix {
/*     */   private static final int CHUNK_EDGE_LENGTH = 16;
/*     */   private static final ImmutableSet<String> ALWAYS_WATERLOGGED_BLOCK_IDS = ImmutableSet.of("minecraft:bubble_column", "minecraft:kelp", "minecraft:kelp_plant", "minecraft:seagrass", "minecraft:tall_seagrass");
/*     */   
/*     */   public ProtoChunkTickListFix(Schema outputSchema) {
/*  36 */     super(outputSchema, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  41 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/*  42 */     OpticFinder<?> opticFinder = type.findField("Level");
/*  43 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("Sections");
/*  44 */     OpticFinder<?> opticFinder3 = ((List.ListType)opticFinder2.type()).getElement().finder();
/*  45 */     OpticFinder<?> opticFinder4 = opticFinder3.type().findField("block_states");
/*  46 */     OpticFinder<?> opticFinder5 = opticFinder3.type().findField("biomes");
/*  47 */     OpticFinder<?> opticFinder6 = opticFinder4.type().findField("palette");
/*  48 */     OpticFinder<?> opticFinder7 = opticFinder.type().findField("TileTicks");
/*     */ 
/*     */ 
/*     */     
/*  52 */     return fixTypeEverywhereTyped("ChunkProtoTickListFix", type, chunkTyped -> chunkTyped.updateTyped(opticFinder, ()));
/*     */   }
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
/*     */   private Dynamic<?> fixToBeTicked(Dynamic<?> levelDynamic, Int2ObjectMap<Supplier<PalettedSection>> palettedSectionsByY, byte sectionY, int localX, int localZ, String key, Function<Dynamic<?>, String> blockIdGetter) {
/* 133 */     Stream<Dynamic<?>> stream = Stream.empty();
/* 134 */     List<? extends Dynamic<?>> list = levelDynamic.get(key).asList(Function.identity());
/*     */     
/* 136 */     for (int i = 0; i < list.size(); i++) {
/* 137 */       int j = i + sectionY;
/* 138 */       Supplier<PalettedSection> supplier = (Supplier<PalettedSection>)palettedSectionsByY.get(j);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 143 */       Stream<? extends Dynamic<?>> stream2 = ((Dynamic)list.get(i)).asStream().mapToInt(posDynamic -> posDynamic.asShort((short)-1)).filter(packedLocalPos -> (packedLocalPos > 0)).mapToObj(packedLocalPos -> createTileTickObject(dynamic, supplier, i, j, k, packedLocalPos, function));
/* 144 */       stream = Stream.concat(stream, stream2);
/*     */     } 
/*     */     
/* 147 */     return levelDynamic.createList(stream);
/*     */   }
/*     */   
/*     */   private static String getBlockIdToBeTicked(@Nullable Dynamic<?> blockStateDynamic) {
/* 151 */     return (blockStateDynamic != null) ? blockStateDynamic.get("Name").asString("minecraft:air") : "minecraft:air";
/*     */   }
/*     */   
/*     */   private static String getFluidBlockIdToBeTicked(@Nullable Dynamic<?> blockStateDynamic) {
/* 155 */     if (blockStateDynamic == null) {
/* 156 */       return "minecraft:empty";
/*     */     }
/* 158 */     String string = blockStateDynamic.get("Name").asString("");
/* 159 */     if ("minecraft:water".equals(string))
/* 160 */       return (blockStateDynamic.get("Properties").get("level").asInt(0) == 0) ? "minecraft:water" : "minecraft:flowing_water"; 
/* 161 */     if ("minecraft:lava".equals(string)) {
/* 162 */       return (blockStateDynamic.get("Properties").get("level").asInt(0) == 0) ? "minecraft:lava" : "minecraft:flowing_lava";
/*     */     }
/* 164 */     if (ALWAYS_WATERLOGGED_BLOCK_IDS.contains(string) || blockStateDynamic.get("Properties").get("waterlogged").asBoolean(false))
/*     */     {
/* 166 */       return "minecraft:water";
/*     */     }
/*     */     return "minecraft:empty";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Dynamic<?> createTileTickObject(Dynamic<?> levelDynamic, @Nullable Supplier<PalettedSection> sectionSupplier, int sectionX, int sectionY, int sectionZ, int packedLocalPos, Function<Dynamic<?>, String> blockIdGetter) {
/* 180 */     int i = packedLocalPos & 0xF;
/* 181 */     int j = packedLocalPos >>> 4 & 0xF;
/* 182 */     int k = packedLocalPos >>> 8 & 0xF;
/* 183 */     String string = blockIdGetter.apply((sectionSupplier != null) ? ((PalettedSection)sectionSupplier.get()).get(i, j, k) : null);
/* 184 */     return levelDynamic.createMap((Map)ImmutableMap.builder()
/*     */         
/* 186 */         .put(levelDynamic.createString("i"), levelDynamic.createString(string))
/* 187 */         .put(levelDynamic.createString("x"), levelDynamic.createInt(sectionX * 16 + i))
/* 188 */         .put(levelDynamic.createString("y"), levelDynamic.createInt(sectionY * 16 + j))
/* 189 */         .put(levelDynamic.createString("z"), levelDynamic.createInt(sectionZ * 16 + k))
/* 190 */         .put(levelDynamic.createString("t"), levelDynamic.createInt(0))
/* 191 */         .put(levelDynamic.createString("p"), levelDynamic.createInt(0))
/* 192 */         .build());
/*     */   }
/*     */   
/*     */   public static final class PalettedSection
/*     */   {
/*     */     private static final long MIN_UNIT_SIZE = 4L;
/*     */     private final List<? extends Dynamic<?>> palette;
/*     */     private final long[] data;
/*     */     private final int unitSize;
/*     */     private final long unitMask;
/*     */     private final int unitsPerLong;
/*     */     
/*     */     public PalettedSection(List<? extends Dynamic<?>> palette, long[] data) {
/* 205 */       this.palette = palette;
/* 206 */       this.data = data;
/* 207 */       this.unitSize = Math.max(4, ChunkHeightAndBiomeFix.ceilLog2(palette.size()));
/* 208 */       this.unitMask = (1L << this.unitSize) - 1L;
/* 209 */       this.unitsPerLong = (char)(64 / this.unitSize);
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Dynamic<?> get(int localX, int localY, int localZ) {
/* 214 */       int i = this.palette.size();
/* 215 */       if (i < 1)
/* 216 */         return null; 
/* 217 */       if (i == 1) {
/* 218 */         return this.palette.get(0);
/*     */       }
/* 220 */       int j = packLocalPos(localX, localY, localZ);
/* 221 */       int k = j / this.unitsPerLong;
/* 222 */       if (k < 0 || k >= this.data.length)
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 228 */         return null; } 
/*     */       long l = this.data[k];
/*     */       int m = (j - k * this.unitsPerLong) * this.unitSize;
/*     */       int n = (int)(l >> m & this.unitMask);
/*     */       return (n < 0 || n >= i) ? null : this.palette.get(n);
/*     */     } private int packLocalPos(int localX, int localY, int localZ) {
/* 234 */       return (localY << 4 | localZ) << 4 | localX;
/*     */     }
/*     */     
/*     */     public List<? extends Dynamic<?>> getPalette() {
/* 238 */       return this.palette;
/*     */     }
/*     */     
/*     */     public long[] getData() {
/* 242 */       return this.data;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ProtoChunkTickListFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */