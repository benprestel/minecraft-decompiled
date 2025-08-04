/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class OminousBottleAmplifierComponent
/*    */   extends Record
/*    */   implements Consumable, TooltipAppender
/*    */ {
/*    */   private final int value;
/*    */   public static final int DURATION = 120000;
/*    */   public static final int MIN_VALUE = 0;
/*    */   
/*    */   public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) {
/* 33 */     user.addStatusEffect(new StatusEffectInstance(StatusEffects.BAD_OMEN, 120000, this.value, false, false, true));
/*    */   } public static final int MAX_VALUE = 4; public static final Codec<OminousBottleAmplifierComponent> CODEC = Codecs.rangedInt(0, 4).xmap(OminousBottleAmplifierComponent::new, OminousBottleAmplifierComponent::value); public static final PacketCodec<RegistryByteBuf, OminousBottleAmplifierComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, OminousBottleAmplifierComponent::value, OminousBottleAmplifierComponent::new); public OminousBottleAmplifierComponent(int i) {
/*    */     this.value = i;
/*    */   }
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 38 */     List<StatusEffectInstance> list = List.of(new StatusEffectInstance(StatusEffects.BAD_OMEN, 120000, this.value, false, false, true));
/* 39 */     PotionContentsComponent.buildTooltip(list, textConsumer, 1.0F, context.getUpdateTickRate());
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/OminousBottleAmplifierComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/OminousBottleAmplifierComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/OminousBottleAmplifierComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/OminousBottleAmplifierComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/OminousBottleAmplifierComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/OminousBottleAmplifierComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\OminousBottleAmplifierComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */