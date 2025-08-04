/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import java.util.Arrays;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntityProjectileOwnerFix extends DataFix {
/*    */   public EntityProjectileOwnerFix(Schema outputSchema) {
/* 17 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 22 */     Schema schema = getInputSchema();
/* 23 */     return fixTypeEverywhereTyped("EntityProjectileOwner", schema.getType(TypeReferences.ENTITY), this::fixEntities);
/*    */   }
/*    */   
/*    */   private Typed<?> fixEntities(Typed<?> entityTyped) {
/* 27 */     entityTyped = update(entityTyped, "minecraft:egg", this::moveOwnerToArray);
/* 28 */     entityTyped = update(entityTyped, "minecraft:ender_pearl", this::moveOwnerToArray);
/* 29 */     entityTyped = update(entityTyped, "minecraft:experience_bottle", this::moveOwnerToArray);
/* 30 */     entityTyped = update(entityTyped, "minecraft:snowball", this::moveOwnerToArray);
/* 31 */     entityTyped = update(entityTyped, "minecraft:potion", this::moveOwnerToArray);
/* 32 */     entityTyped = update(entityTyped, "minecraft:llama_spit", this::moveNestedOwnerMostLeastToArray);
/* 33 */     entityTyped = update(entityTyped, "minecraft:arrow", this::moveFlatOwnerMostLeastToArray);
/* 34 */     entityTyped = update(entityTyped, "minecraft:spectral_arrow", this::moveFlatOwnerMostLeastToArray);
/* 35 */     return update(entityTyped, "minecraft:trident", this::moveFlatOwnerMostLeastToArray);
/*    */   }
/*    */   
/*    */   private Dynamic<?> moveFlatOwnerMostLeastToArray(Dynamic<?> entityDynamic) {
/* 39 */     long l = entityDynamic.get("OwnerUUIDMost").asLong(0L);
/* 40 */     long m = entityDynamic.get("OwnerUUIDLeast").asLong(0L);
/* 41 */     return insertOwnerUuidArray(entityDynamic, l, m).remove("OwnerUUIDMost").remove("OwnerUUIDLeast");
/*    */   }
/*    */   
/*    */   private Dynamic<?> moveNestedOwnerMostLeastToArray(Dynamic<?> entityDynamic) {
/* 45 */     OptionalDynamic<?> optionalDynamic = entityDynamic.get("Owner");
/* 46 */     long l = optionalDynamic.get("OwnerUUIDMost").asLong(0L);
/* 47 */     long m = optionalDynamic.get("OwnerUUIDLeast").asLong(0L);
/* 48 */     return insertOwnerUuidArray(entityDynamic, l, m).remove("Owner");
/*    */   }
/*    */   
/*    */   private Dynamic<?> moveOwnerToArray(Dynamic<?> entityDynamic) {
/* 52 */     String string = "owner";
/* 53 */     OptionalDynamic<?> optionalDynamic = entityDynamic.get("owner");
/* 54 */     long l = optionalDynamic.get("M").asLong(0L);
/* 55 */     long m = optionalDynamic.get("L").asLong(0L);
/* 56 */     return insertOwnerUuidArray(entityDynamic, l, m).remove("owner");
/*    */   }
/*    */   
/*    */   private Dynamic<?> insertOwnerUuidArray(Dynamic<?> entityDynamic, long most, long least) {
/* 60 */     String string = "OwnerUUID";
/* 61 */     return (most != 0L && least != 0L) ? entityDynamic.set("OwnerUUID", entityDynamic.createIntList(Arrays.stream(makeUuidArray(most, least)))) : entityDynamic;
/*    */   }
/*    */   
/*    */   private static int[] makeUuidArray(long most, long least) {
/* 65 */     return new int[] { (int)(most >> 32L), (int)most, (int)(least >> 32L), (int)least };
/*    */   }
/*    */   
/*    */   private Typed<?> update(Typed<?> entityTyped, String matchId, Function<Dynamic<?>, Dynamic<?>> fixer) {
/* 69 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, matchId);
/* 70 */     Type<?> type2 = getOutputSchema().getChoiceType(TypeReferences.ENTITY, matchId);
/* 71 */     return entityTyped.updateTyped(DSL.namedChoice(matchId, type), type2, typed -> typed.update(DSL.remainderFinder(), function));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityProjectileOwnerFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */