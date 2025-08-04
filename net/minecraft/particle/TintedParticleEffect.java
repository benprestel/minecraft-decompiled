/*    */ package net.minecraft.particle;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.ColorHelper;
/*    */ 
/*    */ public class TintedParticleEffect implements ParticleEffect {
/*    */   private final ParticleType<TintedParticleEffect> type;
/*    */   private final int color;
/*    */   
/*    */   public static MapCodec<TintedParticleEffect> createCodec(ParticleType<TintedParticleEffect> type) {
/* 15 */     return Codecs.ARGB.xmap(color -> new TintedParticleEffect(particleType, color.intValue()), effect -> Integer.valueOf(effect.color)).fieldOf("color");
/*    */   }
/*    */   
/*    */   public static PacketCodec<? super ByteBuf, TintedParticleEffect> createPacketCodec(ParticleType<TintedParticleEffect> type) {
/* 19 */     return PacketCodecs.INTEGER.xmap(color -> new TintedParticleEffect(particleType, color.intValue()), particleEffect -> Integer.valueOf(particleEffect.color));
/*    */   }
/*    */   
/*    */   private TintedParticleEffect(ParticleType<TintedParticleEffect> type, int color) {
/* 23 */     this.type = type;
/* 24 */     this.color = color;
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleType<TintedParticleEffect> getType() {
/* 29 */     return this.type;
/*    */   }
/*    */   
/*    */   public float getRed() {
/* 33 */     return ColorHelper.getRed(this.color) / 255.0F;
/*    */   }
/*    */   
/*    */   public float getGreen() {
/* 37 */     return ColorHelper.getGreen(this.color) / 255.0F;
/*    */   }
/*    */   
/*    */   public float getBlue() {
/* 41 */     return ColorHelper.getBlue(this.color) / 255.0F;
/*    */   }
/*    */   
/*    */   public float getAlpha() {
/* 45 */     return ColorHelper.getAlpha(this.color) / 255.0F;
/*    */   }
/*    */   
/*    */   public static TintedParticleEffect create(ParticleType<TintedParticleEffect> type, int color) {
/* 49 */     return new TintedParticleEffect(type, color);
/*    */   }
/*    */   
/*    */   public static TintedParticleEffect create(ParticleType<TintedParticleEffect> type, float r, float g, float b) {
/* 53 */     return create(type, ColorHelper.fromFloats(1.0F, r, g, b));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\TintedParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */