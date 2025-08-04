/*    */ package net.minecraft.entity.player;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public enum PlayerModelPart
/*    */ {
/*    */   CAPE(0, "cape"),
/*    */   JACKET(1, "jacket"),
/*    */   LEFT_SLEEVE(2, "left_sleeve"),
/*    */   RIGHT_SLEEVE(3, "right_sleeve"),
/*    */   LEFT_PANTS_LEG(4, "left_pants_leg"),
/*    */   RIGHT_PANTS_LEG(5, "right_pants_leg"),
/*    */   HAT(6, "hat");
/*    */   private final int id;
/*    */   private final int bitFlag;
/*    */   private final String name;
/*    */   private final Text optionName;
/*    */   
/*    */   PlayerModelPart(int id, String name) {
/* 20 */     this.id = id;
/* 21 */     this.bitFlag = 1 << id;
/* 22 */     this.name = name;
/* 23 */     this.optionName = (Text)Text.translatable("options.modelPart." + name);
/*    */   }
/*    */   
/*    */   public int getBitFlag() {
/* 27 */     return this.bitFlag;
/*    */   }
/*    */   
/*    */   public int getId() {
/* 31 */     return this.id;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 35 */     return this.name;
/*    */   }
/*    */   
/*    */   public Text getOptionName() {
/* 39 */     return this.optionName;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\PlayerModelPart.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */