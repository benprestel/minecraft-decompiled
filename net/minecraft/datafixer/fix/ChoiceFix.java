/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ 
/*    */ public abstract class ChoiceFix
/*    */   extends DataFix {
/*    */   private final String name;
/*    */   protected final String choiceName;
/*    */   protected final DSL.TypeReference type;
/*    */   
/*    */   public ChoiceFix(Schema outputSchema, boolean changesType, String name, DSL.TypeReference type, String choiceName) {
/* 17 */     super(outputSchema, changesType);
/* 18 */     this.name = name;
/* 19 */     this.type = type;
/* 20 */     this.choiceName = choiceName;
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 25 */     OpticFinder<?> opticFinder = DSL.namedChoice(this.choiceName, getInputSchema().getChoiceType(this.type, this.choiceName));
/* 26 */     return fixTypeEverywhereTyped(this.name, getInputSchema().getType(this.type), getOutputSchema().getType(this.type), typed -> typed.updateTyped(opticFinder, getOutputSchema().getChoiceType(this.type, this.choiceName), this::transform));
/*    */   }
/*    */   
/*    */   protected abstract Typed<?> transform(Typed<?> paramTyped);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChoiceFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */