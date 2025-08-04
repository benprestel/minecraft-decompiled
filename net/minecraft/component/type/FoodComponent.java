/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.HungerConstants;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class FoodComponent extends Record implements Consumable {
/*    */   private final int nutrition;
/*    */   private final float saturation;
/* 24 */   public static final PacketCodec<RegistryByteBuf, FoodComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, FoodComponent::nutrition, PacketCodecs.FLOAT, FoodComponent::saturation, PacketCodecs.BOOLEAN, FoodComponent::canAlwaysEat, FoodComponent::new); private final boolean canAlwaysEat; public static final Codec<FoodComponent> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.fieldOf("nutrition").forGetter(FoodComponent::nutrition), (App)Codec.FLOAT.fieldOf("saturation").forGetter(FoodComponent::saturation), (App)Codec.BOOL.optionalFieldOf("can_always_eat", Boolean.valueOf(false)).forGetter(FoodComponent::canAlwaysEat)).apply((Applicative)instance, FoodComponent::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean canAlwaysEat() {
/*    */     return this.canAlwaysEat;
/*    */   }
/*    */ 
/*    */   
/*    */   public float saturation() {
/*    */     return this.saturation;
/*    */   }
/*    */ 
/*    */   
/*    */   public int nutrition() {
/*    */     return this.nutrition;
/*    */   }
/*    */   
/*    */   public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) {
/* 43 */     Random random = user.getRandom();
/* 44 */     world.playSound(null, user.getX(), user.getY(), user.getZ(), (SoundEvent)consumable.sound().value(), SoundCategory.NEUTRAL, 1.0F, random.nextTriangular(1.0F, 0.4F));
/* 45 */     if (user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user;
/* 46 */       playerEntity.getHungerManager().eat(this);
/* 47 */       world.playSound(null, playerEntity.getX(), playerEntity.getY(), playerEntity.getZ(), SoundEvents.ENTITY_PLAYER_BURP, SoundCategory.PLAYERS, 0.5F, MathHelper.nextBetween(random, 0.9F, 1.0F)); }
/*    */   
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/FoodComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/FoodComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/FoodComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/FoodComponent;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/FoodComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/FoodComponent;
/*    */   }
/*    */   
/*    */   public FoodComponent(int nutrition, float saturation, boolean canAlwaysEat) {
/*    */     this.nutrition = nutrition;
/*    */     this.saturation = saturation;
/*    */     this.canAlwaysEat = canAlwaysEat;
/*    */   }
/*    */   
/*    */   public static class Builder { private int nutrition;
/*    */     private float saturationModifier;
/*    */     private boolean canAlwaysEat;
/*    */     
/*    */     public Builder nutrition(int nutrition) {
/* 73 */       this.nutrition = nutrition;
/* 74 */       return this;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public Builder saturationModifier(float saturationModifier) {
/* 85 */       this.saturationModifier = saturationModifier;
/* 86 */       return this;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public Builder alwaysEdible() {
/* 93 */       this.canAlwaysEat = true;
/* 94 */       return this;
/*    */     }
/*    */     
/*    */     public FoodComponent build() {
/* 98 */       float f = HungerConstants.calculateSaturation(this.nutrition, this.saturationModifier);
/* 99 */       return new FoodComponent(this.nutrition, f, this.canAlwaysEat);
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\FoodComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */