/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Supplier;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RemoveFeatureTogglesFix extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   public RemoveFeatureTogglesFix(Schema outputSchema, String name, Set<String> featureToggleIds) {
/* 21 */     super(outputSchema, false);
/* 22 */     this.name = name;
/* 23 */     this.featureToggleIds = featureToggleIds;
/*    */   }
/*    */   private final Set<String> featureToggleIds;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 28 */     return fixTypeEverywhereTyped(this.name, getInputSchema().getType(TypeReferences.LIGHTWEIGHT_LEVEL), levelTyped -> levelTyped.update(DSL.remainderFinder(), this::removeFeatureToggles));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private <T> Dynamic<T> removeFeatureToggles(Dynamic<T> dynamic) {
/* 36 */     List<Dynamic<T>> list = (List<Dynamic<T>>)dynamic.get("removed_features").asStream().collect(Collectors.toCollection(java.util.ArrayList::new));
/*    */     
/* 38 */     Dynamic<T> dynamic2 = dynamic.update("enabled_features", enabledFeatures -> {
/*    */           Objects.requireNonNull(dynamic);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/*    */           return (Dynamic)DataFixUtils.orElse(enabledFeatures.asStreamOpt().result().map(()).map(dynamic::createList), enabledFeatures);
/*    */         });
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 52 */     if (!list.isEmpty()) {
/* 53 */       dynamic2 = dynamic2.set("removed_features", dynamic.createList(list.stream()));
/*    */     }
/*    */     
/* 56 */     return dynamic2;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RemoveFeatureTogglesFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */