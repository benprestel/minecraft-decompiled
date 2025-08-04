/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public final class ChangeItemDamageEnchantmentEffect extends Record implements EnchantmentEntityEffect {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("amount").forGetter(())).apply((Applicative)instance, ChangeItemDamageEnchantmentEffect::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final EnchantmentLevelBasedValue amount;
/*    */   public static final MapCodec<ChangeItemDamageEnchantmentEffect> CODEC;
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 25 */     ItemStack itemStack = context.stack();
/* 26 */     if (itemStack.contains(DataComponentTypes.MAX_DAMAGE) && itemStack.contains(DataComponentTypes.DAMAGE)) {
/* 27 */       LivingEntity livingEntity = context.owner(); ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity, serverPlayerEntity2 = (livingEntity instanceof ServerPlayerEntity) ? serverPlayerEntity : null;
/* 28 */       int i = (int)this.amount.getValue(level);
/* 29 */       itemStack.damage(i, world, serverPlayerEntity2, context.breakCallback());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<ChangeItemDamageEnchantmentEffect> getCodec() {
/* 35 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ChangeItemDamageEnchantmentEffect(EnchantmentLevelBasedValue enchantmentLevelBasedValue) {
/*    */     this.amount = enchantmentLevelBasedValue;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/ChangeItemDamageEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ChangeItemDamageEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/ChangeItemDamageEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ChangeItemDamageEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/ChangeItemDamageEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/ChangeItemDamageEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue amount() {
/*    */     return this.amount;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\ChangeItemDamageEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */