/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class CarvingStepRemoveFix extends DataFix {
/*    */   public CarvingStepRemoveFix(Schema outputSchema) {
/* 14 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 19 */     return fixTypeEverywhereTyped("CarvingStepRemoveFix", getInputSchema().getType(TypeReferences.CHUNK), CarvingStepRemoveFix::removeCarvingMasks);
/*    */   }
/*    */   
/*    */   private static Typed<?> removeCarvingMasks(Typed<?> typed) {
/* 23 */     return typed.update(DSL.remainderFinder(), dynamic -> {
/*    */           Dynamic<?> dynamic2 = dynamic;
/*    */           Optional<? extends Dynamic<?>> optional = dynamic2.get("CarvingMasks").result();
/*    */           if (optional.isPresent()) {
/*    */             Optional<? extends Dynamic<?>> optional2 = ((Dynamic)optional.get()).get("AIR").result();
/*    */             if (optional2.isPresent())
/*    */               dynamic2 = dynamic2.set("carving_mask", optional2.get()); 
/*    */           } 
/*    */           return dynamic2.remove("CarvingMasks");
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\CarvingStepRemoveFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */