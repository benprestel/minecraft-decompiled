/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class FoodToConsumableFix extends DataFix {
/*    */   public FoodToConsumableFix(Schema schema) {
/* 13 */     super(schema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 18 */     return writeFixAndRead("Food to consumable fix", getInputSchema().getType(TypeReferences.DATA_COMPONENTS), getOutputSchema().getType(TypeReferences.DATA_COMPONENTS), dynamic -> {
/*    */           Optional<? extends Dynamic<?>> optional = dynamic.get("minecraft:food").result();
/*    */           if (optional.isPresent()) {
/*    */             float f = ((Dynamic)optional.get()).get("eat_seconds").asFloat(1.6F);
/*    */             Stream<? extends Dynamic<?>> stream = ((Dynamic)optional.get()).get("effects").asStream();
/*    */             Stream<? extends Dynamic<?>> stream2 = stream.map(());
/*    */             dynamic = Dynamic.copyField(optional.get(), "using_converts_to", dynamic, "minecraft:use_remainder");
/*    */             dynamic = dynamic.set("minecraft:food", ((Dynamic)optional.get()).remove("eat_seconds").remove("effects").remove("using_converts_to"));
/*    */             return dynamic.set("minecraft:consumable", dynamic.emptyMap().set("consume_seconds", dynamic.createFloat(f)).set("on_consume_effects", dynamic.createList(stream2)));
/*    */           } 
/*    */           return dynamic;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\FoodToConsumableFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */