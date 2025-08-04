/*    */ package net.minecraft.particle;
/*    */ 
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.util.TranslatableOption;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ public enum ParticlesMode
/*    */   implements TranslatableOption
/*    */ {
/*    */   ALL(0, "options.particles.all"),
/*    */   DECREASED(1, "options.particles.decreased"),
/*    */   MINIMAL(2, "options.particles.minimal");
/*    */   private static final IntFunction<ParticlesMode> BY_ID;
/*    */   private final int id;
/*    */   private final String translationKey;
/*    */   
/*    */   ParticlesMode(int id, String translationKey) {
/* 19 */     this.id = id;
/* 20 */     this.translationKey = translationKey;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTranslationKey() {
/* 25 */     return this.translationKey;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getId() {
/* 30 */     return this.id;
/*    */   }
/*    */   
/*    */   public static ParticlesMode byId(int id) {
/* 34 */     return BY_ID.apply(id);
/*    */   }
/*    */   
/*    */   static {
/*    */     BY_ID = ValueLists.createIndexToValueFunction(ParticlesMode::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\ParticlesMode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */