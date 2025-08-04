/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class GameEventRenamesFix
/*    */   extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   public GameEventRenamesFix(Schema outputSchema, String name, DSL.TypeReference typeReference, UnaryOperator<String> renamer) {
/* 20 */     super(outputSchema, false);
/* 21 */     this.name = name;
/* 22 */     this.typeReference = typeReference;
/* 23 */     this.renamer = renamer;
/*    */   }
/*    */   private final DSL.TypeReference typeReference; private final UnaryOperator<String> renamer;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 28 */     Type<Pair<String, String>> type = DSL.named(this.typeReference.typeName(), IdentifierNormalizingSchema.getIdentifierType());
/* 29 */     if (!Objects.equals(type, getInputSchema().getType(this.typeReference))) {
/* 30 */       throw new IllegalStateException("\"" + this.typeReference.typeName() + "\" is not what was expected.");
/*    */     }
/* 32 */     return fixTypeEverywhere(this.name, type, dynamicOps -> ());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\GameEventRenamesFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */