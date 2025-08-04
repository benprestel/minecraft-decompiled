/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ 
/*    */ public enum TickPriority
/*    */ {
/*    */   EXTREMELY_HIGH(-3),
/*    */   VERY_HIGH(-2),
/*    */   HIGH(-1),
/*    */   NORMAL(0),
/*    */   LOW(1),
/*    */   VERY_LOW(2),
/*    */   EXTREMELY_LOW(3);
/*    */   public static final Codec<TickPriority> CODEC;
/*    */   private final int index;
/*    */   
/*    */   TickPriority(int index) {
/* 18 */     this.index = index;
/*    */   }
/*    */   
/*    */   public static TickPriority byIndex(int index) {
/* 22 */     for (TickPriority tickPriority : values()) {
/* 23 */       if (tickPriority.index == index) {
/* 24 */         return tickPriority;
/*    */       }
/*    */     } 
/*    */     
/* 28 */     return (index < EXTREMELY_HIGH.index) ? EXTREMELY_HIGH : EXTREMELY_LOW;
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 32 */     return this.index;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.INT.xmap(TickPriority::byIndex, TickPriority::getIndex);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\TickPriority.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */