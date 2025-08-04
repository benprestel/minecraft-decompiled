/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum HorseMarking
/*    */ {
/*    */   NONE(0),
/*    */   WHITE(1),
/*    */   WHITE_FIELD(2),
/*    */   WHITE_DOTS(3),
/*    */   BLACK_DOTS(4);
/*    */   private static final IntFunction<HorseMarking> INDEX_MAPPER;
/*    */   private final int index;
/*    */   
/*    */   HorseMarking(int index) {
/* 19 */     this.index = index;
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 23 */     return this.index;
/*    */   }
/*    */   
/*    */   public static HorseMarking byIndex(int index) {
/* 27 */     return INDEX_MAPPER.apply(index);
/*    */   }
/*    */   
/*    */   static {
/*    */     INDEX_MAPPER = ValueLists.createIndexToValueFunction(HorseMarking::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\HorseMarking.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */