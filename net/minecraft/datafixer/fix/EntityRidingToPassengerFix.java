/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.datafixers.util.Unit;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntityRidingToPassengerFix extends DataFix {
/*    */   public EntityRidingToPassengerFix(Schema schema, boolean bl) {
/* 22 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 27 */     Schema schema = getInputSchema();
/* 28 */     Schema schema2 = getOutputSchema();
/* 29 */     Type<?> type = schema.getTypeRaw(TypeReferences.ENTITY_TREE);
/* 30 */     Type<?> type2 = schema2.getTypeRaw(TypeReferences.ENTITY_TREE);
/* 31 */     Type<?> type3 = schema.getTypeRaw(TypeReferences.ENTITY);
/* 32 */     return fixEntityTree(schema, schema2, type, type2, type3);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private <OldEntityTree, NewEntityTree, Entity> TypeRewriteRule fixEntityTree(Schema inputSchema, Schema outputSchema, Type<OldEntityTree> inputEntityTreeType, Type<NewEntityTree> outputEntityTreeType, Type<Entity> inputEntityType) {
/* 39 */     Type<Pair<String, Pair<Either<OldEntityTree, Unit>, Entity>>> type = DSL.named(TypeReferences.ENTITY_TREE.typeName(), DSL.and(DSL.optional((Type)DSL.field("Riding", inputEntityTreeType)), inputEntityType));
/*    */ 
/*    */     
/* 42 */     Type<Pair<String, Pair<Either<List<NewEntityTree>, Unit>, Entity>>> type2 = DSL.named(TypeReferences.ENTITY_TREE.typeName(), DSL.and(DSL.optional((Type)DSL.field("Passengers", (Type)DSL.list(outputEntityTreeType))), inputEntityType));
/*    */     
/* 44 */     Type<?> type3 = inputSchema.getType(TypeReferences.ENTITY_TREE);
/* 45 */     Type<?> type4 = outputSchema.getType(TypeReferences.ENTITY_TREE);
/* 46 */     if (!Objects.equals(type3, type))
/* 47 */       throw new IllegalStateException("Old entity type is not what was expected."); 
/* 48 */     if (!type4.equals(type2, true, true)) {
/* 49 */       throw new IllegalStateException("New entity type is not what was expected.");
/*    */     }
/* 51 */     OpticFinder<Pair<String, Pair<Either<OldEntityTree, Unit>, Entity>>> opticFinder = DSL.typeFinder(type);
/* 52 */     OpticFinder<Pair<String, Pair<Either<List<NewEntityTree>, Unit>, Entity>>> opticFinder2 = DSL.typeFinder(type2);
/* 53 */     OpticFinder<NewEntityTree> opticFinder3 = DSL.typeFinder(outputEntityTreeType);
/* 54 */     Type<?> type5 = inputSchema.getType(TypeReferences.PLAYER);
/* 55 */     Type<?> type6 = outputSchema.getType(TypeReferences.PLAYER);
/* 56 */     return TypeRewriteRule.seq(
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 61 */         fixTypeEverywhere("EntityRidingToPassengerFix", type, type2, dynamicOps -> ()), 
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
/* 91 */         writeAndRead("player RootVehicle injecter", type5, type6));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityRidingToPassengerFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */