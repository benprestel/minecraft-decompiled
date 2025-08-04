/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class TippedArrowPotionToItemFix extends ChoiceWriteReadFix {
/*    */   public TippedArrowPotionToItemFix(Schema outputSchema) {
/* 10 */     super(outputSchema, false, "TippedArrowPotionToItemFix", TypeReferences.ENTITY, "minecraft:arrow");
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> transform(Dynamic<T> data) {
/* 15 */     Optional<Dynamic<T>> optional = data.get("Potion").result();
/* 16 */     Optional<Dynamic<T>> optional2 = data.get("custom_potion_effects").result();
/* 17 */     Optional<Dynamic<T>> optional3 = data.get("Color").result();
/* 18 */     if (optional.isEmpty() && optional2.isEmpty() && optional3.isEmpty())
/* 19 */       return data; 
/* 20 */     return data.remove("Potion").remove("custom_potion_effects").remove("Color").update("item", itemDynamic -> {
/*    */           Dynamic<?> dynamic = itemDynamic.get("tag").orElseEmptyMap();
/*    */           if (optional.isPresent())
/*    */             dynamic = dynamic.set("Potion", optional.get()); 
/*    */           if (optional2.isPresent())
/*    */             dynamic = dynamic.set("custom_potion_effects", optional2.get()); 
/*    */           if (optional3.isPresent())
/*    */             dynamic = dynamic.set("CustomPotionColor", optional3.get()); 
/*    */           return itemDynamic.set("tag", dynamic);
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\TippedArrowPotionToItemFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */