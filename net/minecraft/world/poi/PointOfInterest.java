/*    */ package net.minecraft.world.poi;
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
/*    */ public class PointOfInterest {
/*    */   private final BlockPos pos;
/*    */   private final RegistryEntry<PointOfInterestType> type;
/*    */   private int freeTickets;
/*    */   private final Runnable updateListener;
/*    */   
/*    */   PointOfInterest(BlockPos pos, RegistryEntry<PointOfInterestType> type, int freeTickets, Runnable updateListener) {
/* 19 */     this.pos = pos.toImmutable();
/* 20 */     this.type = type;
/* 21 */     this.freeTickets = freeTickets;
/* 22 */     this.updateListener = updateListener;
/*    */   }
/*    */   
/*    */   public PointOfInterest(BlockPos pos, RegistryEntry<PointOfInterestType> type, Runnable updateListener) {
/* 26 */     this(pos, type, ((PointOfInterestType)type.value()).ticketCount(), updateListener);
/*    */   }
/*    */   
/*    */   public Serialized toSerialized() {
/* 30 */     return new Serialized(this.pos, this.type, this.freeTickets);
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   @Debug
/*    */   public int getFreeTickets() {
/* 36 */     return this.freeTickets;
/*    */   }
/*    */   
/*    */   protected boolean reserveTicket() {
/* 40 */     if (this.freeTickets <= 0) {
/* 41 */       return false;
/*    */     }
/* 43 */     this.freeTickets--;
/* 44 */     this.updateListener.run();
/* 45 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean releaseTicket() {
/* 50 */     if (this.freeTickets >= ((PointOfInterestType)this.type.value()).ticketCount()) {
/* 51 */       return false;
/*    */     }
/* 53 */     this.freeTickets++;
/* 54 */     this.updateListener.run();
/* 55 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasSpace() {
/* 60 */     return (this.freeTickets > 0);
/*    */   }
/*    */   
/*    */   public boolean isOccupied() {
/* 64 */     return (this.freeTickets != ((PointOfInterestType)this.type.value()).ticketCount());
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 68 */     return this.pos;
/*    */   }
/*    */   
/*    */   public RegistryEntry<PointOfInterestType> getType() {
/* 72 */     return this.type;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 76 */     if (this == o) {
/* 77 */       return true;
/*    */     }
/* 79 */     return (o == null || getClass() != o.getClass()) ? false : Objects.equals(this.pos, ((PointOfInterest)o).pos);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 84 */     return this.pos.hashCode();
/*    */   }
/*    */   public static final class Serialized extends Record { private final BlockPos pos; private final RegistryEntry<PointOfInterestType> poiType;
/*    */     
/*    */     static {
/* 89 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPos.CODEC.fieldOf("pos").forGetter(Serialized::pos), (App)RegistryFixedCodec.of(RegistryKeys.POINT_OF_INTEREST_TYPE).fieldOf("type").forGetter(Serialized::poiType), (App)Codec.INT.fieldOf("free_tickets").orElse(Integer.valueOf(0)).forGetter(Serialized::freeTickets)).apply((Applicative)instance, Serialized::new));
/*    */     }
/*    */     private final int freeTickets; public static final Codec<Serialized> CODEC;
/*    */     
/*    */     public int freeTickets() {
/*    */       return this.freeTickets;
/*    */     }
/*    */     
/*    */     public PointOfInterest toPointOfInterest(Runnable updateListener) {
/* 98 */       return new PointOfInterest(this.pos, this.poiType, this.freeTickets, updateListener);
/*    */     }
/*    */     
/*    */     public RegistryEntry<PointOfInterestType> poiType() {
/*    */       return this.poiType;
/*    */     }
/*    */     
/*    */     public BlockPos pos() {
/*    */       return this.pos;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/poi/PointOfInterest$Serialized;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/world/poi/PointOfInterest$Serialized;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/poi/PointOfInterest$Serialized;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterest$Serialized;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/poi/PointOfInterest$Serialized;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterest$Serialized;
/*    */     }
/*    */     
/*    */     public Serialized(BlockPos blockPos, RegistryEntry<PointOfInterestType> registryEntry, int i) {
/*    */       this.pos = blockPos;
/*    */       this.poiType = registryEntry;
/*    */       this.freeTickets = i;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\poi\PointOfInterest.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */