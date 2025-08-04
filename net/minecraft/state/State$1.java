/*    */ package net.minecraft.state;
/*    */ 
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.state.property.Property;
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
/*    */ class null
/*    */   implements Function<Map.Entry<Property<?>, Comparable<?>>, String>
/*    */ {
/*    */   public String apply(@Nullable Map.Entry<Property<?>, Comparable<?>> entry) {
/* 23 */     if (entry == null) {
/* 24 */       return "<NULL>";
/*    */     }
/* 26 */     Property<?> property = entry.getKey();
/* 27 */     return property.getName() + "=" + property.getName();
/*    */   }
/*    */ 
/*    */   
/*    */   private <T extends Comparable<T>> String nameValue(Property<T> property, Comparable<?> value) {
/* 32 */     return property.name(value);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\State$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */