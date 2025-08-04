/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum Arm
/*    */   implements TranslatableOption, StringIdentifiable
/*    */ {
/*    */   LEFT(0, "left", "options.mainHand.left"),
/*    */   RIGHT(1, "right", "options.mainHand.right");
/*    */   public static final Codec<Arm> CODEC;
/*    */   public static final IntFunction<Arm> BY_ID;
/*    */   private final int id;
/*    */   private final String name;
/*    */   private final String translationKey;
/*    */   
/*    */   Arm(int id, String name, String translationKey) {
/* 23 */     this.id = id;
/* 24 */     this.name = name;
/* 25 */     this.translationKey = translationKey;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Arm getOpposite() {
/* 32 */     return (this == LEFT) ? RIGHT : LEFT;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getId() {
/* 37 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTranslationKey() {
/* 42 */     return this.translationKey;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 47 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = StringIdentifiable.createCodec(Arm::values);
/*    */     BY_ID = ValueLists.createIndexToValueFunction(Arm::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Arm.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */