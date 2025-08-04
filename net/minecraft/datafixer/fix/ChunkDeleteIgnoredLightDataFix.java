/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class ChunkDeleteIgnoredLightDataFix extends DataFix {
/*    */   public ChunkDeleteIgnoredLightDataFix(Schema outputSchema) {
/* 13 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 18 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 19 */     OpticFinder<?> opticFinder = type.findField("sections");
/* 20 */     return fixTypeEverywhereTyped("ChunkDeleteIgnoredLightDataFix", type, typed -> {
/*    */           boolean bl = ((Dynamic)typed.get(DSL.remainderFinder())).get("isLightOn").asBoolean(false);
/*    */           return !bl ? typed.updateTyped(opticFinder, ()) : typed;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkDeleteIgnoredLightDataFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */