/*    */ package net.minecraft.entity.attribute;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityAttribute
/*    */ {
/*    */   public static final Codec<RegistryEntry<EntityAttribute>> CODEC = Registries.ATTRIBUTE.getEntryCodec();
/*    */   public static final PacketCodec<RegistryByteBuf, RegistryEntry<EntityAttribute>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.ATTRIBUTE);
/*    */   private final double fallback;
/*    */   private boolean tracked;
/*    */   private final String translationKey;
/*    */   private Category category;
/*    */   
/*    */   protected EntityAttribute(String translationKey, double fallback) {
/* 27 */     this.category = Category.POSITIVE; this.fallback = fallback;
/* 28 */     this.translationKey = translationKey;
/*    */   }
/*    */   
/*    */   public double getDefaultValue() {
/* 32 */     return this.fallback;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isTracked() {
/* 39 */     return this.tracked;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EntityAttribute setTracked(boolean tracked) {
/* 46 */     this.tracked = tracked;
/* 47 */     return this;
/*    */   }
/*    */   
/*    */   public EntityAttribute setCategory(Category category) {
/* 51 */     this.category = category;
/* 52 */     return this;
/*    */   }
/*    */   
/*    */   public double clamp(double value) {
/* 56 */     return value;
/*    */   }
/*    */   
/*    */   public String getTranslationKey() {
/* 60 */     return this.translationKey;
/*    */   }
/*    */   
/*    */   public Formatting getFormatting(boolean addition) {
/* 64 */     return this.category.getFormatting(addition);
/*    */   }
/*    */ 
/*    */   
/*    */   public enum Category
/*    */   {
/*    */     POSITIVE, NEUTRAL, NEGATIVE;
/*    */     
/*    */     public Formatting getFormatting(boolean addition) {
/* 73 */       switch (ordinal()) { default: throw new MatchException(null, null);case 0: return 
/* 74 */             addition ? Formatting.BLUE : Formatting.RED;
/*    */         case 1: 
/* 76 */         case 2: break; }  return addition ? Formatting.RED : Formatting.BLUE;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\EntityAttribute.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */