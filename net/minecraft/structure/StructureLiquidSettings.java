/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum StructureLiquidSettings
/*    */   implements StringIdentifiable {
/*    */   IGNORE_WATERLOGGING("ignore_waterlogging"),
/*    */   APPLY_WATERLOGGING("apply_waterlogging");
/*    */   public static Codec<StructureLiquidSettings> codec;
/*    */   private final String id;
/*    */   
/*    */   StructureLiquidSettings(String id) {
/* 14 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 19 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     codec = StringIdentifiable.createBasicCodec(StructureLiquidSettings::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureLiquidSettings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */