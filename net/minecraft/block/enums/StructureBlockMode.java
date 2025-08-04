/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public enum StructureBlockMode
/*    */   implements StringIdentifiable {
/*    */   SAVE("save"),
/*    */   LOAD("load"),
/*    */   CORNER("corner"),
/*    */   DATA("data");
/*    */   @Deprecated
/*    */   public static final Codec<StructureBlockMode> CODEC;
/*    */   private final String name;
/*    */   private final Text text;
/*    */   
/*    */   StructureBlockMode(String name) {
/* 20 */     this.name = name;
/* 21 */     this.text = (Text)Text.translatable("structure_block.mode_info." + name);
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 26 */     return this.name;
/*    */   }
/*    */   
/*    */   public Text asText() {
/* 30 */     return this.text;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codecs.enumByName(StructureBlockMode::valueOf);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\StructureBlockMode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */