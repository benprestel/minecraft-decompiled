/*    */ package net.minecraft.entity.player;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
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
/*    */ public final class Packed
/*    */   extends Record
/*    */ {
/*    */   final boolean invulnerable;
/*    */   final boolean flying;
/*    */   final boolean mayFly;
/*    */   final boolean instabuild;
/*    */   final boolean mayBuild;
/*    */   final float flyingSpeed;
/*    */   final float walkingSpeed;
/*    */   public static final Codec<Packed> CODEC;
/*    */   
/*    */   public Packed(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, float f, float g) {
/*    */     this.invulnerable = bl;
/*    */     this.flying = bl2;
/*    */     this.mayFly = bl3;
/*    */     this.instabuild = bl4;
/*    */     this.mayBuild = bl5;
/*    */     this.flyingSpeed = f;
/*    */     this.walkingSpeed = g;
/*    */   }
/*    */   
/*    */   static {
/* 54 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.fieldOf("invulnerable").orElse(Boolean.valueOf(false)).forGetter(Packed::invulnerable), (App)Codec.BOOL.fieldOf("flying").orElse(Boolean.valueOf(false)).forGetter(Packed::flying), (App)Codec.BOOL.fieldOf("mayfly").orElse(Boolean.valueOf(false)).forGetter(Packed::mayFly), (App)Codec.BOOL.fieldOf("instabuild").orElse(Boolean.valueOf(false)).forGetter(Packed::instabuild), (App)Codec.BOOL.fieldOf("mayBuild").orElse(Boolean.valueOf(true)).forGetter(Packed::mayBuild), (App)Codec.FLOAT.fieldOf("flySpeed").orElse(Float.valueOf(0.05F)).forGetter(Packed::flyingSpeed), (App)Codec.FLOAT.fieldOf("walkSpeed").orElse(Float.valueOf(0.1F)).forGetter(Packed::walkingSpeed)).apply((Applicative)instance, Packed::new));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/player/PlayerAbilities$Packed;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/player/PlayerAbilities$Packed;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/player/PlayerAbilities$Packed;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/player/PlayerAbilities$Packed;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/player/PlayerAbilities$Packed;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/player/PlayerAbilities$Packed;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public boolean invulnerable() {
/*    */     return this.invulnerable;
/*    */   }
/*    */   
/*    */   public boolean flying() {
/*    */     return this.flying;
/*    */   }
/*    */   
/*    */   public boolean mayFly() {
/*    */     return this.mayFly;
/*    */   }
/*    */   
/*    */   public boolean instabuild() {
/*    */     return this.instabuild;
/*    */   }
/*    */   
/*    */   public boolean mayBuild() {
/*    */     return this.mayBuild;
/*    */   }
/*    */   
/*    */   public float flyingSpeed() {
/*    */     return this.flyingSpeed;
/*    */   }
/*    */   
/*    */   public float walkingSpeed() {
/*    */     return this.walkingSpeed;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\PlayerAbilities$Packed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */