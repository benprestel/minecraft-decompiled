/*     */ package net.minecraft.structure.pool;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import net.minecraft.structure.processor.GravityStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.world.Heightmap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Projection
/*     */   implements StringIdentifiable
/*     */ {
/*     */   TERRAIN_MATCHING("terrain_matching", ImmutableList.of(new GravityStructureProcessor(Heightmap.Type.WORLD_SURFACE_WG, -1))),
/*     */   RIGID("rigid", ImmutableList.of());
/*     */   public static final StringIdentifiable.EnumCodec<Projection> CODEC;
/*     */   private final String id;
/*     */   private final ImmutableList<StructureProcessor> processors;
/*     */   
/*     */   Projection(String id, ImmutableList<StructureProcessor> processors) {
/* 126 */     this.id = id;
/* 127 */     this.processors = processors;
/*     */   }
/*     */   
/*     */   public String getId() {
/* 131 */     return this.id;
/*     */   }
/*     */   
/*     */   public static Projection getById(String id) {
/* 135 */     return (Projection)CODEC.byId(id);
/*     */   }
/*     */   
/*     */   public ImmutableList<StructureProcessor> getProcessors() {
/* 139 */     return this.processors;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 144 */     return this.id;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = StringIdentifiable.createCodec(Projection::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\StructurePool$Projection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */