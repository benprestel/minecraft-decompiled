/*     */ package net.minecraft.world.gen.structure;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.structure.MineshaftGenerator;
/*     */ import net.minecraft.structure.StructurePiece;
/*     */ import net.minecraft.structure.StructurePiecesCollector;
/*     */ import net.minecraft.structure.StructurePiecesHolder;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ public class MineshaftStructure extends Structure {
/*     */   static {
/*  25 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)configCodecBuilder(instance), (App)Type.CODEC.fieldOf("mineshaft_type").forGetter(())).apply((Applicative)instance, MineshaftStructure::new));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final MapCodec<MineshaftStructure> CODEC;
/*     */   private final Type type;
/*     */   
/*     */   public MineshaftStructure(Structure.Config config, Type type) {
/*  33 */     super(config);
/*  34 */     this.type = type;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/*  39 */     context.random().nextDouble();
/*  40 */     ChunkPos chunkPos = context.chunkPos();
/*  41 */     BlockPos blockPos = new BlockPos(chunkPos.getCenterX(), 50, chunkPos.getStartZ());
/*  42 */     StructurePiecesCollector structurePiecesCollector = new StructurePiecesCollector();
/*  43 */     int i = addPieces(structurePiecesCollector, context);
/*  44 */     return Optional.of(new Structure.StructurePosition(blockPos.add(0, i, 0), Either.right(structurePiecesCollector)));
/*     */   }
/*     */   
/*     */   private int addPieces(StructurePiecesCollector collector, Structure.Context context) {
/*  48 */     ChunkPos chunkPos = context.chunkPos();
/*  49 */     ChunkRandom chunkRandom = context.random();
/*  50 */     ChunkGenerator chunkGenerator = context.chunkGenerator();
/*     */     
/*  52 */     MineshaftGenerator.MineshaftRoom mineshaftRoom = new MineshaftGenerator.MineshaftRoom(0, (Random)chunkRandom, chunkPos.getOffsetX(2), chunkPos.getOffsetZ(2), this.type);
/*     */     
/*  54 */     collector.addPiece((StructurePiece)mineshaftRoom);
/*  55 */     mineshaftRoom.fillOpenings((StructurePiece)mineshaftRoom, (StructurePiecesHolder)collector, (Random)chunkRandom);
/*  56 */     int i = chunkGenerator.getSeaLevel();
/*  57 */     if (this.type == Type.MESA) {
/*  58 */       BlockPos blockPos = collector.getBoundingBox().getCenter();
/*  59 */       int j = chunkGenerator.getHeight(blockPos.getX(), blockPos.getZ(), Heightmap.Type.WORLD_SURFACE_WG, context.world(), context.noiseConfig());
/*  60 */       int k = (j <= i) ? i : MathHelper.nextBetween((Random)chunkRandom, i, j);
/*  61 */       int l = k - blockPos.getY();
/*  62 */       collector.shift(l);
/*  63 */       return l;
/*     */     } 
/*  65 */     return collector.shiftInto(i, chunkGenerator.getMinimumY(), (Random)chunkRandom, 10);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public StructureType<?> getType() {
/*  71 */     return StructureType.MINESHAFT;
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Type
/*     */     implements StringIdentifiable
/*     */   {
/*     */     NORMAL("normal", Blocks.OAK_LOG, (String)Blocks.OAK_PLANKS, Blocks.OAK_FENCE),
/*     */     MESA("mesa", Blocks.DARK_OAK_LOG, (String)Blocks.DARK_OAK_PLANKS, Blocks.DARK_OAK_FENCE);
/*     */     public static final Codec<Type> CODEC = (Codec<Type>)StringIdentifiable.createCodec(Type::values);
/*     */     private static final IntFunction<Type> BY_ID = ValueLists.createIndexToValueFunction(Enum::ordinal, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     private final String name;
/*     */     private final BlockState log;
/*     */     private final BlockState planks;
/*     */     private final BlockState fence;
/*     */     
/*     */     Type(String name, Block log, Block planks, Block fence) {
/*  88 */       this.name = name;
/*  89 */       this.log = log.getDefaultState();
/*  90 */       this.planks = planks.getDefaultState();
/*  91 */       this.fence = fence.getDefaultState();
/*     */     }
/*     */     
/*     */     public String getName() {
/*  95 */       return this.name;
/*     */     }
/*     */     
/*     */     public static Type byId(int id) {
/*  99 */       return BY_ID.apply(id);
/*     */     }
/*     */     
/*     */     public BlockState getLog() {
/* 103 */       return this.log;
/*     */     }
/*     */     
/*     */     public BlockState getPlanks() {
/* 107 */       return this.planks;
/*     */     }
/*     */     
/*     */     public BlockState getFence() {
/* 111 */       return this.fence;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 116 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\MineshaftStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */