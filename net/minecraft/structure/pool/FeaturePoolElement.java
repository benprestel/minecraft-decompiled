/*    */ package net.minecraft.structure.pool;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.entity.JigsawBlockEntity;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.structure.StructureLiquidSettings;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.structure.StructureTemplateManager;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.StructureAccessor;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.feature.PlacedFeature;
/*    */ 
/*    */ public class FeaturePoolElement extends StructurePoolElement {
/* 29 */   private static final Identifier DEFAULT_NAME = Identifier.ofVanilla("bottom"); public static final MapCodec<FeaturePoolElement> CODEC; private final RegistryEntry<PlacedFeature> feature; private final NbtCompound nbt; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)PlacedFeature.REGISTRY_CODEC.fieldOf("feature").forGetter(()), (App)projectionGetter()).apply((Applicative)instance, FeaturePoolElement::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected FeaturePoolElement(RegistryEntry<PlacedFeature> feature, StructurePool.Projection projection) {
/* 37 */     super(projection);
/* 38 */     this.feature = feature;
/* 39 */     this.nbt = createDefaultJigsawNbt();
/*    */   }
/*    */   
/*    */   private NbtCompound createDefaultJigsawNbt() {
/* 43 */     NbtCompound nbtCompound = new NbtCompound();
/* 44 */     nbtCompound.put("name", Identifier.CODEC, DEFAULT_NAME);
/* 45 */     nbtCompound.putString("final_state", "minecraft:air");
/* 46 */     nbtCompound.put("pool", JigsawBlockEntity.STRUCTURE_POOL_KEY_CODEC, StructurePools.EMPTY);
/* 47 */     nbtCompound.put("target", Identifier.CODEC, JigsawBlockEntity.DEFAULT_NAME);
/* 48 */     nbtCompound.put("joint", (Codec)JigsawBlockEntity.Joint.CODEC, JigsawBlockEntity.Joint.ROLLABLE);
/* 49 */     return nbtCompound;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation) {
/* 54 */     return Vec3i.ZERO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random) {
/* 64 */     return List.of(StructureTemplate.JigsawBlockInfo.of(new StructureTemplate.StructureBlockInfo(pos, (BlockState)Blocks.JIGSAW.getDefaultState().with((Property)JigsawBlock.ORIENTATION, (Comparable)Orientation.byDirections(Direction.DOWN, Direction.SOUTH)), this.nbt)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation) {
/* 72 */     Vec3i vec3i = getStart(structureTemplateManager, rotation);
/* 73 */     return new BlockBox(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + vec3i.getX(), pos.getY() + vec3i.getY(), pos.getZ() + vec3i.getZ());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws) {
/* 90 */     return ((PlacedFeature)this.feature.value()).generateUnregistered(world, chunkGenerator, random, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   public StructurePoolElementType<?> getType() {
/* 95 */     return StructurePoolElementType.FEATURE_POOL_ELEMENT;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 99 */     return "Feature[" + String.valueOf(this.feature) + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\FeaturePoolElement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */