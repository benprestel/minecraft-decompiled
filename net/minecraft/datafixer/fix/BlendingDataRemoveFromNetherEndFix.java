/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class BlendingDataRemoveFromNetherEndFix extends DataFix {
/*    */   public BlendingDataRemoveFromNetherEndFix(Schema outputSchema) {
/* 14 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 19 */     Type<?> type = getOutputSchema().getType(TypeReferences.CHUNK);
/* 20 */     return fixTypeEverywhereTyped("BlendingDataRemoveFromNetherEndFix", type, typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Dynamic<?> removeInapplicableBlendingData(Dynamic<?> chunk, OptionalDynamic<?> context) {
/* 28 */     boolean bl = "minecraft:overworld".equals(context.get("dimension").asString().result().orElse(""));
/* 29 */     return bl ? chunk : chunk.remove("blending_data");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlendingDataRemoveFromNetherEndFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */