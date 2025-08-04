/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class ContainerBlockEntityLockPredicateFix extends DataFix {
/*    */   public ContainerBlockEntityLockPredicateFix(Schema outputSchema) {
/* 12 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 17 */     return fixTypeEverywhereTyped("ContainerBlockEntityLockPredicateFix", (Type)getInputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY), ContainerBlockEntityLockPredicateFix::fixLock);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static Typed<?> fixLock(Typed<?> typed) {
/* 23 */     return typed.update(DSL.remainderFinder(), dynamic -> dynamic.renameAndFixField("Lock", "lock", LockComponentPredicateFix::fixLock));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ContainerBlockEntityLockPredicateFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */