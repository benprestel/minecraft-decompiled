/*     */ package net.minecraft.world.gen.surfacebuilder;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.noise.NoiseParametersKeys;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VanillaSurfaceRules
/*     */ {
/*     */   private static final MaterialRules.MaterialRule AIR = block(Blocks.AIR);
/*     */   private static final MaterialRules.MaterialRule BEDROCK = block(Blocks.BEDROCK);
/*     */   private static final MaterialRules.MaterialRule WHITE_TERRACOTTA = block(Blocks.WHITE_TERRACOTTA);
/*     */   private static final MaterialRules.MaterialRule ORANGE_TERRACOTTA = block(Blocks.ORANGE_TERRACOTTA);
/*     */   private static final MaterialRules.MaterialRule TERRACOTTA = block(Blocks.TERRACOTTA);
/*     */   private static final MaterialRules.MaterialRule RED_SAND = block(Blocks.RED_SAND);
/*     */   private static final MaterialRules.MaterialRule RED_SANDSTONE = block(Blocks.RED_SANDSTONE);
/*     */   private static final MaterialRules.MaterialRule STONE = block(Blocks.STONE);
/*     */   private static final MaterialRules.MaterialRule DEEPSLATE = block(Blocks.DEEPSLATE);
/*     */   private static final MaterialRules.MaterialRule DIRT = block(Blocks.DIRT);
/*     */   private static final MaterialRules.MaterialRule PODZOL = block(Blocks.PODZOL);
/*     */   private static final MaterialRules.MaterialRule COARSE_DIRT = block(Blocks.COARSE_DIRT);
/*     */   private static final MaterialRules.MaterialRule MYCELIUM = block(Blocks.MYCELIUM);
/*     */   private static final MaterialRules.MaterialRule GRASS_BLOCK = block(Blocks.GRASS_BLOCK);
/*     */   private static final MaterialRules.MaterialRule CALCITE = block(Blocks.CALCITE);
/*     */   private static final MaterialRules.MaterialRule GRAVEL = block(Blocks.GRAVEL);
/*     */   private static final MaterialRules.MaterialRule SAND = block(Blocks.SAND);
/*     */   
/*     */   private static MaterialRules.MaterialRule block(Block block) {
/*  49 */     return MaterialRules.block(block.getDefaultState());
/*     */   }
/*     */   private static final MaterialRules.MaterialRule SANDSTONE = block(Blocks.SANDSTONE); private static final MaterialRules.MaterialRule PACKED_ICE = block(Blocks.PACKED_ICE); private static final MaterialRules.MaterialRule SNOW_BLOCK = block(Blocks.SNOW_BLOCK); private static final MaterialRules.MaterialRule MUD = block(Blocks.MUD); private static final MaterialRules.MaterialRule POWDER_SNOW = block(Blocks.POWDER_SNOW); private static final MaterialRules.MaterialRule ICE = block(Blocks.ICE); private static final MaterialRules.MaterialRule WATER = block(Blocks.WATER); private static final MaterialRules.MaterialRule LAVA = block(Blocks.LAVA); private static final MaterialRules.MaterialRule NETHERRACK = block(Blocks.NETHERRACK); private static final MaterialRules.MaterialRule SOUL_SAND = block(Blocks.SOUL_SAND); private static final MaterialRules.MaterialRule SOUL_SOIL = block(Blocks.SOUL_SOIL); private static final MaterialRules.MaterialRule BASALT = block(Blocks.BASALT); private static final MaterialRules.MaterialRule BLACKSTONE = block(Blocks.BLACKSTONE); private static final MaterialRules.MaterialRule WARPED_WART_BLOCK = block(Blocks.WARPED_WART_BLOCK); private static final MaterialRules.MaterialRule WARPED_NYLIUM = block(Blocks.WARPED_NYLIUM); private static final MaterialRules.MaterialRule NETHER_WART_BLOCK = block(Blocks.NETHER_WART_BLOCK); private static final MaterialRules.MaterialRule CRIMSON_NYLIUM = block(Blocks.CRIMSON_NYLIUM); private static final MaterialRules.MaterialRule END_STONE = block(Blocks.END_STONE);
/*     */   public static MaterialRules.MaterialRule createOverworldSurfaceRule() {
/*  53 */     return createDefaultRule(true, false, true);
/*     */   }
/*     */   
/*     */   public static MaterialRules.MaterialRule createDefaultRule(boolean surface, boolean bedrockRoof, boolean bedrockFloor) {
/*  57 */     MaterialRules.MaterialCondition materialCondition = MaterialRules.aboveY(YOffset.fixed(97), 2);
/*  58 */     MaterialRules.MaterialCondition materialCondition2 = MaterialRules.aboveY(YOffset.fixed(256), 0);
/*  59 */     MaterialRules.MaterialCondition materialCondition3 = MaterialRules.aboveYWithStoneDepth(YOffset.fixed(63), -1);
/*  60 */     MaterialRules.MaterialCondition materialCondition4 = MaterialRules.aboveYWithStoneDepth(YOffset.fixed(74), 1);
/*  61 */     MaterialRules.MaterialCondition materialCondition5 = MaterialRules.aboveY(YOffset.fixed(60), 0);
/*  62 */     MaterialRules.MaterialCondition materialCondition6 = MaterialRules.aboveY(YOffset.fixed(62), 0);
/*  63 */     MaterialRules.MaterialCondition materialCondition7 = MaterialRules.aboveY(YOffset.fixed(63), 0);
/*  64 */     MaterialRules.MaterialCondition materialCondition8 = MaterialRules.water(-1, 0);
/*  65 */     MaterialRules.MaterialCondition materialCondition9 = MaterialRules.water(0, 0);
/*  66 */     MaterialRules.MaterialCondition materialCondition10 = MaterialRules.waterWithStoneDepth(-6, -1);
/*  67 */     MaterialRules.MaterialCondition materialCondition11 = MaterialRules.hole();
/*  68 */     MaterialRules.MaterialCondition materialCondition12 = MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.FROZEN_OCEAN, BiomeKeys.DEEP_FROZEN_OCEAN });
/*  69 */     MaterialRules.MaterialCondition materialCondition13 = MaterialRules.steepSlope();
/*  70 */     MaterialRules.MaterialRule materialRule = MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition9, GRASS_BLOCK), DIRT });
/*  71 */     MaterialRules.MaterialRule materialRule2 = MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING, SANDSTONE), SAND });
/*  72 */     MaterialRules.MaterialRule materialRule3 = MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING, STONE), GRAVEL });
/*  73 */     MaterialRules.MaterialCondition materialCondition14 = MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WARM_OCEAN, BiomeKeys.BEACH, BiomeKeys.SNOWY_BEACH });
/*  74 */     MaterialRules.MaterialCondition materialCondition15 = MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.DESERT });
/*  75 */     MaterialRules.MaterialRule materialRule4 = MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */           
/*  78 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.STONY_PEAKS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.CALCITE, -0.0125D, 0.0125D), CALCITE), STONE
/*     */ 
/*     */ 
/*     */               
/*  82 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.STONY_SHORE }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.GRAVEL, -0.05D, 0.05D), materialRule3), STONE
/*     */               
/*  84 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WINDSWEPT_HILLS }, ), MaterialRules.condition(surfaceNoiseThreshold(1.0D), STONE)), 
/*  85 */           MaterialRules.condition(materialCondition14, materialRule2), 
/*  86 */           MaterialRules.condition(materialCondition15, materialRule2), 
/*  87 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.DRIPSTONE_CAVES }, ), STONE)
/*     */         });
/*     */     
/*  90 */     MaterialRules.MaterialRule materialRule5 = MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.POWDER_SNOW, 0.45D, 0.58D), MaterialRules.condition(materialCondition9, POWDER_SNOW));
/*     */ 
/*     */     
/*  93 */     MaterialRules.MaterialRule materialRule6 = MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.POWDER_SNOW, 0.35D, 0.6D), MaterialRules.condition(materialCondition9, POWDER_SNOW));
/*     */     
/*  95 */     MaterialRules.MaterialRule materialRule7 = MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */           
/*  98 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.FROZEN_PEAKS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*  99 */                 MaterialRules.condition(materialCondition13, PACKED_ICE), 
/* 100 */                 MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.PACKED_ICE, -0.5D, 0.2D), PACKED_ICE), 
/* 101 */                 MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.ICE, -0.0625D, 0.025D), ICE), 
/* 102 */                 MaterialRules.condition(materialCondition9, SNOW_BLOCK)
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 107 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.SNOWY_SLOPES }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition13, STONE), materialRule5, MaterialRules.condition(materialCondition9, SNOW_BLOCK)
/*     */               
/* 109 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.JAGGED_PEAKS }, ), STONE), 
/* 110 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.GROVE }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { materialRule5, DIRT })), materialRule4, 
/*     */           
/* 112 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WINDSWEPT_SAVANNA }, ), MaterialRules.condition(surfaceNoiseThreshold(1.75D), STONE)), 
/*     */ 
/*     */           
/* 115 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WINDSWEPT_GRAVELLY_HILLS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 116 */                 MaterialRules.condition(surfaceNoiseThreshold(2.0D), materialRule3), 
/* 117 */                 MaterialRules.condition(surfaceNoiseThreshold(1.0D), STONE), 
/* 118 */                 MaterialRules.condition(surfaceNoiseThreshold(-1.0D), DIRT), materialRule3
/*     */ 
/*     */ 
/*     */               
/* 122 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.MANGROVE_SWAMP }, ), MUD), DIRT
/*     */         });
/*     */     
/* 125 */     MaterialRules.MaterialRule materialRule8 = MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */           
/* 128 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.FROZEN_PEAKS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 129 */                 MaterialRules.condition(materialCondition13, PACKED_ICE), 
/* 130 */                 MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.PACKED_ICE, 0.0D, 0.2D), PACKED_ICE), 
/* 131 */                 MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.ICE, 0.0D, 0.025D), ICE), 
/* 132 */                 MaterialRules.condition(materialCondition9, SNOW_BLOCK)
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 137 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.SNOWY_SLOPES }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition13, STONE), materialRule6, MaterialRules.condition(materialCondition9, SNOW_BLOCK)
/*     */ 
/*     */ 
/*     */               
/* 141 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.JAGGED_PEAKS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition13, STONE), MaterialRules.condition(materialCondition9, SNOW_BLOCK)
/*     */               
/* 143 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.GROVE }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { materialRule6, MaterialRules.condition(materialCondition9, SNOW_BLOCK) })), materialRule4, 
/*     */ 
/*     */ 
/*     */           
/* 147 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WINDSWEPT_SAVANNA }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(surfaceNoiseThreshold(1.75D), STONE), MaterialRules.condition(surfaceNoiseThreshold(-0.5D), COARSE_DIRT)
/*     */ 
/*     */ 
/*     */               
/* 151 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WINDSWEPT_GRAVELLY_HILLS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 152 */                 MaterialRules.condition(surfaceNoiseThreshold(2.0D), materialRule3), 
/* 153 */                 MaterialRules.condition(surfaceNoiseThreshold(1.0D), STONE), 
/* 154 */                 MaterialRules.condition(surfaceNoiseThreshold(-1.0D), materialRule), materialRule3
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 160 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.OLD_GROWTH_PINE_TAIGA, BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(surfaceNoiseThreshold(1.75D), COARSE_DIRT), MaterialRules.condition(surfaceNoiseThreshold(-0.95D), PODZOL)
/*     */               
/* 162 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.ICE_SPIKES }, ), MaterialRules.condition(materialCondition9, SNOW_BLOCK)), 
/* 163 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.MANGROVE_SWAMP }, ), MUD), 
/* 164 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.MUSHROOM_FIELDS }, ), MYCELIUM), materialRule
/*     */         });
/*     */     
/* 167 */     MaterialRules.MaterialCondition materialCondition16 = MaterialRules.noiseThreshold(NoiseParametersKeys.SURFACE, -0.909D, -0.5454D);
/* 168 */     MaterialRules.MaterialCondition materialCondition17 = MaterialRules.noiseThreshold(NoiseParametersKeys.SURFACE, -0.1818D, 0.1818D);
/* 169 */     MaterialRules.MaterialCondition materialCondition18 = MaterialRules.noiseThreshold(NoiseParametersKeys.SURFACE, 0.5454D, 0.909D);
/* 170 */     MaterialRules.MaterialRule materialRule9 = MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */           
/* 173 */           MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 178 */                 MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WOODED_BADLANDS }, ), MaterialRules.condition(materialCondition, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 179 */                         MaterialRules.condition(materialCondition16, COARSE_DIRT), 
/* 180 */                         MaterialRules.condition(materialCondition17, COARSE_DIRT), 
/* 181 */                         MaterialRules.condition(materialCondition18, COARSE_DIRT), materialRule
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                       
/* 187 */                       }))), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.SWAMP }, ), MaterialRules.condition(materialCondition6, MaterialRules.condition(MaterialRules.not(materialCondition7), MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.SURFACE_SWAMP, 0.0D), WATER)))), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 196 */                 MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.MANGROVE_SWAMP }, ), MaterialRules.condition(materialCondition5, MaterialRules.condition(MaterialRules.not(materialCondition7), MaterialRules.condition(MaterialRules.noiseThreshold(NoiseParametersKeys.SURFACE_SWAMP, 0.0D), WATER))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 208 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.BADLANDS, BiomeKeys.ERODED_BADLANDS, BiomeKeys.WOODED_BADLANDS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */                 
/* 211 */                 MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 212 */                       MaterialRules.condition(materialCondition2, ORANGE_TERRACOTTA), 
/*     */ 
/*     */                       
/* 215 */                       MaterialRules.condition(materialCondition4, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 216 */                             MaterialRules.condition(materialCondition16, TERRACOTTA), 
/* 217 */                             MaterialRules.condition(materialCondition17, TERRACOTTA), 
/* 218 */                             MaterialRules.condition(materialCondition18, TERRACOTTA), 
/* 219 */                             MaterialRules.terracottaBands()
/*     */ 
/*     */                           
/* 222 */                           })), MaterialRules.condition(materialCondition8, MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING, RED_SANDSTONE), RED_SAND
/* 223 */                           })), MaterialRules.condition(MaterialRules.not(materialCondition11), ORANGE_TERRACOTTA), 
/* 224 */                       MaterialRules.condition(materialCondition10, WHITE_TERRACOTTA), materialRule3
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 230 */                     })), MaterialRules.condition(materialCondition3, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 231 */                       MaterialRules.condition(materialCondition7, MaterialRules.condition(MaterialRules.not(materialCondition4), ORANGE_TERRACOTTA)), 
/* 232 */                       MaterialRules.terracottaBands()
/*     */ 
/*     */                     
/* 235 */                     })), MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH, MaterialRules.condition(materialCondition10, WHITE_TERRACOTTA))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 242 */               })), MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, MaterialRules.condition(materialCondition8, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 247 */                   MaterialRules.condition(materialCondition12, MaterialRules.condition(materialCondition11, MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition9, AIR), MaterialRules.condition(MaterialRules.temperature(), ICE), WATER }))), materialRule8
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 256 */                 }))), MaterialRules.condition(materialCondition10, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 257 */                 MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, MaterialRules.condition(materialCondition12, MaterialRules.condition(materialCondition11, WATER))), 
/* 258 */                 MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH, materialRule7), 
/* 259 */                 MaterialRules.condition(materialCondition14, MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH_RANGE_6, SANDSTONE)), 
/* 260 */                 MaterialRules.condition(materialCondition15, MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH_RANGE_30, SANDSTONE))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 265 */               })), MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 266 */                 MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.FROZEN_PEAKS, BiomeKeys.JAGGED_PEAKS }, ), STONE), 
/* 267 */                 MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WARM_OCEAN, BiomeKeys.LUKEWARM_OCEAN, BiomeKeys.DEEP_LUKEWARM_OCEAN }, ), materialRule2), materialRule3
/*     */               }))
/*     */         });
/*     */ 
/*     */     
/* 272 */     ImmutableList.Builder<MaterialRules.MaterialRule> builder = ImmutableList.builder();
/* 273 */     if (bedrockRoof) {
/* 274 */       builder.add(MaterialRules.condition(MaterialRules.not(MaterialRules.verticalGradient("bedrock_roof", YOffset.belowTop(5), YOffset.getTop())), BEDROCK));
/*     */     }
/*     */     
/* 277 */     if (bedrockFloor) {
/* 278 */       builder.add(MaterialRules.condition(MaterialRules.verticalGradient("bedrock_floor", YOffset.getBottom(), YOffset.aboveBottom(5)), BEDROCK));
/*     */     }
/*     */     
/* 281 */     MaterialRules.MaterialRule materialRule10 = MaterialRules.condition(MaterialRules.surface(), materialRule9);
/* 282 */     builder.add(surface ? materialRule10 : materialRule9);
/* 283 */     builder.add(MaterialRules.condition(MaterialRules.verticalGradient("deepslate", YOffset.fixed(0), YOffset.fixed(8)), DEEPSLATE));
/* 284 */     return MaterialRules.sequence((MaterialRules.MaterialRule[])builder.build().toArray(i -> new MaterialRules.MaterialRule[i]));
/*     */   }
/*     */   
/*     */   public static MaterialRules.MaterialRule createNetherSurfaceRule() {
/* 288 */     MaterialRules.MaterialCondition materialCondition = MaterialRules.aboveY(YOffset.fixed(31), 0);
/* 289 */     MaterialRules.MaterialCondition materialCondition2 = MaterialRules.aboveY(YOffset.fixed(32), 0);
/* 290 */     MaterialRules.MaterialCondition materialCondition3 = MaterialRules.aboveYWithStoneDepth(YOffset.fixed(30), 0);
/* 291 */     MaterialRules.MaterialCondition materialCondition4 = MaterialRules.not(MaterialRules.aboveYWithStoneDepth(YOffset.fixed(35), 0));
/* 292 */     MaterialRules.MaterialCondition materialCondition5 = MaterialRules.aboveY(YOffset.belowTop(5), 0);
/* 293 */     MaterialRules.MaterialCondition materialCondition6 = MaterialRules.hole();
/* 294 */     MaterialRules.MaterialCondition materialCondition7 = MaterialRules.noiseThreshold(NoiseParametersKeys.SOUL_SAND_LAYER, -0.012D);
/* 295 */     MaterialRules.MaterialCondition materialCondition8 = MaterialRules.noiseThreshold(NoiseParametersKeys.GRAVEL_LAYER, -0.012D);
/* 296 */     MaterialRules.MaterialCondition materialCondition9 = MaterialRules.noiseThreshold(NoiseParametersKeys.PATCH, -0.012D);
/* 297 */     MaterialRules.MaterialCondition materialCondition10 = MaterialRules.noiseThreshold(NoiseParametersKeys.NETHERRACK, 0.54D);
/* 298 */     MaterialRules.MaterialCondition materialCondition11 = MaterialRules.noiseThreshold(NoiseParametersKeys.NETHER_WART, 1.17D);
/* 299 */     MaterialRules.MaterialCondition materialCondition12 = MaterialRules.noiseThreshold(NoiseParametersKeys.NETHER_STATE_SELECTOR, 0.0D);
/*     */     
/* 301 */     MaterialRules.MaterialRule materialRule = MaterialRules.condition(materialCondition9, MaterialRules.condition(materialCondition3, MaterialRules.condition(materialCondition4, GRAVEL)));
/*     */     
/* 303 */     return MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 304 */           MaterialRules.condition(MaterialRules.verticalGradient("bedrock_floor", YOffset.getBottom(), YOffset.aboveBottom(5)), BEDROCK), 
/* 305 */           MaterialRules.condition(MaterialRules.not(MaterialRules.verticalGradient("bedrock_roof", YOffset.belowTop(5), YOffset.getTop())), BEDROCK), 
/* 306 */           MaterialRules.condition(materialCondition5, NETHERRACK), 
/*     */ 
/*     */           
/* 309 */           MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.BASALT_DELTAS }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 310 */                 MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING_WITH_SURFACE_DEPTH, BASALT), 
/*     */ 
/*     */                 
/* 313 */                 MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH, MaterialRules.sequence(new MaterialRules.MaterialRule[] { materialRule, MaterialRules.condition(materialCondition12, BASALT), BLACKSTONE
/*     */ 
/*     */                     
/*     */                     }))
/*     */ 
/*     */               
/* 319 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.SOUL_SAND_VALLEY }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */                 
/* 321 */                 MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING_WITH_SURFACE_DEPTH, MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition12, SOUL_SAND), SOUL_SOIL
/*     */ 
/*     */ 
/*     */                     
/* 325 */                     })), MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH, MaterialRules.sequence(new MaterialRules.MaterialRule[] { materialRule, MaterialRules.condition(materialCondition12, SOUL_SAND), SOUL_SOIL
/*     */ 
/*     */                     
/*     */                     }))
/*     */ 
/*     */               
/* 331 */               })), MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/* 332 */                 MaterialRules.condition(MaterialRules.not(materialCondition2), MaterialRules.condition(materialCondition6, LAVA)), 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 337 */                 MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.WARPED_FOREST }, ), MaterialRules.condition(MaterialRules.not(materialCondition10), MaterialRules.condition(materialCondition, MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition11, WARPED_WART_BLOCK), WARPED_NYLIUM
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/* 344 */                         })))), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.CRIMSON_FOREST }, ), MaterialRules.condition(MaterialRules.not(materialCondition10), MaterialRules.condition(materialCondition, MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition11, NETHER_WART_BLOCK), CRIMSON_NYLIUM
/*     */ 
/*     */                         
/*     */                         }))))
/*     */ 
/*     */ 
/*     */               
/* 351 */               })), MaterialRules.condition(MaterialRules.biome((RegistryKey<Biome>[])new RegistryKey[] { BiomeKeys.NETHER_WASTES }, ), MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 356 */                 MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH, MaterialRules.condition(materialCondition7, MaterialRules.sequence(new MaterialRules.MaterialRule[] {
/*     */                         
/* 358 */                         MaterialRules.condition(MaterialRules.not(materialCondition6), MaterialRules.condition(materialCondition3, MaterialRules.condition(materialCondition4, SOUL_SAND))), NETHERRACK
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                       
/* 372 */                       }))), MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, MaterialRules.condition(materialCondition, MaterialRules.condition(materialCondition4, MaterialRules.condition(materialCondition8, MaterialRules.sequence(new MaterialRules.MaterialRule[] { MaterialRules.condition(materialCondition2, GRAVEL), MaterialRules.condition(MaterialRules.not(materialCondition6), GRAVEL) })))))
/*     */               })), NETHERRACK
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MaterialRules.MaterialRule getEndStoneRule() {
/* 384 */     return END_STONE;
/*     */   }
/*     */   
/*     */   public static MaterialRules.MaterialRule getAirRule() {
/* 388 */     return AIR;
/*     */   }
/*     */   
/*     */   private static MaterialRules.MaterialCondition surfaceNoiseThreshold(double min) {
/* 392 */     return MaterialRules.noiseThreshold(NoiseParametersKeys.SURFACE, min / 8.25D, Double.MAX_VALUE);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\surfacebuilder\VanillaSurfaceRules.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */