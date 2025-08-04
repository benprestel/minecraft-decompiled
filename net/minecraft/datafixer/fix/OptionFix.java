/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class OptionFix extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   public OptionFix(Schema outputSchema, boolean changesType, String name, String oldName, String newName) {
/* 15 */     super(outputSchema, changesType);
/* 16 */     this.name = name;
/* 17 */     this.oldName = oldName;
/* 18 */     this.newName = newName;
/*    */   }
/*    */   private final String oldName; private final String newName;
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 23 */     return fixTypeEverywhereTyped(this.name, getInputSchema().getType(TypeReferences.OPTIONS), optionsTyped -> optionsTyped.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\OptionFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */