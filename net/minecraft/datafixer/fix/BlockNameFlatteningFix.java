/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class BlockNameFlatteningFix extends DataFix {
/*    */   public BlockNameFlatteningFix(Schema schema, boolean bl) {
/* 16 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 21 */     Type<?> type = getInputSchema().getType(TypeReferences.BLOCK_NAME);
/* 22 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.BLOCK_NAME);
/*    */     
/* 24 */     Type<Pair<String, Either<Integer, String>>> type3 = DSL.named(TypeReferences.BLOCK_NAME.typeName(), DSL.or(DSL.intType(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 26 */     Type<Pair<String, String>> type4 = DSL.named(TypeReferences.BLOCK_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType());
/* 27 */     if (!Objects.equals(type, type3) || !Objects.equals(type2, type4))
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 37 */       throw new IllegalStateException("Expected and actual types don't match.");
/*    */     }
/*    */     return fixTypeEverywhere("BlockNameFlatteningFix", type3, type4, dynamicOps -> ());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockNameFlatteningFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */