/*    */ package net.minecraft.world.poi;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryFixedCodec;
/*    */ import net.minecraft.util.math.BlockPos;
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
/*    */ public final class Serialized
/*    */   extends Record
/*    */ {
/*    */   private final BlockPos pos;
/*    */   private final RegistryEntry<PointOfInterestType> poiType;
/*    */   private final int freeTickets;
/*    */   public static final Codec<Serialized> CODEC;
/*    */   
/*    */   static {
/* 89 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPos.CODEC.fieldOf("pos").forGetter(Serialized::pos), (App)RegistryFixedCodec.of(RegistryKeys.POINT_OF_INTEREST_TYPE).fieldOf("type").forGetter(Serialized::poiType), (App)Codec.INT.fieldOf("free_tickets").orElse(Integer.valueOf(0)).forGetter(Serialized::freeTickets)).apply((Applicative)instance, Serialized::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public int freeTickets() {
/*    */     return this.freeTickets;
/*    */   }
/*    */   
/*    */   public PointOfInterest toPointOfInterest(Runnable updateListener) {
/* 98 */     return new PointOfInterest(this.pos, this.poiType, this.freeTickets, updateListener);
/*    */   }
/*    */   
/*    */   public RegistryEntry<PointOfInterestType> poiType() {
/*    */     return this.poiType;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/poi/PointOfInterest$Serialized;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/poi/PointOfInterest$Serialized;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/poi/PointOfInterest$Serialized;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterest$Serialized;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/poi/PointOfInterest$Serialized;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterest$Serialized;
/*    */   }
/*    */   
/*    */   public Serialized(BlockPos blockPos, RegistryEntry<PointOfInterestType> registryEntry, int i) {
/*    */     this.pos = blockPos;
/*    */     this.poiType = registryEntry;
/*    */     this.freeTickets = i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\poi\PointOfInterest$Serialized.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */