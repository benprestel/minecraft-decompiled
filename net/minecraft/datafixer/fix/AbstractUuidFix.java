/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Arrays;
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public abstract class AbstractUuidFix
/*    */   extends DataFix {
/*    */   protected DSL.TypeReference typeReference;
/*    */   
/*    */   public AbstractUuidFix(Schema outputSchema, DSL.TypeReference typeReference) {
/* 19 */     super(outputSchema, false);
/* 20 */     this.typeReference = typeReference;
/*    */   }
/*    */   
/*    */   protected Typed<?> updateTyped(Typed<?> typed, String name, Function<Dynamic<?>, Dynamic<?>> updater) {
/* 24 */     Type<?> type = getInputSchema().getChoiceType(this.typeReference, name);
/* 25 */     Type<?> type2 = getOutputSchema().getChoiceType(this.typeReference, name);
/* 26 */     return typed.updateTyped(DSL.namedChoice(name, type), type2, typed -> typed.update(DSL.remainderFinder(), function));
/*    */   }
/*    */   
/*    */   protected static Optional<Dynamic<?>> updateStringUuid(Dynamic<?> dynamic, String oldKey, String newKey) {
/* 30 */     return createArrayFromStringUuid(dynamic, oldKey).map(dynamic2 -> dynamic.remove(string).set(string2, dynamic2));
/*    */   }
/*    */   
/*    */   protected static Optional<Dynamic<?>> updateCompoundUuid(Dynamic<?> dynamic, String oldKey, String newKey) {
/* 34 */     return dynamic.get(oldKey).result().flatMap(AbstractUuidFix::createArrayFromCompoundUuid).map(dynamic2 -> dynamic.remove(string).set(string2, dynamic2));
/*    */   }
/*    */   
/*    */   protected static Optional<Dynamic<?>> updateRegularMostLeast(Dynamic<?> dynamic, String oldKey, String newKey) {
/* 38 */     String string = oldKey + "Most";
/* 39 */     String string2 = oldKey + "Least";
/* 40 */     return createArrayFromMostLeastTags(dynamic, string, string2).map(dynamic2 -> dynamic.remove(string).remove(string2).set(string3, dynamic2));
/*    */   }
/*    */   
/*    */   protected static Optional<Dynamic<?>> createArrayFromStringUuid(Dynamic<?> dynamic, String key) {
/* 44 */     return dynamic.get(key).result().flatMap(dynamic2 -> {
/*    */           String string = dynamic2.asString(null);
/*    */           if (string != null) {
/*    */             try {
/*    */               UUID uUID = UUID.fromString(string);
/*    */               return createArray(dynamic, uUID.getMostSignificantBits(), uUID.getLeastSignificantBits());
/* 50 */             } catch (IllegalArgumentException illegalArgumentException) {}
/*    */           }
/*    */           return Optional.empty();
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected static Optional<Dynamic<?>> createArrayFromCompoundUuid(Dynamic<?> dynamic) {
/* 59 */     return createArrayFromMostLeastTags(dynamic, "M", "L");
/*    */   }
/*    */   
/*    */   protected static Optional<Dynamic<?>> createArrayFromMostLeastTags(Dynamic<?> dynamic, String mostBitsKey, String leastBitsKey) {
/* 63 */     long l = dynamic.get(mostBitsKey).asLong(0L);
/* 64 */     long m = dynamic.get(leastBitsKey).asLong(0L);
/* 65 */     return (l == 0L || m == 0L) ? Optional.empty() : createArray(dynamic, l, m);
/*    */   }
/*    */   
/*    */   protected static Optional<Dynamic<?>> createArray(Dynamic<?> dynamic, long mostBits, long leastBits) {
/* 69 */     return Optional.of(dynamic.createIntList(Arrays.stream(new int[] { (int)(mostBits >> 32L), (int)mostBits, (int)(leastBits >> 32L), (int)leastBits })));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AbstractUuidFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */