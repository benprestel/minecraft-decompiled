/*    */ package net.minecraft.sound;
/*    */ 
/*    */ public enum SoundCategory
/*    */ {
/*    */   MASTER("master"),
/*    */   MUSIC("music"),
/*    */   RECORDS("record"),
/*    */   WEATHER("weather"),
/*    */   BLOCKS("block"),
/*    */   HOSTILE("hostile"),
/*    */   NEUTRAL("neutral"),
/*    */   PLAYERS("player"),
/*    */   AMBIENT("ambient"),
/*    */   VOICE("voice"),
/*    */   UI("ui");
/*    */   private final String name;
/*    */   
/*    */   SoundCategory(String name) {
/* 19 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 23 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\sound\SoundCategory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */