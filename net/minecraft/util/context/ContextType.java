/*    */ package net.minecraft.util.context;
/*    */ 
/*    */ import com.google.common.base.Joiner;
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Collection;
/*    */ import java.util.Set;
/*    */ 
/*    */ public class ContextType {
/*    */   private final Set<ContextParameter<?>> required;
/*    */   
/*    */   ContextType(Set<ContextParameter<?>> required, Set<ContextParameter<?>> allowed) {
/* 12 */     this.required = Set.copyOf(required);
/* 13 */     this.allowed = Set.copyOf((Collection<? extends ContextParameter<?>>)Sets.union(required, allowed));
/*    */   }
/*    */   private final Set<ContextParameter<?>> allowed;
/*    */   public Set<ContextParameter<?>> getRequired() {
/* 17 */     return this.required;
/*    */   }
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowed() {
/* 21 */     return this.allowed;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 26 */     return "[" + Joiner.on(", ").join(this.allowed.stream().map(parameter -> (this.required.contains(parameter) ? "!" : "") + (this.required.contains(parameter) ? "!" : "")).iterator()) + "]";
/*    */   }
/*    */   
/*    */   public static class Builder
/*    */   {
/*    */     private final Set<ContextParameter<?>> required = Sets.newIdentityHashSet();
/*    */     private final Set<ContextParameter<?>> allowed = Sets.newIdentityHashSet();
/*    */     
/*    */     public Builder require(ContextParameter<?> parameter) {
/* 35 */       if (this.allowed.contains(parameter)) {
/* 36 */         throw new IllegalArgumentException("Parameter " + String.valueOf(parameter.getId()) + " is already optional");
/*    */       }
/* 38 */       this.required.add(parameter);
/* 39 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public Builder allow(ContextParameter<?> parameter) {
/* 44 */       if (this.required.contains(parameter)) {
/* 45 */         throw new IllegalArgumentException("Parameter " + String.valueOf(parameter.getId()) + " is already required");
/*    */       }
/* 47 */       this.allowed.add(parameter);
/* 48 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public ContextType build() {
/* 53 */       return new ContextType(this.required, this.allowed);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\context\ContextType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */