/*    */ package net.minecraft.predicate;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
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
/*    */ public class Builder
/*    */ {
/* 39 */   private Optional<RegistryEntryList<Fluid>> tag = Optional.empty(); private Optional<StatePredicate> state = Optional.empty();
/*    */   
/*    */   public static Builder create() {
/* 42 */     return new Builder();
/*    */   }
/*    */   
/*    */   public Builder fluid(Fluid fluid) {
/* 46 */     this.tag = Optional.of(RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)fluid.getRegistryEntry() }));
/* 47 */     return this;
/*    */   }
/*    */   
/*    */   public Builder tag(RegistryEntryList<Fluid> tag) {
/* 51 */     this.tag = Optional.of(tag);
/* 52 */     return this;
/*    */   }
/*    */   
/*    */   public Builder state(StatePredicate state) {
/* 56 */     this.state = Optional.of(state);
/* 57 */     return this;
/*    */   }
/*    */   
/*    */   public FluidPredicate build() {
/* 61 */     return new FluidPredicate(this.tag, this.state);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\FluidPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */