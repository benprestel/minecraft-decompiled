/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.stream.IntStream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class ChunkTicketUnpackPosFix extends DataFix {
/*    */   private static final long field_56614 = 32L;
/*    */   
/*    */   public ChunkTicketUnpackPosFix(Schema outputSchema) {
/* 15 */     super(outputSchema, false);
/*    */   }
/*    */   private static final long field_56615 = 4294967295L;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 20 */     return fixTypeEverywhereTyped("ChunkTicketUnpackPosFix", getInputSchema().getType(TypeReferences.TICKETS_SAVED_DATA), typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkTicketUnpackPosFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */