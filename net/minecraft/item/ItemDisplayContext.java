/*    */ package net.minecraft.item;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ public enum ItemDisplayContext
/*    */   implements StringIdentifiable
/*    */ {
/*    */   NONE(0, "none"),
/*    */   THIRD_PERSON_LEFT_HAND(1, "thirdperson_lefthand"),
/*    */   THIRD_PERSON_RIGHT_HAND(2, "thirdperson_righthand"),
/*    */   FIRST_PERSON_LEFT_HAND(3, "firstperson_lefthand"),
/*    */   FIRST_PERSON_RIGHT_HAND(4, "firstperson_righthand"),
/*    */   HEAD(5, "head"),
/*    */   GUI(6, "gui"),
/*    */   GROUND(7, "ground"),
/*    */   FIXED(8, "fixed");
/*    */   public static final Codec<ItemDisplayContext> CODEC;
/*    */   public static final IntFunction<ItemDisplayContext> FROM_INDEX;
/*    */   private final byte index;
/*    */   private final String name;
/*    */   
/*    */   ItemDisplayContext(int index, String name) {
/* 27 */     this.name = name;
/* 28 */     this.index = (byte)index;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 33 */     return this.name;
/*    */   }
/*    */   
/*    */   public byte getIndex() {
/* 37 */     return this.index;
/*    */   }
/*    */   
/*    */   public boolean isFirstPerson() {
/* 41 */     return (this == FIRST_PERSON_LEFT_HAND || this == FIRST_PERSON_RIGHT_HAND);
/*    */   }
/*    */   
/*    */   public boolean isLeftHand() {
/* 45 */     return (this == FIRST_PERSON_LEFT_HAND || this == THIRD_PERSON_LEFT_HAND);
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<ItemDisplayContext>)StringIdentifiable.createCodec(ItemDisplayContext::values);
/*    */     FROM_INDEX = ValueLists.createIndexToValueFunction(ItemDisplayContext::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemDisplayContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */