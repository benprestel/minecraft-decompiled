/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class TextComponentStringyFlagsFix extends DataFix {
/*    */   public TextComponentStringyFlagsFix(Schema outputSchema) {
/* 15 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 20 */     Type<Pair<String, Either<?, Pair<?, Pair<?, Pair<?, Dynamic<?>>>>>>> type = getInputSchema().getType(TypeReferences.TEXT_COMPONENT);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 25 */     return fixTypeEverywhere("TextComponentStringyFlagsFix", type, dynamicOps -> ());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> method_66136(Dynamic<T> dynamic) {
/* 44 */     Optional<String> optional = dynamic.asString().result();
/* 45 */     return optional.isPresent() ? dynamic.createBoolean(Boolean.parseBoolean(optional.get())) : dynamic;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\TextComponentStringyFlagsFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */