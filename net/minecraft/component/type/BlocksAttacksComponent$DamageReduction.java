/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ public final class DamageReduction
/*     */   extends Record
/*     */ {
/*     */   private final float horizontalBlockingAngle;
/*     */   private final Optional<RegistryEntryList<DamageType>> type;
/*     */   private final float base;
/*     */   private final float factor;
/*     */   public static final Codec<DamageReduction> CODEC;
/* 138 */   public static final PacketCodec<RegistryByteBuf, DamageReduction> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, DamageReduction::horizontalBlockingAngle, PacketCodecs.registryEntryList(RegistryKeys.DAMAGE_TYPE).collect(PacketCodecs::optional), DamageReduction::type, PacketCodecs.FLOAT, DamageReduction::base, PacketCodecs.FLOAT, DamageReduction::factor, DamageReduction::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.POSITIVE_FLOAT.optionalFieldOf("horizontal_blocking_angle", Float.valueOf(90.0F)).forGetter(DamageReduction::horizontalBlockingAngle), (App)RegistryCodecs.entryList(RegistryKeys.DAMAGE_TYPE).optionalFieldOf("type").forGetter(DamageReduction::type), (App)Codec.FLOAT.fieldOf("base").forGetter(DamageReduction::base), (App)Codec.FLOAT.fieldOf("factor").forGetter(DamageReduction::factor)).apply((Applicative)instance, DamageReduction::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float factor() {
/*     */     return this.factor;
/*     */   }
/*     */ 
/*     */   
/*     */   public float base() {
/*     */     return this.base;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntryList<DamageType>> type() {
/*     */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getReductionAmount(DamageSource source, float damage, double angle) {
/* 159 */     if (angle > (0.017453292F * this.horizontalBlockingAngle)) {
/* 160 */       return 0.0F;
/*     */     }
/* 162 */     if (this.type.isPresent() && !((RegistryEntryList)this.type.get()).contains(source.getTypeRegistryEntry()))
/* 163 */       return 0.0F; 
/* 164 */     return MathHelper.clamp(this.base + this.factor * damage, 0.0F, damage);
/*     */   }
/*     */   
/*     */   public float horizontalBlockingAngle() {
/*     */     return this.horizontalBlockingAngle;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;
/*     */   }
/*     */   
/*     */   public DamageReduction(float f, Optional<RegistryEntryList<DamageType>> optional, float g, float h) {
/*     */     this.horizontalBlockingAngle = f;
/*     */     this.type = optional;
/*     */     this.base = g;
/*     */     this.factor = h;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BlocksAttacksComponent$DamageReduction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */