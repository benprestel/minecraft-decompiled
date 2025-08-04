/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.LeavesBlock;
/*     */ import net.minecraft.block.VineBlock;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.processor.BlackstoneReplacementStructureProcessor;
/*     */ import net.minecraft.structure.processor.BlockAgeStructureProcessor;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.LavaSubmergedBlockStructureProcessor;
/*     */ import net.minecraft.structure.processor.ProtectedBlocksStructureProcessor;
/*     */ import net.minecraft.structure.processor.RuleStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessorRule;
/*     */ import net.minecraft.structure.rule.AlwaysTrueRuleTest;
/*     */ import net.minecraft.structure.rule.BlockMatchRuleTest;
/*     */ import net.minecraft.structure.rule.RandomBlockMatchRuleTest;
/*     */ import net.minecraft.structure.rule.RuleTest;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ public class RuinedPortalStructurePiece
/*     */   extends SimpleStructurePiece {
/*     */   private static final float field_31620 = 0.3F;
/*     */   private static final float field_31621 = 0.07F;
/*     */   private static final float field_31622 = 0.2F;
/*     */   private final VerticalPlacement verticalPlacement;
/*     */   private final Properties properties;
/*     */   
/*     */   public RuinedPortalStructurePiece(StructureTemplateManager manager, BlockPos pos, VerticalPlacement verticalPlacement, Properties properties, Identifier id, StructureTemplate template, BlockRotation rotation, BlockMirror mirror, BlockPos blockPos) {
/*  61 */     super(StructurePieceType.RUINED_PORTAL, 0, manager, id, id.toString(), createPlacementData(mirror, rotation, verticalPlacement, blockPos, properties), pos);
/*  62 */     this.verticalPlacement = verticalPlacement;
/*  63 */     this.properties = properties;
/*     */   }
/*     */   
/*     */   public RuinedPortalStructurePiece(StructureTemplateManager manager, NbtCompound nbt) {
/*  67 */     super(StructurePieceType.RUINED_PORTAL, nbt, manager, id -> createPlacementData(structureTemplateManager, nbtCompound, id));
/*  68 */     this.verticalPlacement = nbt.get("VerticalPlacement", VerticalPlacement.CODEC).orElseThrow();
/*     */     
/*  70 */     this.properties = nbt.get("Properties", Properties.CODEC).orElseThrow();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  75 */     super.writeNbt(context, nbt);
/*  76 */     nbt.put("Rotation", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/*  77 */     nbt.put("Mirror", BlockMirror.ENUM_NAME_CODEC, this.placementData.getMirror());
/*  78 */     nbt.put("VerticalPlacement", VerticalPlacement.CODEC, this.verticalPlacement);
/*  79 */     nbt.put("Properties", Properties.CODEC, this.properties);
/*     */   }
/*     */   
/*     */   private static StructurePlacementData createPlacementData(StructureTemplateManager manager, NbtCompound nbt, Identifier id) {
/*  83 */     StructureTemplate structureTemplate = manager.getTemplateOrBlank(id);
/*  84 */     BlockPos blockPos = new BlockPos(structureTemplate.getSize().getX() / 2, 0, structureTemplate.getSize().getZ() / 2);
/*  85 */     return createPlacementData(nbt
/*  86 */         .get("Mirror", BlockMirror.ENUM_NAME_CODEC).orElseThrow(), nbt
/*  87 */         .get("Rotation", BlockRotation.ENUM_NAME_CODEC).orElseThrow(), nbt
/*  88 */         .get("VerticalPlacement", VerticalPlacement.CODEC).orElseThrow(), blockPos, (Properties)Properties.CODEC
/*     */         
/*  90 */         .parse(new Dynamic((DynamicOps)NbtOps.INSTANCE, nbt.get("Properties"))).getPartialOrThrow());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static StructurePlacementData createPlacementData(BlockMirror mirror, BlockRotation rotation, VerticalPlacement verticalPlacement, BlockPos pos, Properties properties) {
/* 101 */     BlockIgnoreStructureProcessor blockIgnoreStructureProcessor = properties.airPocket ? BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS : BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS;
/*     */ 
/*     */     
/* 104 */     List<StructureProcessorRule> list = Lists.newArrayList();
/* 105 */     list.add(createReplacementRule(Blocks.GOLD_BLOCK, 0.3F, Blocks.AIR));
/* 106 */     list.add(createLavaReplacementRule(verticalPlacement, properties));
/* 107 */     if (!properties.cold) {
/* 108 */       list.add(createReplacementRule(Blocks.NETHERRACK, 0.07F, Blocks.MAGMA_BLOCK));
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
/* 119 */     StructurePlacementData structurePlacementData = (new StructurePlacementData()).setRotation(rotation).setMirror(mirror).setPosition(pos).addProcessor((StructureProcessor)blockIgnoreStructureProcessor).addProcessor((StructureProcessor)new RuleStructureProcessor(list)).addProcessor((StructureProcessor)new BlockAgeStructureProcessor(properties.mossiness)).addProcessor((StructureProcessor)new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)).addProcessor((StructureProcessor)new LavaSubmergedBlockStructureProcessor());
/* 120 */     if (properties.replaceWithBlackstone) {
/* 121 */       structurePlacementData.addProcessor((StructureProcessor)BlackstoneReplacementStructureProcessor.INSTANCE);
/*     */     }
/*     */     
/* 124 */     return structurePlacementData;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static StructureProcessorRule createLavaReplacementRule(VerticalPlacement verticalPlacement, Properties properties) {
/* 130 */     if (verticalPlacement == VerticalPlacement.ON_OCEAN_FLOOR) {
/* 131 */       return createReplacementRule(Blocks.LAVA, Blocks.MAGMA_BLOCK);
/*     */     }
/* 133 */     return properties.cold ? createReplacementRule(Blocks.LAVA, Blocks.NETHERRACK) : createReplacementRule(Blocks.LAVA, 0.2F, Blocks.MAGMA_BLOCK);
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
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 147 */     BlockBox blockBox = this.template.calculateBoundingBox(this.placementData, this.pos);
/* 148 */     if (!chunkBox.contains((Vec3i)blockBox.getCenter()))
/* 149 */       return;  chunkBox.encompass(blockBox);
/* 150 */     super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/* 151 */     placeNetherrackBase(random, (WorldAccess)world);
/* 152 */     updateNetherracksInBound(random, (WorldAccess)world);
/* 153 */     if (this.properties.vines || this.properties.overgrown) {
/* 154 */       BlockPos.stream(getBoundingBox()).forEach(pos -> {
/*     */             if (this.properties.vines) {
/*     */               generateVines(random, (WorldAccess)structureWorldAccess, pos);
/*     */             }
/*     */             if (this.properties.overgrown) {
/*     */               generateOvergrownLeaves(random, (WorldAccess)structureWorldAccess, pos);
/*     */             }
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {}
/*     */ 
/*     */ 
/*     */   
/*     */   private void generateVines(Random random, WorldAccess world, BlockPos pos) {
/* 172 */     BlockState blockState = world.getBlockState(pos);
/* 173 */     if (blockState.isAir() || blockState.isOf(Blocks.VINE))
/* 174 */       return;  Direction direction = getRandomHorizontalDirection(random);
/* 175 */     BlockPos blockPos = pos.offset(direction);
/* 176 */     BlockState blockState2 = world.getBlockState(blockPos);
/* 177 */     if (!blockState2.isAir())
/* 178 */       return;  if (!Block.isFaceFullSquare(blockState.getCollisionShape((BlockView)world, pos), direction))
/* 179 */       return;  BooleanProperty booleanProperty = VineBlock.getFacingProperty(direction.getOpposite());
/* 180 */     world.setBlockState(blockPos, (BlockState)Blocks.VINE.getDefaultState().with((Property)booleanProperty, Boolean.valueOf(true)), 3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void generateOvergrownLeaves(Random random, WorldAccess world, BlockPos pos) {
/* 187 */     if (random.nextFloat() < 0.5F && world.getBlockState(pos).isOf(Blocks.NETHERRACK) && world.getBlockState(pos.up()).isAir()) {
/* 188 */       world.setBlockState(pos.up(), (BlockState)Blocks.JUNGLE_LEAVES.getDefaultState().with((Property)LeavesBlock.PERSISTENT, Boolean.valueOf(true)), 3);
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateNetherracksInBound(Random random, WorldAccess world) {
/* 193 */     for (int i = this.boundingBox.getMinX() + 1; i < this.boundingBox.getMaxX(); i++) {
/* 194 */       for (int j = this.boundingBox.getMinZ() + 1; j < this.boundingBox.getMaxZ(); j++) {
/* 195 */         BlockPos blockPos = new BlockPos(i, this.boundingBox.getMinY(), j);
/* 196 */         if (world.getBlockState(blockPos).isOf(Blocks.NETHERRACK)) {
/* 197 */           updateNetherracks(random, world, blockPos.down());
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateNetherracks(Random random, WorldAccess world, BlockPos pos) {
/* 204 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 205 */     placeNetherrackBottom(random, world, (BlockPos)mutable);
/* 206 */     int i = 8;
/*     */     
/* 208 */     while (i > 0 && random.nextFloat() < 0.5F) {
/* 209 */       mutable.move(Direction.DOWN);
/* 210 */       i--;
/* 211 */       placeNetherrackBottom(random, world, (BlockPos)mutable);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void placeNetherrackBase(Random random, WorldAccess world) {
/* 216 */     boolean bl = (this.verticalPlacement == VerticalPlacement.ON_LAND_SURFACE || this.verticalPlacement == VerticalPlacement.ON_OCEAN_FLOOR);
/*     */     
/* 218 */     BlockPos blockPos = this.boundingBox.getCenter();
/* 219 */     int i = blockPos.getX();
/* 220 */     int j = blockPos.getZ();
/* 221 */     float[] fs = { 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.9F, 0.9F, 0.8F, 0.7F, 0.6F, 0.4F, 0.2F };
/* 222 */     int k = fs.length;
/* 223 */     int l = (this.boundingBox.getBlockCountX() + this.boundingBox.getBlockCountZ()) / 2;
/* 224 */     int m = random.nextInt(Math.max(1, 8 - l / 2));
/* 225 */     int n = 3;
/* 226 */     BlockPos.Mutable mutable = BlockPos.ORIGIN.mutableCopy();
/*     */     
/* 228 */     for (int o = i - k; o <= i + k; o++) {
/* 229 */       for (int p = j - k; p <= j + k; p++) {
/* 230 */         int q = Math.abs(o - i) + Math.abs(p - j);
/* 231 */         int r = Math.max(0, q + m);
/* 232 */         if (r < k) {
/* 233 */           float f = fs[r];
/* 234 */           if (random.nextDouble() < f) {
/* 235 */             int s = getBaseHeight(world, o, p, this.verticalPlacement);
/* 236 */             int t = bl ? s : Math.min(this.boundingBox.getMinY(), s);
/* 237 */             mutable.set(o, t, p);
/* 238 */             if (Math.abs(t - this.boundingBox.getMinY()) <= 3 && canFillNetherrack(world, (BlockPos)mutable)) {
/* 239 */               placeNetherrackBottom(random, world, (BlockPos)mutable);
/* 240 */               if (this.properties.overgrown) {
/* 241 */                 generateOvergrownLeaves(random, world, (BlockPos)mutable);
/*     */               }
/*     */               
/* 244 */               updateNetherracks(random, world, mutable.down());
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean canFillNetherrack(WorldAccess world, BlockPos pos) {
/* 253 */     BlockState blockState = world.getBlockState(pos);
/* 254 */     return (!blockState.isOf(Blocks.AIR) && 
/* 255 */       !blockState.isOf(Blocks.OBSIDIAN) && 
/* 256 */       !blockState.isIn(BlockTags.FEATURES_CANNOT_REPLACE) && (this.verticalPlacement == VerticalPlacement.IN_NETHER || 
/* 257 */       !blockState.isOf(Blocks.LAVA)));
/*     */   }
/*     */   
/*     */   private void placeNetherrackBottom(Random random, WorldAccess world, BlockPos pos) {
/* 261 */     if (!this.properties.cold && random.nextFloat() < 0.07F) {
/* 262 */       world.setBlockState(pos, Blocks.MAGMA_BLOCK.getDefaultState(), 3);
/*     */     } else {
/* 264 */       world.setBlockState(pos, Blocks.NETHERRACK.getDefaultState(), 3);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int getBaseHeight(WorldAccess world, int x, int y, VerticalPlacement verticalPlacement) {
/* 269 */     return world.getTopY(getHeightmapType(verticalPlacement), x, y) - 1;
/*     */   }
/*     */   
/*     */   public static Heightmap.Type getHeightmapType(VerticalPlacement verticalPlacement) {
/* 273 */     return (verticalPlacement == VerticalPlacement.ON_OCEAN_FLOOR) ? Heightmap.Type.OCEAN_FLOOR_WG : Heightmap.Type.WORLD_SURFACE_WG;
/*     */   }
/*     */   
/*     */   private static StructureProcessorRule createReplacementRule(Block old, float chance, Block updated) {
/* 277 */     return new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(old, chance), (RuleTest)AlwaysTrueRuleTest.INSTANCE, updated.getDefaultState());
/*     */   }
/*     */   
/*     */   private static StructureProcessorRule createReplacementRule(Block old, Block updated) {
/* 281 */     return new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(old), (RuleTest)AlwaysTrueRuleTest.INSTANCE, updated.getDefaultState());
/*     */   }
/*     */   
/*     */   public static class Properties {
/*     */     static {
/* 286 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.fieldOf("cold").forGetter(()), (App)Codec.FLOAT.fieldOf("mossiness").forGetter(()), (App)Codec.BOOL.fieldOf("air_pocket").forGetter(()), (App)Codec.BOOL.fieldOf("overgrown").forGetter(()), (App)Codec.BOOL.fieldOf("vines").forGetter(()), (App)Codec.BOOL.fieldOf("replace_with_blackstone").forGetter(())).apply((Applicative)instance, Properties::new));
/*     */     }
/*     */ 
/*     */     
/*     */     public static final Codec<Properties> CODEC;
/*     */     
/*     */     public boolean cold;
/*     */     
/*     */     public float mossiness;
/*     */     
/*     */     public boolean airPocket;
/*     */     
/*     */     public boolean overgrown;
/*     */     
/*     */     public boolean vines;
/*     */     
/*     */     public boolean replaceWithBlackstone;
/*     */     
/*     */     public Properties() {}
/*     */     
/*     */     public Properties(boolean cold, float mossiness, boolean airPocket, boolean overgrown, boolean vines, boolean replaceWithBlackstone) {
/* 307 */       this.cold = cold;
/* 308 */       this.mossiness = mossiness;
/* 309 */       this.airPocket = airPocket;
/* 310 */       this.overgrown = overgrown;
/* 311 */       this.vines = vines;
/* 312 */       this.replaceWithBlackstone = replaceWithBlackstone;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public enum VerticalPlacement
/*     */     implements StringIdentifiable
/*     */   {
/*     */     ON_LAND_SURFACE("on_land_surface"),
/*     */     PARTLY_BURIED("partly_buried"),
/*     */     ON_OCEAN_FLOOR("on_ocean_floor"),
/*     */     IN_MOUNTAIN("in_mountain"),
/*     */     UNDERGROUND("underground"),
/*     */     IN_NETHER("in_nether");
/*     */     public static final Codec<VerticalPlacement> CODEC = (Codec<VerticalPlacement>)StringIdentifiable.createCodec(VerticalPlacement::values);
/*     */     private final String id;
/*     */     
/*     */     VerticalPlacement(String id) {
/* 330 */       this.id = id;
/*     */     }
/*     */     
/*     */     public String getId() {
/* 334 */       return this.id;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 339 */       return this.id;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\RuinedPortalStructurePiece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */