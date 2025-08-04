/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Map;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ 
/*    */ public class JigsawJunction {
/*    */   private final int sourceX;
/*    */   private final int sourceGroundY;
/*    */   private final int sourceZ;
/*    */   private final int deltaY;
/*    */   private final StructurePool.Projection destProjection;
/*    */   
/*    */   public JigsawJunction(int sourceX, int sourceGroundY, int sourceZ, int deltaY, StructurePool.Projection destProjection) {
/* 17 */     this.sourceX = sourceX;
/* 18 */     this.sourceGroundY = sourceGroundY;
/* 19 */     this.sourceZ = sourceZ;
/* 20 */     this.deltaY = deltaY;
/* 21 */     this.destProjection = destProjection;
/*    */   }
/*    */   
/*    */   public int getSourceX() {
/* 25 */     return this.sourceX;
/*    */   }
/*    */   
/*    */   public int getSourceGroundY() {
/* 29 */     return this.sourceGroundY;
/*    */   }
/*    */   
/*    */   public int getSourceZ() {
/* 33 */     return this.sourceZ;
/*    */   }
/*    */   
/*    */   public int getDeltaY() {
/* 37 */     return this.deltaY;
/*    */   }
/*    */   
/*    */   public StructurePool.Projection getDestProjection() {
/* 41 */     return this.destProjection;
/*    */   }
/*    */   
/*    */   public <T> Dynamic<T> serialize(DynamicOps<T> ops) {
/* 45 */     ImmutableMap.Builder<T, T> builder = ImmutableMap.builder();
/* 46 */     builder.put(ops.createString("source_x"), ops.createInt(this.sourceX))
/* 47 */       .put(ops.createString("source_ground_y"), ops.createInt(this.sourceGroundY))
/* 48 */       .put(ops.createString("source_z"), ops.createInt(this.sourceZ))
/* 49 */       .put(ops.createString("delta_y"), ops.createInt(this.deltaY))
/* 50 */       .put(ops.createString("dest_proj"), ops.createString(this.destProjection.getId()));
/* 51 */     return new Dynamic(ops, ops.createMap((Map)builder.build()));
/*    */   }
/*    */   
/*    */   public static <T> JigsawJunction deserialize(Dynamic<T> dynamic) {
/* 55 */     return new JigsawJunction(dynamic
/* 56 */         .get("source_x").asInt(0), dynamic
/* 57 */         .get("source_ground_y").asInt(0), dynamic
/* 58 */         .get("source_z").asInt(0), dynamic
/* 59 */         .get("delta_y").asInt(0), 
/* 60 */         StructurePool.Projection.getById(dynamic.get("dest_proj").asString("")));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 65 */     if (this == o)
/* 66 */       return true; 
/* 67 */     if (o == null || getClass() != o.getClass())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 77 */       return false; }  JigsawJunction jigsawJunction = (JigsawJunction)o;
/*    */     if (this.sourceX != jigsawJunction.sourceX)
/*    */       return false; 
/*    */     if (this.sourceZ != jigsawJunction.sourceZ)
/*    */       return false; 
/* 82 */     return (this.deltaY != jigsawJunction.deltaY) ? false : ((this.destProjection == jigsawJunction.destProjection)); } public int hashCode() { i = this.sourceX;
/* 83 */     i = 31 * i + this.sourceGroundY;
/* 84 */     i = 31 * i + this.sourceZ;
/* 85 */     i = 31 * i + this.deltaY;
/* 86 */     return 31 * i + this.destProjection.hashCode(); }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 91 */     return "JigsawJunction{sourceX=" + this.sourceX + ", sourceGroundY=" + this.sourceGroundY + ", sourceZ=" + this.sourceZ + ", deltaY=" + this.deltaY + ", destProjection=" + String.valueOf(this.destProjection) + "}";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\JigsawJunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */