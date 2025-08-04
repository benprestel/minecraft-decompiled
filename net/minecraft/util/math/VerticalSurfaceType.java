/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum VerticalSurfaceType
/*    */   implements StringIdentifiable {
/*    */   CEILING(Direction.UP, 1, "ceiling"),
/*    */   FLOOR(Direction.DOWN, -1, "floor");
/*    */   public static final Codec<VerticalSurfaceType> CODEC;
/*    */   private final Direction direction;
/*    */   private final int offset;
/*    */   private final String name;
/*    */   
/*    */   VerticalSurfaceType(Direction direction, int offset, String name) {
/* 16 */     this.direction = direction;
/* 17 */     this.offset = offset;
/* 18 */     this.name = name;
/*    */   }
/*    */   
/*    */   public Direction getDirection() {
/* 22 */     return this.direction;
/*    */   }
/*    */   
/*    */   public int getOffset() {
/* 26 */     return this.offset;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 31 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<VerticalSurfaceType>)StringIdentifiable.createCodec(VerticalSurfaceType::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\VerticalSurfaceType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */