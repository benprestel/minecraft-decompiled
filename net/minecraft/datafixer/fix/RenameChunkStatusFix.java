/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class RenameChunkStatusFix
/*    */   extends DataFix {
/*    */   public RenameChunkStatusFix(Schema outputSchema, String name, UnaryOperator<String> mapper) {
/* 19 */     super(outputSchema, false);
/* 20 */     this.name = name;
/* 21 */     this.mapper = mapper;
/*    */   }
/*    */ 
/*    */   
/*    */   private final String name;
/*    */   private final UnaryOperator<String> mapper;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 29 */     return fixTypeEverywhereTyped(this.name, getInputSchema().getType(TypeReferences.CHUNK), typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private <T> Dynamic<T> updateStatus(Dynamic<T> status) {
/* 37 */     Objects.requireNonNull(status); Optional<Dynamic<T>> optional = status.asString().result().map(IdentifierNormalizingSchema::normalize).map(this.mapper).map(status::createString);
/* 38 */     return (Dynamic<T>)DataFixUtils.orElse(optional, status);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RenameChunkStatusFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */