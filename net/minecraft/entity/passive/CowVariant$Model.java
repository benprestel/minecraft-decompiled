/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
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
/*    */ public enum Model
/*    */   implements StringIdentifiable
/*    */ {
/*    */   NORMAL("normal"),
/*    */   COLD("cold"),
/*    */   WARM("warm");
/*    */   public static final Codec<Model> CODEC;
/*    */   private final String id;
/*    */   
/*    */   Model(String id) {
/* 53 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 58 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<Model>)StringIdentifiable.createCodec(Model::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CowVariant$Model.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */