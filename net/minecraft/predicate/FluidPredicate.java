/*    */ package net.minecraft.predicate;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class FluidPredicate extends Record {
/*    */   private final Optional<RegistryEntryList<Fluid>> fluids;
/*    */   private final Optional<StatePredicate> state;
/*    */   public static final Codec<FluidPredicate> CODEC;
/*    */   
/* 16 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.FLUID).optionalFieldOf("fluids").forGetter(FluidPredicate::fluids), (App)StatePredicate.CODEC.optionalFieldOf("state").forGetter(FluidPredicate::state)).apply((Applicative)instance, FluidPredicate::new)); }
/*    */   
/*    */   public Optional<StatePredicate> state() {
/*    */     return this.state;
/*    */   }
/*    */   public Optional<RegistryEntryList<Fluid>> fluids() {
/*    */     return this.fluids;
/*    */   }
/* 24 */   public boolean test(ServerWorld world, BlockPos pos) { if (!world.isPosLoaded(pos)) {
/* 25 */       return false;
/*    */     }
/* 27 */     FluidState fluidState = world.getFluidState(pos);
/* 28 */     if (this.fluids.isPresent() && !fluidState.isIn(this.fluids.get()))
/* 29 */       return false; 
/* 30 */     return !(this.state.isPresent() && !((StatePredicate)this.state.get()).test(fluidState)); } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/FluidPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/FluidPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/FluidPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/FluidPredicate;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/FluidPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/FluidPredicate;
/*    */   } public FluidPredicate(Optional<RegistryEntryList<Fluid>> optional, Optional<StatePredicate> optional2) {
/*    */     this.fluids = optional;
/*    */     this.state = optional2;
/* 39 */   } public static class Builder { private Optional<RegistryEntryList<Fluid>> tag = Optional.empty(); private Optional<StatePredicate> state = Optional.empty();
/*    */     
/*    */     public static Builder create() {
/* 42 */       return new Builder();
/*    */     }
/*    */     
/*    */     public Builder fluid(Fluid fluid) {
/* 46 */       this.tag = Optional.of(RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)fluid.getRegistryEntry() }));
/* 47 */       return this;
/*    */     }
/*    */     
/*    */     public Builder tag(RegistryEntryList<Fluid> tag) {
/* 51 */       this.tag = Optional.of(tag);
/* 52 */       return this;
/*    */     }
/*    */     
/*    */     public Builder state(StatePredicate state) {
/* 56 */       this.state = Optional.of(state);
/* 57 */       return this;
/*    */     }
/*    */     
/*    */     public FluidPredicate build() {
/* 61 */       return new FluidPredicate(this.tag, this.state);
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\FluidPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */