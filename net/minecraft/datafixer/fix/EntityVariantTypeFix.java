/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ 
/*    */ public class EntityVariantTypeFix
/*    */   extends ChoiceFix {
/*    */   private final String variantKey;
/*    */   private final IntFunction<String> variantIntToId;
/*    */   
/*    */   public EntityVariantTypeFix(Schema outputSchema, String name, DSL.TypeReference type, String entityId, String variantKey, IntFunction<String> variantIntToId) {
/* 18 */     super(outputSchema, false, name, type, entityId);
/* 19 */     this.variantKey = variantKey;
/* 20 */     this.variantIntToId = variantIntToId;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> updateEntity(Dynamic<T> entityDynamic, String oldVariantKey, String newVariantKey, Function<Dynamic<T>, Dynamic<T>> variantIntToId) {
/* 26 */     return entityDynamic.map(object -> {
/*    */           DynamicOps<T> dynamicOps = dynamic.getOps();
/*    */           Function<T, T> function2 = ();
/*    */           return dynamicOps.get(object, string).map(()).result().orElse(object);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 40 */     return inputTyped.update(DSL.remainderFinder(), entityDynamic -> updateEntity(entityDynamic, this.variantKey, "variant", ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityVariantTypeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */