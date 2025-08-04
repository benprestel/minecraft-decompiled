/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class AreaEffectCloudPotionFix extends ChoiceFix {
/*    */   public AreaEffectCloudPotionFix(Schema outputSchema) {
/* 12 */     super(outputSchema, false, "AreaEffectCloudPotionFix", TypeReferences.ENTITY, "minecraft:area_effect_cloud");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 17 */     return inputTyped.update(DSL.remainderFinder(), this::update);
/*    */   }
/*    */   
/*    */   private <T> Dynamic<T> update(Dynamic<T> areaEffectCloudDynamic) {
/* 21 */     Optional<Dynamic<T>> optional = areaEffectCloudDynamic.get("Color").result();
/* 22 */     Optional<Dynamic<T>> optional2 = areaEffectCloudDynamic.get("effects").result();
/* 23 */     Optional<Dynamic<T>> optional3 = areaEffectCloudDynamic.get("Potion").result();
/* 24 */     areaEffectCloudDynamic = areaEffectCloudDynamic.remove("Color").remove("effects").remove("Potion");
/* 25 */     if (optional.isEmpty() && optional2.isEmpty() && optional3.isEmpty()) {
/* 26 */       return areaEffectCloudDynamic;
/*    */     }
/* 28 */     Dynamic<T> dynamic = areaEffectCloudDynamic.emptyMap();
/* 29 */     if (optional.isPresent()) {
/* 30 */       dynamic = dynamic.set("custom_color", optional.get());
/*    */     }
/*    */     
/* 33 */     if (optional2.isPresent()) {
/* 34 */       dynamic = dynamic.set("custom_effects", optional2.get());
/*    */     }
/*    */     
/* 37 */     if (optional3.isPresent()) {
/* 38 */       dynamic = dynamic.set("potion", optional3.get());
/*    */     }
/*    */     
/* 41 */     return areaEffectCloudDynamic.set("potion_contents", dynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AreaEffectCloudPotionFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */