/*     */ package net.minecraft.entity.boss;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Color
/*     */   implements StringIdentifiable
/*     */ {
/*     */   PINK("pink", Formatting.RED),
/*     */   BLUE("blue", Formatting.BLUE),
/*     */   RED("red", Formatting.DARK_RED),
/*     */   GREEN("green", Formatting.GREEN),
/*     */   YELLOW("yellow", Formatting.YELLOW),
/*     */   PURPLE("purple", Formatting.DARK_BLUE),
/*     */   WHITE("white", Formatting.WHITE);
/*     */   public static final Codec<Color> CODEC;
/*     */   private final String name;
/*     */   private final Formatting format;
/*     */   
/*     */   Color(String name, Formatting format) {
/* 104 */     this.name = name;
/* 105 */     this.format = format;
/*     */   }
/*     */   
/*     */   public Formatting getTextFormat() {
/* 109 */     return this.format;
/*     */   }
/*     */   
/*     */   public String getName() {
/* 113 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 118 */     return this.name;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<Color>)StringIdentifiable.createCodec(Color::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\BossBar$Color.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */