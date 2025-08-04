/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class FireworksComponent extends Record implements TooltipAppender {
/*    */   private final int flightDuration;
/*    */   private final List<FireworkExplosionComponent> explosions;
/* 22 */   public static final PacketCodec<ByteBuf, FireworksComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, FireworksComponent::flightDuration, FireworkExplosionComponent.PACKET_CODEC.collect(PacketCodecs.toList(256)), FireworksComponent::explosions, FireworksComponent::new); public static final int MAX_EXPLOSIONS = 256; public static final Codec<FireworksComponent> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.UNSIGNED_BYTE.optionalFieldOf("flight_duration", Integer.valueOf(0)).forGetter(FireworksComponent::flightDuration), (App)FireworkExplosionComponent.CODEC.sizeLimitedListOf(256).optionalFieldOf("explosions", List.of()).forGetter(FireworksComponent::explosions)).apply((Applicative)instance, FireworksComponent::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FireworksComponent(int flightDuration, List<FireworkExplosionComponent> explosions) {
/* 37 */     if (explosions.size() > 256) {
/* 38 */       throw new IllegalArgumentException("Got " + explosions.size() + " explosions, but maximum is 256");
/*    */     }
/* 40 */     this.flightDuration = flightDuration; this.explosions = explosions;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 47 */     if (this.flightDuration > 0) {
/* 48 */       textConsumer.accept(Text.translatable("item.minecraft.firework_rocket.flight").append(ScreenTexts.SPACE).append(String.valueOf(this.flightDuration)).formatted(Formatting.GRAY));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 53 */     FireworkExplosionComponent fireworkExplosionComponent = null;
/* 54 */     int i = 0;
/*    */     
/* 56 */     for (FireworkExplosionComponent fireworkExplosionComponent2 : this.explosions) {
/* 57 */       if (fireworkExplosionComponent == null) {
/* 58 */         fireworkExplosionComponent = fireworkExplosionComponent2;
/* 59 */         i = 1; continue;
/* 60 */       }  if (fireworkExplosionComponent.equals(fireworkExplosionComponent2)) {
/* 61 */         i++; continue;
/*    */       } 
/* 63 */       appendExplosionTooltip(textConsumer, fireworkExplosionComponent, i);
/* 64 */       fireworkExplosionComponent = fireworkExplosionComponent2;
/* 65 */       i = 1;
/*    */     } 
/*    */ 
/*    */     
/* 69 */     if (fireworkExplosionComponent != null) {
/* 70 */       appendExplosionTooltip(textConsumer, fireworkExplosionComponent, i);
/*    */     }
/*    */   }
/*    */   
/*    */   private static void appendExplosionTooltip(Consumer<Text> textConsumer, FireworkExplosionComponent explosionComponent, int stars) {
/* 75 */     MutableText mutableText = explosionComponent.shape().getName();
/* 76 */     if (stars == 1) {
/* 77 */       textConsumer.accept(Text.translatable("item.minecraft.firework_rocket.single_star", new Object[] { mutableText }).formatted(Formatting.GRAY));
/*    */     } else {
/* 79 */       textConsumer.accept(Text.translatable("item.minecraft.firework_rocket.multiple_stars", new Object[] { Integer.valueOf(stars), mutableText }).formatted(Formatting.GRAY));
/*    */     } 
/*    */     
/* 82 */     explosionComponent.appendOptionalTooltip(tooltip -> consumer.accept(Text.literal("  ").append(tooltip)));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/FireworksComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/FireworksComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/FireworksComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/FireworksComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/FireworksComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/FireworksComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int flightDuration() {
/*    */     return this.flightDuration;
/*    */   }
/*    */   
/*    */   public List<FireworkExplosionComponent> explosions() {
/*    */     return this.explosions;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\FireworksComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */