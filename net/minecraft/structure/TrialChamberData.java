/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.pool.StructurePoolElement;
/*     */ import net.minecraft.structure.pool.StructurePools;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasBinding;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasBindings;
/*     */ import net.minecraft.structure.processor.StructureProcessorList;
/*     */ import net.minecraft.structure.processor.StructureProcessorLists;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TrialChamberData
/*     */ {
/*     */   public static final RegistryKey<StructurePool> CHAMBER_END_POOL_KEY = StructurePools.ofVanilla("trial_chambers/chamber/end");
/*     */   public static final RegistryKey<StructurePool> HALLWAY_FALLBACK_POOL_KEY = StructurePools.ofVanilla("trial_chambers/hallway/fallback");
/*     */   public static final List<StructurePoolAliasBinding> ALIAS_BINDINGS = (List<StructurePoolAliasBinding>)ImmutableList.builder().add(StructurePoolAliasBinding.randomGroup(Pool.builder().add(List.of(StructurePoolAliasBinding.direct(spawner("contents/ranged"), spawner("ranged/skeleton")), StructurePoolAliasBinding.direct(spawner("contents/slow_ranged"), spawner("slow_ranged/skeleton")))).add(List.of(StructurePoolAliasBinding.direct(spawner("contents/ranged"), spawner("ranged/stray")), StructurePoolAliasBinding.direct(spawner("contents/slow_ranged"), spawner("slow_ranged/stray")))).add(List.of(StructurePoolAliasBinding.direct(spawner("contents/ranged"), spawner("ranged/poison_skeleton")), StructurePoolAliasBinding.direct(spawner("contents/slow_ranged"), spawner("slow_ranged/poison_skeleton")))).build())).add(StructurePoolAliasBinding.random(spawner("contents/melee"), Pool.builder().add(spawner("melee/zombie")).add(spawner("melee/husk")).add(spawner("melee/spider")).build())).add(StructurePoolAliasBinding.random(spawner("contents/small_melee"), Pool.builder().add(spawner("small_melee/slime")).add(spawner("small_melee/cave_spider")).add(spawner("small_melee/silverfish")).add(spawner("small_melee/baby_zombie")).build())).build();
/*     */   
/*     */   public static String spawner(String path) {
/*  67 */     return "trial_chambers/spawner/" + path;
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  71 */     RegistryEntryLookup<StructurePool> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  72 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructurePools.EMPTY);
/*  73 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(HALLWAY_FALLBACK_POOL_KEY);
/*  74 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  75 */     RegistryEntry.Reference reference3 = registryEntryLookup2.getOrThrow(StructureProcessorLists.TRIAL_CHAMBERS_COPPER_BULB_DEGRADATION);
/*  76 */     poolRegisterable.register(CHAMBER_END_POOL_KEY, new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/*  80 */           List.of(
/*  81 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/end_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  82 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/end_2", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     StructurePools.register(poolRegisterable, "trial_chambers/chamber/entrance_cap", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  92 */           List.of(Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/entrance_cap", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  96 */     StructurePools.register(poolRegisterable, "trial_chambers/chambers/end", new StructurePool((RegistryEntry)reference2, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 101 */           List.of(
/* 102 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/chamber_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 103 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/assembly", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 104 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/eruption", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 105 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/slanted", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     StructurePools.register(poolRegisterable, "trial_chambers/corridor", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 115 */           List.of(
/* 116 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/second_plate"), Integer.valueOf(1)), 
/* 117 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/intersection/intersection_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 118 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/intersection/intersection_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 119 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/intersection/intersection_3", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 120 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/first_plate"), Integer.valueOf(1)), 
/* 121 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/atrium_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 122 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/entrance_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 123 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/entrance_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 124 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/entrance_3", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 129 */     StructurePools.register(poolRegisterable, "trial_chambers/chamber/addon", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 134 */           List.of(
/* 135 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/full_stacked_walkway"), Integer.valueOf(1)), 
/* 136 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/full_stacked_walkway_2"), Integer.valueOf(1)), 
/* 137 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/full_corner_column"), Integer.valueOf(1)), 
/* 138 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/grate_bridge"), Integer.valueOf(1)), 
/* 139 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/hanging_platform"), Integer.valueOf(1)), 
/* 140 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/short_grate_platform"), Integer.valueOf(1)), 
/* 141 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/short_platform"), Integer.valueOf(1)), 
/* 142 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/lower_staircase_down"), Integer.valueOf(1)), 
/* 143 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/walkway_with_bridge_1"), Integer.valueOf(1)), 
/* 144 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/addon/c1_breeze"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     StructurePools.register(poolRegisterable, "trial_chambers/chamber/assembly", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 154 */           List.of(new Pair[] { 
/* 155 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/full_column"), Integer.valueOf(2)), 
/* 156 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/cover_1"), Integer.valueOf(2)), 
/* 157 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/cover_2"), Integer.valueOf(2)), 
/* 158 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/cover_3"), Integer.valueOf(2)), 
/* 159 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/cover_4"), Integer.valueOf(2)), 
/* 160 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/cover_5"), Integer.valueOf(2)), 
/* 161 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/cover_6"), Integer.valueOf(2)), 
/* 162 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/cover_7"), Integer.valueOf(5)), 
/* 163 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/platform_1"), Integer.valueOf(2)), 
/* 164 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/spawner_1"), Integer.valueOf(1)), 
/* 165 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/hanging_1"), Integer.valueOf(2)), 
/* 166 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/hanging_2"), Integer.valueOf(1)), 
/* 167 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/hanging_3"), Integer.valueOf(2)), 
/* 168 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/hanging_4"), Integer.valueOf(2)), 
/* 169 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/hanging_5"), Integer.valueOf(4)), 
/* 170 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/left_staircase_1"), Integer.valueOf(1)), 
/* 171 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/left_staircase_2"), Integer.valueOf(1)), 
/* 172 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/left_staircase_3"), Integer.valueOf(1)), 
/* 173 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/right_staircase_1"), Integer.valueOf(1)), 
/* 174 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/right_staircase_2"), Integer.valueOf(1)), 
/* 175 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/assembly/right_staircase_3"), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     StructurePools.register(poolRegisterable, "trial_chambers/chamber/eruption", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 185 */           List.of(
/* 186 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/center_1"), Integer.valueOf(1)), 
/* 187 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/breeze_slice_1"), Integer.valueOf(1)), 
/* 188 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/slice_1"), Integer.valueOf(1)), 
/* 189 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/slice_2"), Integer.valueOf(1)), 
/* 190 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/slice_3"), Integer.valueOf(1)), 
/* 191 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/quadrant_1"), Integer.valueOf(1)), 
/* 192 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/quadrant_2"), Integer.valueOf(1)), 
/* 193 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/quadrant_3"), Integer.valueOf(1)), 
/* 194 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/quadrant_4"), Integer.valueOf(1)), 
/* 195 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/eruption/quadrant_5"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 200 */     StructurePools.register(poolRegisterable, "trial_chambers/chamber/slanted", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 205 */           List.of(new Pair[] { 
/* 206 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/center"), Integer.valueOf(1)), 
/* 207 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/hallway_1"), Integer.valueOf(1)), 
/* 208 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/hallway_2"), Integer.valueOf(1)), 
/* 209 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/hallway_3"), Integer.valueOf(1)), 
/* 210 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_1"), Integer.valueOf(1)), 
/* 211 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_2"), Integer.valueOf(1)), 
/* 212 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_3"), Integer.valueOf(1)), 
/* 213 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_4"), Integer.valueOf(1)), 
/* 214 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/ramp_1"), Integer.valueOf(1)), 
/* 215 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/ramp_2"), Integer.valueOf(1)), 
/* 216 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/ramp_3"), Integer.valueOf(1)), 
/* 217 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/ramp_4"), Integer.valueOf(1)), 
/* 218 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/ominous_upper_arm_1"), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 223 */     StructurePools.register(poolRegisterable, "trial_chambers/chamber/pedestal", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 228 */           List.of(new Pair[] { 
/* 229 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/center_1"), Integer.valueOf(1)), 
/* 230 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/slice_1"), Integer.valueOf(1)), 
/* 231 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/slice_2"), Integer.valueOf(3)), 
/* 232 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/slice_3"), Integer.valueOf(3)), 
/* 233 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/slice_4"), Integer.valueOf(3)), 
/* 234 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/slice_5"), Integer.valueOf(3)), 
/* 235 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/ominous_slice_1"), Integer.valueOf(1)), 
/* 236 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/quadrant_1"), Integer.valueOf(1)), 
/* 237 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/quadrant_2"), Integer.valueOf(1)), 
/* 238 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/pedestal/quadrant_3"), Integer.valueOf(1)), 
/* 239 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_1"), Integer.valueOf(1)), 
/* 240 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_2"), Integer.valueOf(1)), 
/* 241 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_3"), Integer.valueOf(1)), 
/* 242 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/chamber/slanted/quadrant_4"), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 247 */     StructurePools.register(poolRegisterable, "trial_chambers/corridor/slices", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 252 */           List.of(
/* 253 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 254 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_2", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 255 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_3", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 256 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_4", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 257 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_5", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 258 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_6", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 259 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_7", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 260 */             Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/corridor/straight_8", (RegistryEntry)reference3), Integer.valueOf(2))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 265 */     poolRegisterable.register(HALLWAY_FALLBACK_POOL_KEY, new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/* 269 */           List.of(
/* 270 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/hallway/rubble"), Integer.valueOf(1)), 
/* 271 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/hallway/rubble_chamber"), Integer.valueOf(1)), 
/* 272 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/hallway/rubble_thin"), Integer.valueOf(1)), 
/* 273 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/hallway/rubble_chamber_thin"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 278 */     StructurePools.register(poolRegisterable, "trial_chambers/hallway", new StructurePool((RegistryEntry)reference2, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 283 */           List.of(new Pair[] { 
/* 284 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/hallway/corridor_connector_1"), Integer.valueOf(1)), 
/* 285 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/upper_hallway_connector", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 286 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/lower_hallway_connector", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 287 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/hallway/rubble"), Integer.valueOf(1)), 
/* 288 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/chamber_1", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 289 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/chamber_2", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 290 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/chamber_4", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 291 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/chamber_8", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 292 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/assembly", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 293 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/eruption", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 294 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/slanted", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 295 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/chamber/pedestal", (RegistryEntry)reference3), Integer.valueOf(150)), 
/* 296 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/rubble_chamber", (RegistryEntry)reference3), Integer.valueOf(10)), 
/* 297 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/rubble_chamber_thin", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 298 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/cache_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 299 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/left_corner", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 300 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/right_corner", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 301 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/corner_staircase", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 302 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/corner_staircase_down", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 303 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/long_straight_staircase", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 304 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/long_straight_staircase_down", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 305 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/straight", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 306 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/straight_staircase", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 307 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/straight_staircase_down", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 308 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/trapped_staircase", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 309 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/encounter_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 310 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/encounter_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 311 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/encounter_3", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 312 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/encounter_4", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 313 */               Pair.of(StructurePoolElement.ofProcessedSingle("trial_chambers/hallway/encounter_5", (RegistryEntry)reference3), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 318 */     StructurePools.register(poolRegisterable, "trial_chambers/corridors/addon/lower", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 323 */           List.of(
/* 324 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(8)), 
/* 325 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/staircase"), Integer.valueOf(1)), 
/* 326 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/wall"), Integer.valueOf(1)), 
/* 327 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/ladder_to_middle"), Integer.valueOf(1)), 
/* 328 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/arrow_dispenser"), Integer.valueOf(1)), 
/* 329 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/bridge_lower"), Integer.valueOf(2))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 334 */     StructurePools.register(poolRegisterable, "trial_chambers/corridors/addon/middle", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 339 */           List.of(
/* 340 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(8)), 
/* 341 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/open_walkway"), Integer.valueOf(2)), 
/* 342 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/walled_walkway"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 347 */     StructurePools.register(poolRegisterable, "trial_chambers/corridors/addon/middle_upper", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 352 */           List.of(
/* 353 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(6)), 
/* 354 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/open_walkway_upper"), Integer.valueOf(2)), 
/* 355 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/chandelier_upper"), Integer.valueOf(1)), 
/* 356 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/decoration_upper"), Integer.valueOf(1)), 
/* 357 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/head_upper"), Integer.valueOf(1)), 
/* 358 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/reward_upper"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 363 */     StructurePools.register(poolRegisterable, "trial_chambers/atrium", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 368 */           List.of(
/* 369 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/atrium/bogged_relief"), Integer.valueOf(1)), 
/* 370 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/atrium/breeze_relief"), Integer.valueOf(1)), 
/* 371 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/atrium/spiral_relief"), Integer.valueOf(1)), 
/* 372 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/atrium/spider_relief"), Integer.valueOf(1)), 
/* 373 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/atrium/grand_staircase_1"), Integer.valueOf(1)), 
/* 374 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/atrium/grand_staircase_2"), Integer.valueOf(1)), 
/* 375 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/atrium/grand_staircase_3"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 380 */     StructurePools.register(poolRegisterable, "trial_chambers/decor", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 385 */           List.of(new Pair[] { 
/* 386 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(22)), 
/* 387 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/empty_pot"), Integer.valueOf(2)), 
/* 388 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/dead_bush_pot"), Integer.valueOf(2)), 
/* 389 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/undecorated_pot"), Integer.valueOf(10)), 
/* 390 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/flow_pot"), Integer.valueOf(1)), 
/* 391 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/guster_pot"), Integer.valueOf(1)), 
/* 392 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/scrape_pot"), Integer.valueOf(1)), 
/* 393 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/candle_1"), Integer.valueOf(1)), 
/* 394 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/candle_2"), Integer.valueOf(1)), 
/* 395 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/candle_3"), Integer.valueOf(1)), 
/* 396 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/candle_4"), Integer.valueOf(1)), 
/* 397 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/barrel"), Integer.valueOf(2)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 402 */     StructurePools.register(poolRegisterable, "trial_chambers/decor/disposal", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */           
/* 405 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/disposal"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 407 */     StructurePools.register(poolRegisterable, "trial_chambers/decor/bed", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 412 */           List.of(new Pair[] { 
/* 413 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/white_bed"), Integer.valueOf(3)), 
/* 414 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/light_gray_bed"), Integer.valueOf(3)), 
/* 415 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/gray_bed"), Integer.valueOf(3)), 
/* 416 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/black_bed"), Integer.valueOf(3)), 
/* 417 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/brown_bed"), Integer.valueOf(3)), 
/* 418 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/red_bed"), Integer.valueOf(3)), 
/* 419 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/orange_bed"), Integer.valueOf(3)), 
/* 420 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/yellow_bed"), Integer.valueOf(3)), 
/* 421 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/lime_bed"), Integer.valueOf(3)), 
/* 422 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/green_bed"), Integer.valueOf(3)), 
/* 423 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/cyan_bed"), Integer.valueOf(3)), 
/* 424 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/light_blue_bed"), Integer.valueOf(3)), 
/* 425 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/blue_bed"), Integer.valueOf(3)), 
/* 426 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/purple_bed"), Integer.valueOf(3)), 
/* 427 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/magenta_bed"), Integer.valueOf(3)), 
/* 428 */               Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/pink_bed"), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 433 */     StructurePools.register(poolRegisterable, "trial_chambers/entrance", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 438 */           List.of(
/* 439 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/display_1"), Integer.valueOf(1)), 
/* 440 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/display_2"), Integer.valueOf(1)), 
/* 441 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/corridor/addon/display_3"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 446 */     StructurePools.register(poolRegisterable, "trial_chambers/decor/chamber", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 451 */           List.of(Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(4)), Pair.of(StructurePoolElement.ofSingle("trial_chambers/decor/undecorated_pot"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/* 455 */     StructurePools.register(poolRegisterable, "trial_chambers/reward/all", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */           
/* 458 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/reward/vault"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 460 */     StructurePools.register(poolRegisterable, "trial_chambers/reward/ominous_vault", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */           
/* 463 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/reward/ominous_vault"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 465 */     StructurePools.register(poolRegisterable, "trial_chambers/reward/contents/default", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */           
/* 468 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/reward/vault"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 470 */     StructurePools.register(poolRegisterable, "trial_chambers/chests/supply", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/* 474 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/chests/connectors/supply"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 477 */     StructurePools.register(poolRegisterable, "trial_chambers/chests/contents/supply", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */           
/* 480 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/chests/supply"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 482 */     StructurePools.register(poolRegisterable, "trial_chambers/spawner/ranged", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/* 486 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/ranged"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 489 */     StructurePools.register(poolRegisterable, "trial_chambers/spawner/slow_ranged", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/* 493 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/slow_ranged"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 496 */     StructurePools.register(poolRegisterable, "trial_chambers/spawner/melee", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/* 500 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/melee"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 503 */     StructurePools.register(poolRegisterable, "trial_chambers/spawner/small_melee", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/* 507 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/small_melee"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 510 */     StructurePools.register(poolRegisterable, "trial_chambers/spawner/breeze", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/* 514 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/breeze"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 517 */     StructurePools.register(poolRegisterable, "trial_chambers/spawner/all", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 522 */           List.of(
/* 523 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/ranged"), Integer.valueOf(1)), 
/* 524 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/melee"), Integer.valueOf(1)), 
/* 525 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/connectors/small_melee"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 530 */     StructurePools.register(poolRegisterable, "trial_chambers/spawner/contents/breeze", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */           
/* 533 */           List.of(Pair.of(StructurePoolElement.ofSingle("trial_chambers/spawner/breeze/breeze"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 535 */     StructurePools.register(poolRegisterable, "trial_chambers/dispensers/chamber", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 540 */           List.of(
/* 541 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(1)), 
/* 542 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/dispensers/chamber"), Integer.valueOf(1)), 
/* 543 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/dispensers/wall_dispenser"), Integer.valueOf(1)), 
/* 544 */             Pair.of(StructurePoolElement.ofSingle("trial_chambers/dispensers/floor_dispenser"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 549 */     StructurePoolAliasBindings.registerPools(poolRegisterable, (RegistryEntry)reference1, ALIAS_BINDINGS);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\TrialChamberData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */