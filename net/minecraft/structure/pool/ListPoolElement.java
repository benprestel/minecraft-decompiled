/*     */ package net.minecraft.structure.pool;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.structure.StructureLiquidSettings;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ public class ListPoolElement extends StructurePoolElement {
/*     */   static {
/*  23 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)StructurePoolElement.CODEC.listOf().fieldOf("elements").forGetter(()), (App)projectionGetter()).apply((Applicative)instance, ListPoolElement::new));
/*     */   }
/*     */   public static final MapCodec<ListPoolElement> CODEC;
/*     */   private final List<StructurePoolElement> elements;
/*     */   
/*     */   public ListPoolElement(List<StructurePoolElement> elements, StructurePool.Projection projection) {
/*  29 */     super(projection);
/*  30 */     if (elements.isEmpty()) {
/*  31 */       throw new IllegalArgumentException("Elements are empty");
/*     */     }
/*  33 */     this.elements = elements;
/*  34 */     setAllElementsProjection(projection);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation) {
/*  40 */     int i = 0;
/*  41 */     int j = 0;
/*  42 */     int k = 0;
/*     */     
/*  44 */     for (StructurePoolElement structurePoolElement : this.elements) {
/*  45 */       Vec3i vec3i = structurePoolElement.getStart(structureTemplateManager, rotation);
/*  46 */       i = Math.max(i, vec3i.getX());
/*  47 */       j = Math.max(j, vec3i.getY());
/*  48 */       k = Math.max(k, vec3i.getZ());
/*     */     } 
/*     */     
/*  51 */     return new Vec3i(i, j, k);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random) {
/*  58 */     return ((StructurePoolElement)this.elements.get(0)).getStructureBlockInfos(structureTemplateManager, pos, rotation, random);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation) {
/*  66 */     Stream<BlockBox> stream = this.elements.stream().filter(element -> (element != EmptyPoolElement.INSTANCE)).map(element -> element.getBoundingBox(structureTemplateManager, blockPos, blockRotation));
/*  67 */     Objects.requireNonNull(stream); return (BlockBox)BlockBox.encompass(stream::iterator).orElseThrow(() -> new IllegalStateException("Unable to calculate boundingbox for ListPoolElement"));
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
/*     */   public boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws) {
/*  84 */     for (StructurePoolElement structurePoolElement : this.elements) {
/*  85 */       if (!structurePoolElement.generate(structureTemplateManager, world, structureAccessor, chunkGenerator, pos, pivot, rotation, box, random, liquidSettings, keepJigsaws))
/*     */       {
/*     */         
/*  88 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  92 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructurePoolElementType<?> getType() {
/*  97 */     return StructurePoolElementType.LIST_POOL_ELEMENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public StructurePoolElement setProjection(StructurePool.Projection projection) {
/* 102 */     super.setProjection(projection);
/* 103 */     setAllElementsProjection(projection);
/* 104 */     return this;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 108 */     return "List[" + (String)this.elements.stream().map(Object::toString).collect(Collectors.joining(", ")) + "]";
/*     */   }
/*     */   
/*     */   private void setAllElementsProjection(StructurePool.Projection projection) {
/* 112 */     this.elements.forEach(element -> element.setProjection(projection));
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public List<StructurePoolElement> getElements() {
/* 117 */     return this.elements;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\ListPoolElement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */