/*    */ package net.minecraft.predicate.component;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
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
/*    */ public class Builder
/*    */ {
/* 53 */   private ComponentMapPredicate exact = ComponentMapPredicate.EMPTY; private final ImmutableMap.Builder<ComponentPredicate.Type<?>, ComponentPredicate> partial = ImmutableMap.builder();
/*    */   
/*    */   public static Builder create() {
/* 56 */     return new Builder();
/*    */   }
/*    */   
/*    */   public <T extends ComponentPredicate> Builder partial(ComponentPredicate.Type<T> type, T predicate) {
/* 60 */     this.partial.put(type, predicate);
/* 61 */     return this;
/*    */   }
/*    */   
/*    */   public Builder exact(ComponentMapPredicate exact) {
/* 65 */     this.exact = exact;
/* 66 */     return this;
/*    */   }
/*    */   
/*    */   public ComponentsPredicate build() {
/* 70 */     return new ComponentsPredicate(this.exact, (Map<ComponentPredicate.Type<?>, ComponentPredicate>)this.partial.buildOrThrow());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\component\ComponentsPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */