/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RenameBlockEntityFix extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   private RenameBlockEntityFix(Schema outputSchema, String name, UnaryOperator<String> renamer) {
/* 15 */     super(outputSchema, true);
/* 16 */     this.name = name;
/* 17 */     this.renamer = renamer;
/*    */   }
/*    */   private final UnaryOperator<String> renamer;
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 22 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY);
/* 23 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType2 = getOutputSchema().findChoiceType(TypeReferences.BLOCK_ENTITY);
/* 24 */     return fixTypeEverywhere(this.name, (Type)taggedChoiceType, (Type)taggedChoiceType2, ops -> ());
/*    */   }
/*    */   
/*    */   public static DataFix create(Schema outputSchema, String name, UnaryOperator<String> renamer) {
/* 28 */     return new RenameBlockEntityFix(outputSchema, name, renamer);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RenameBlockEntityFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */