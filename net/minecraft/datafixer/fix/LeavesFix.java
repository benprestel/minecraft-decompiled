/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Lists;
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
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntIterator;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.util.math.WordPackedArray;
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
/*     */ public class LeavesFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final int field_29886 = 128;
/*     */   private static final int field_29887 = 64;
/*     */   private static final int field_29888 = 32;
/*     */   private static final int field_29889 = 16;
/*     */   private static final int field_29890 = 8;
/*     */   private static final int field_29891 = 4;
/*     */   private static final int field_29892 = 2;
/*     */   private static final int field_29893 = 1;
/*     */   private static final int[][] AXIAL_OFFSETS = new int[][] { { -1, 0, 0 }, { 1, 0, 0 }, { 0, -1, 0 }, { 0, 1, 0 }, { 0, 0, -1 }, { 0, 0, 1 } };
/*     */   private static final int field_29894 = 7;
/*     */   private static final int field_29895 = 12;
/*     */   private static final int field_29896 = 4096;
/*     */   static final Object2IntMap<String> LEAVES_MAP;
/*     */   static final Set<String> LOGS_MAP = (Set<String>)ImmutableSet.of("minecraft:acacia_bark", "minecraft:birch_bark", "minecraft:dark_oak_bark", "minecraft:jungle_bark", "minecraft:oak_bark", "minecraft:spruce_bark", (Object[])new String[] { 
/*     */         "minecraft:acacia_log", "minecraft:birch_log", "minecraft:dark_oak_log", "minecraft:jungle_log", "minecraft:oak_log", "minecraft:spruce_log", "minecraft:stripped_acacia_log", "minecraft:stripped_birch_log", "minecraft:stripped_dark_oak_log", "minecraft:stripped_jungle_log", 
/*     */         "minecraft:stripped_oak_log", "minecraft:stripped_spruce_log" });
/*     */   
/*     */   public LeavesFix(Schema schema, boolean bl) {
/*  80 */     super(schema, bl);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  85 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/*  86 */     OpticFinder<?> opticFinder = type.findField("Level");
/*  87 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("Sections");
/*  88 */     Type<?> type2 = opticFinder2.type();
/*  89 */     if (!(type2 instanceof List.ListType)) {
/*  90 */       throw new IllegalStateException("Expecting sections to be a list.");
/*     */     }
/*  92 */     Type<?> type3 = ((List.ListType)type2).getElement();
/*  93 */     OpticFinder<?> opticFinder3 = DSL.typeFinder(type3);
/*     */ 
/*     */ 
/*     */     
/*  97 */     return fixTypeEverywhereTyped("Leaves fix", type, chunkTyped -> chunkTyped.updateTyped(opticFinder, ()));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int packLocalPos(int localX, int localY, int localZ) {
/* 188 */     return localY << 8 | localZ << 4 | localX;
/*     */   }
/*     */   
/*     */   private int getX(int packedLocalPos) {
/* 192 */     return packedLocalPos & 0xF;
/*     */   }
/*     */   
/*     */   private int getY(int packedLocalPos) {
/* 196 */     return packedLocalPos >> 8 & 0xFF;
/*     */   } static { LEAVES_MAP = (Object2IntMap<String>)DataFixUtils.make(new Object2IntOpenHashMap(), map -> {
/*     */           map.put("minecraft:acacia_leaves", 0); map.put("minecraft:birch_leaves", 1); map.put("minecraft:dark_oak_leaves", 2); map.put("minecraft:jungle_leaves", 3); map.put("minecraft:oak_leaves", 4);
/*     */           map.put("minecraft:spruce_leaves", 5);
/* 200 */         }); } private int getZ(int packedLocalPos) { return packedLocalPos >> 4 & 0xF; }
/*     */   public static final class LeavesLogFixer extends ListFixer {
/*     */     private static final String PERSISTENT = "persistent";
/*     */     private static final String DECAYABLE = "decayable";
/* 204 */     private static final String DISTANCE = "distance"; @Nullable private IntSet leafIndices; @Nullable private IntSet logIndices; @Nullable private Int2IntMap leafStates; public LeavesLogFixer(Typed<?> typed, Schema schema) { super(typed, schema); } protected boolean computeIsFixed() { this.leafIndices = (IntSet)new IntOpenHashSet(); this.logIndices = (IntSet)new IntOpenHashSet(); this.leafStates = (Int2IntMap)new Int2IntOpenHashMap(); for (int i = 0; i < this.properties.size(); i++) { Dynamic<?> dynamic = this.properties.get(i); String string = dynamic.get("Name").asString(""); if (LeavesFix.LEAVES_MAP.containsKey(string)) { boolean bl = Objects.equals(dynamic.get("Properties").get("decayable").asString(""), "false"); this.leafIndices.add(i); this.leafStates.put(computeFlags(string, bl, 7), i); this.properties.set(i, createLeafProperties(dynamic, string, bl, 7)); }  if (LeavesFix.LOGS_MAP.contains(string)) this.logIndices.add(i);  }  return (this.leafIndices.isEmpty() && this.logIndices.isEmpty()); } private Dynamic<?> createLeafProperties(Dynamic<?> tag, String name, boolean persistent, int distance) { Dynamic<?> dynamic = tag.emptyMap(); dynamic = dynamic.set("persistent", dynamic.createString(persistent ? "true" : "false")); dynamic = dynamic.set("distance", dynamic.createString(Integer.toString(distance))); dynamic2 = tag.emptyMap(); dynamic2 = dynamic2.set("Properties", dynamic); return dynamic2.set("Name", dynamic2.createString(name)); } public boolean isLog(int index) { return this.logIndices.contains(index); } public boolean isLeaf(int index) { return this.leafIndices.contains(index); } int getDistanceToLog(int index) { return isLog(index) ? 0 : Integer.parseInt(((Dynamic)this.properties.get(index)).get("Properties").get("distance").asString("")); } void computeLeafStates(int packedLocalPos, int propertyIndex, int distance) { Dynamic<?> dynamic = this.properties.get(propertyIndex); String string = dynamic.get("Name").asString(""); boolean bl = Objects.equals(dynamic.get("Properties").get("persistent").asString(""), "true"); int i = computeFlags(string, bl, distance); if (!this.leafStates.containsKey(i)) { int k = this.properties.size(); this.leafIndices.add(k); this.leafStates.put(i, k); this.properties.add(createLeafProperties(dynamic, string, bl, distance)); }  int j = this.leafStates.get(i); if (1 << this.blockStateMap.getUnitSize() <= j) { WordPackedArray wordPackedArray = new WordPackedArray(this.blockStateMap.getUnitSize() + 1, 4096); for (int k = 0; k < 4096; k++) wordPackedArray.set(k, this.blockStateMap.get(k));  this.blockStateMap = wordPackedArray; }  this.blockStateMap.set(packedLocalPos, j); } } public static int getBoundaryClassBit(boolean westernmost, boolean easternmost, boolean northernmost, boolean southernmost) { int i = 0;
/* 205 */     if (northernmost) {
/* 206 */       if (easternmost) {
/* 207 */         i |= 0x2;
/* 208 */       } else if (westernmost) {
/* 209 */         i |= 0x80;
/*     */       } else {
/* 211 */         i |= 0x1;
/*     */       } 
/* 213 */     } else if (southernmost) {
/* 214 */       if (westernmost) {
/* 215 */         i |= 0x20;
/* 216 */       } else if (easternmost) {
/* 217 */         i |= 0x8;
/*     */       } else {
/* 219 */         i |= 0x10;
/*     */       } 
/* 221 */     } else if (easternmost) {
/* 222 */       i |= 0x4;
/* 223 */     } else if (westernmost) {
/* 224 */       i |= 0x40;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 379 */     return i; } public static abstract class ListFixer { int getY() { return this.y; }
/*     */ 
/*     */     
/*     */     protected static final String BLOCK_STATES_KEY = "BlockStates";
/*     */     protected static final String NAME_KEY = "Name";
/*     */     protected static final String PROPERTIES_KEY = "Properties";
/*     */     private final Type<Pair<String, Dynamic<?>>> blockStateType;
/*     */     protected final OpticFinder<List<Pair<String, Dynamic<?>>>> paletteFinder;
/*     */     protected final List<Dynamic<?>> properties;
/*     */     protected final int y;
/*     */     @Nullable
/*     */     protected WordPackedArray blockStateMap;
/*     */     
/*     */     public ListFixer(Typed<?> sectionTyped, Schema inputSchema) {
/*     */       this.blockStateType = DSL.named(TypeReferences.BLOCK_STATE.typeName(), DSL.remainderType());
/*     */       this.paletteFinder = DSL.fieldFinder("Palette", (Type)DSL.list(this.blockStateType));
/*     */       if (!Objects.equals(inputSchema.getType(TypeReferences.BLOCK_STATE), this.blockStateType))
/*     */         throw new IllegalStateException("Block state type is not what was expected."); 
/*     */       Optional<List<Pair<String, Dynamic<?>>>> optional = sectionTyped.getOptional(this.paletteFinder);
/*     */       this.properties = (List<Dynamic<?>>)optional.map(palettes -> (List)palettes.stream().map(Pair::getSecond).collect(Collectors.toList())).orElse(ImmutableList.of());
/*     */       Dynamic<?> dynamic = (Dynamic)sectionTyped.get(DSL.remainderFinder());
/*     */       this.y = dynamic.get("Y").asInt(0);
/*     */       computeFixableBlockStates(dynamic);
/*     */     }
/*     */     
/*     */     protected void computeFixableBlockStates(Dynamic<?> dynamic) {
/*     */       if (computeIsFixed()) {
/*     */         this.blockStateMap = null;
/*     */       } else {
/*     */         long[] ls = dynamic.get("BlockStates").asLongStream().toArray();
/*     */         int i = Math.max(4, DataFixUtils.ceillog2(this.properties.size()));
/*     */         this.blockStateMap = new WordPackedArray(i, 4096, ls);
/*     */       } 
/*     */     }
/*     */     
/*     */     public Typed<?> finalizeFix(Typed<?> typed) {
/*     */       if (isFixed())
/*     */         return typed; 
/*     */       return typed.update(DSL.remainderFinder(), remainder -> remainder.set("BlockStates", remainder.createLongList(Arrays.stream(this.blockStateMap.getAlignedArray())))).set(this.paletteFinder, this.properties.stream().map(propertiesDynamic -> Pair.of(TypeReferences.BLOCK_STATE.typeName(), propertiesDynamic)).collect(Collectors.toList()));
/*     */     }
/*     */     
/*     */     public boolean isFixed() {
/*     */       return (this.blockStateMap == null);
/*     */     }
/*     */     
/*     */     public int blockStateAt(int index) {
/*     */       return this.blockStateMap.get(index);
/*     */     }
/*     */     
/*     */     protected int computeFlags(String leafBlockName, boolean persistent, int distance) {
/*     */       return LeavesFix.LEAVES_MAP.get(leafBlockName).intValue() << 5 | (persistent ? 16 : 0) | distance;
/*     */     }
/*     */     
/*     */     protected abstract boolean computeIsFixed(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LeavesFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */