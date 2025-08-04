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
/*    */ public class ChunkDeleteLightFix extends DataFix {
/*    */   public ChunkDeleteLightFix(Schema outputSchema) {
/* 13 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 18 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 19 */     OpticFinder<?> opticFinder = type.findField("sections");
/* 20 */     return fixTypeEverywhereTyped("ChunkDeleteLightFix for " + getOutputSchema().getVersionKey(), type, typed -> {
/*    */           typed = typed.update(DSL.remainderFinder(), ());
/*    */           return typed.updateTyped(opticFinder, ());
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkDeleteLightFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */