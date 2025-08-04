/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ 
/*    */ public final class LodestoneTrackerComponent extends Record {
/*    */   private final Optional<GlobalPos> target;
/*    */   private final boolean tracked;
/*    */   public static final Codec<LodestoneTrackerComponent> CODEC;
/* 16 */   public static final PacketCodec<ByteBuf, LodestoneTrackerComponent> PACKET_CODEC = PacketCodec.tuple(GlobalPos.PACKET_CODEC.collect(PacketCodecs::optional), LodestoneTrackerComponent::target, PacketCodecs.BOOLEAN, LodestoneTrackerComponent::tracked, LodestoneTrackerComponent::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)GlobalPos.CODEC.optionalFieldOf("target").forGetter(LodestoneTrackerComponent::target), (App)Codec.BOOL.optionalFieldOf("tracked", Boolean.valueOf(true)).forGetter(LodestoneTrackerComponent::tracked)).apply((Applicative)instance, LodestoneTrackerComponent::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean tracked() {
/*    */     return this.tracked;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<GlobalPos> target() {
/*    */     return this.target;
/*    */   }
/*    */ 
/*    */   
/*    */   public LodestoneTrackerComponent forWorld(ServerWorld world) {
/* 31 */     if (!this.tracked || this.target.isEmpty())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 41 */       return this; }  if (((GlobalPos)this.target.get()).dimension() != world.getRegistryKey()) return this;  BlockPos blockPos = ((GlobalPos)this.target.get()).pos(); if (!world.isInBuildLimit(blockPos) || !world.getPointOfInterestStorage().hasTypeAt(PointOfInterestTypes.LODESTONE, blockPos)) return new LodestoneTrackerComponent(Optional.empty(), true);  return this;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/LodestoneTrackerComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/LodestoneTrackerComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/LodestoneTrackerComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/LodestoneTrackerComponent;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/LodestoneTrackerComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/LodestoneTrackerComponent;
/*    */   }
/*    */   
/*    */   public LodestoneTrackerComponent(Optional<GlobalPos> optional, boolean bl) {
/*    */     this.target = optional;
/*    */     this.tracked = bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\LodestoneTrackerComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */