/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class InvalidLockComponentPredicateFix extends ComponentFix {
/*    */   private static final Optional<String> DOUBLE_QUOTES = Optional.of("\"\"");
/*    */   
/*    */   public InvalidLockComponentPredicateFix(Schema outputSchema) {
/* 14 */     super(outputSchema, "InvalidLockComponentPredicateFix", "minecraft:lock");
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected <T> Dynamic<T> fixComponent(Dynamic<T> dynamic) {
/* 20 */     return validateLock(dynamic);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static <T> Dynamic<T> validateLock(Dynamic<T> dynamic) {
/* 25 */     return isLockInvalid(dynamic) ? null : dynamic;
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> boolean isLockInvalid(Dynamic<T> dynamic) {
/* 30 */     return hasMatchingKey(dynamic, "components", componentsDynamic -> hasMatchingKey(componentsDynamic, "minecraft:custom_name", ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> boolean hasMatchingKey(Dynamic<T> dynamic, String key, Predicate<Dynamic<T>> predicate) {
/* 39 */     Optional<Map<Dynamic<T>, Dynamic<T>>> optional = dynamic.getMapValues().result();
/* 40 */     return (optional.isEmpty() || ((Map)optional.get()).size() != 1) ? false : dynamic.get(key).result().filter(predicate).isPresent();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\InvalidLockComponentPredicateFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */