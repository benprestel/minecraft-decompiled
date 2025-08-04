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
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public abstract class BlockPropertyRenameFix
/*    */   extends DataFix {
/*    */   public BlockPropertyRenameFix(Schema outputSchema, String name) {
/* 16 */     super(outputSchema, false);
/* 17 */     this.name = name;
/*    */   }
/*    */   
/*    */   private final String name;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 23 */     return fixTypeEverywhereTyped(this.name, getInputSchema().getType(TypeReferences.BLOCK_STATE), typed -> typed.update(DSL.remainderFinder(), this::fix));
/*    */   }
/*    */ 
/*    */   
/*    */   private Dynamic<?> fix(Dynamic<?> blockState) {
/* 28 */     Optional<String> optional = blockState.get("Name").asString().result().map(IdentifierNormalizingSchema::normalize);
/* 29 */     if (optional.isPresent() && shouldFix(optional.get()))
/* 30 */       return blockState.update("Properties", properties -> fix(optional.get(), properties)); 
/* 31 */     return blockState;
/*    */   }
/*    */   
/*    */   protected abstract boolean shouldFix(String paramString);
/*    */   
/*    */   protected abstract <T> Dynamic<T> fix(String paramString, Dynamic<T> paramDynamic);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockPropertyRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */