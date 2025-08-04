/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.text.Text;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Target
/*     */   implements StringIdentifiable
/*     */ {
/*     */   CUSTOM_NAME("custom_name"),
/*     */   ITEM_NAME("item_name");
/*     */   public static final Codec<Target> CODEC;
/*     */   private final String id;
/*     */   
/*     */   Target(String id) {
/* 105 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 110 */     return this.id;
/*     */   }
/*     */   
/*     */   public ComponentType<Text> getComponentType() {
/* 114 */     switch (ordinal()) { default: throw new MatchException(null, null);case 1: case 0: break; }  return 
/*     */       
/* 116 */       DataComponentTypes.CUSTOM_NAME;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<Target>)StringIdentifiable.createCodec(Target::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetNameLootFunction$Target.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */