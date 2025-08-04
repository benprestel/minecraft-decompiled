/*    */ package net.minecraft.component;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Set;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ class null
/*    */   implements ComponentMap
/*    */ {
/*    */   null(ComponentMap componentMap, ComponentMap componentMap2) {}
/*    */   
/*    */   @Nullable
/*    */   public <T> T get(ComponentType<? extends T> type) {
/* 71 */     T object = this.field_51459.get(type);
/* 72 */     return (object != null) ? object : this.field_51460.get(type);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ComponentType<?>> getTypes() {
/* 77 */     return (Set<ComponentType<?>>)Sets.union(this.field_51460.getTypes(), this.field_51459.getTypes());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentMap$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */