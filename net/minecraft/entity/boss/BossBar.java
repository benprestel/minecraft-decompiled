/*     */ package net.minecraft.entity.boss;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ public abstract class BossBar {
/*     */   private final UUID uuid;
/*     */   protected Text name;
/*     */   protected float percent;
/*     */   protected Color color;
/*     */   protected Style style;
/*     */   protected boolean darkenSky;
/*     */   protected boolean dragonMusic;
/*     */   protected boolean thickenFog;
/*     */   
/*     */   public BossBar(UUID uuid, Text name, Color color, Style style) {
/*  20 */     this.uuid = uuid;
/*  21 */     this.name = name;
/*  22 */     this.color = color;
/*  23 */     this.style = style;
/*  24 */     this.percent = 1.0F;
/*     */   }
/*     */   
/*     */   public UUID getUuid() {
/*  28 */     return this.uuid;
/*     */   }
/*     */   
/*     */   public Text getName() {
/*  32 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(Text name) {
/*  36 */     this.name = name;
/*     */   }
/*     */   
/*     */   public float getPercent() {
/*  40 */     return this.percent;
/*     */   }
/*     */   
/*     */   public void setPercent(float percent) {
/*  44 */     this.percent = percent;
/*     */   }
/*     */   
/*     */   public Color getColor() {
/*  48 */     return this.color;
/*     */   }
/*     */   
/*     */   public void setColor(Color color) {
/*  52 */     this.color = color;
/*     */   }
/*     */   
/*     */   public Style getStyle() {
/*  56 */     return this.style;
/*     */   }
/*     */   
/*     */   public void setStyle(Style style) {
/*  60 */     this.style = style;
/*     */   }
/*     */   
/*     */   public boolean shouldDarkenSky() {
/*  64 */     return this.darkenSky;
/*     */   }
/*     */   
/*     */   public BossBar setDarkenSky(boolean darkenSky) {
/*  68 */     this.darkenSky = darkenSky;
/*  69 */     return this;
/*     */   }
/*     */   
/*     */   public boolean hasDragonMusic() {
/*  73 */     return this.dragonMusic;
/*     */   }
/*     */   
/*     */   public BossBar setDragonMusic(boolean dragonMusic) {
/*  77 */     this.dragonMusic = dragonMusic;
/*  78 */     return this;
/*     */   }
/*     */   
/*     */   public BossBar setThickenFog(boolean thickenFog) {
/*  82 */     this.thickenFog = thickenFog;
/*  83 */     return this;
/*     */   }
/*     */   
/*     */   public boolean shouldThickenFog() {
/*  87 */     return this.thickenFog;
/*     */   }
/*     */   
/*     */   public enum Color
/*     */     implements StringIdentifiable {
/*     */     PINK("pink", Formatting.RED),
/*     */     BLUE("blue", Formatting.BLUE),
/*     */     RED("red", Formatting.DARK_RED),
/*     */     GREEN("green", Formatting.GREEN),
/*     */     YELLOW("yellow", Formatting.YELLOW),
/*     */     PURPLE("purple", Formatting.DARK_BLUE),
/*     */     WHITE("white", Formatting.WHITE);
/*     */     public static final Codec<Color> CODEC = (Codec<Color>)StringIdentifiable.createCodec(Color::values);
/*     */     private final String name;
/*     */     private final Formatting format;
/*     */     
/*     */     Color(String name, Formatting format) {
/* 104 */       this.name = name;
/* 105 */       this.format = format;
/*     */     }
/*     */     
/*     */     public Formatting getTextFormat() {
/* 109 */       return this.format;
/*     */     }
/*     */     
/*     */     public String getName() {
/* 113 */       return this.name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 118 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/*     */   public enum Style implements StringIdentifiable {
/*     */     PROGRESS("progress"),
/*     */     NOTCHED_6("notched_6"),
/*     */     NOTCHED_10("notched_10"),
/*     */     NOTCHED_12("notched_12"),
/*     */     NOTCHED_20("notched_20");
/*     */     
/*     */     Style(String name) {
/* 133 */       this.name = name;
/*     */     }
/*     */     public static final Codec<Style> CODEC = (Codec<Style>)StringIdentifiable.createCodec(Style::values); private final String name;
/*     */     public String getName() {
/* 137 */       return this.name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 142 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\BossBar.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */