/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class EntityHorseSaddleFix extends ChoiceFix {
/*    */   public EntityHorseSaddleFix(Schema schema, boolean bl) {
/* 16 */     super(schema, bl, "EntityHorseSaddleFix", TypeReferences.ENTITY, "EntityHorse");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 22 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 24 */     Type<?> type = getInputSchema().getTypeRaw(TypeReferences.ITEM_STACK);
/* 25 */     OpticFinder<?> opticFinder2 = DSL.fieldFinder("SaddleItem", type);
/* 26 */     Optional<? extends Typed<?>> optional = inputTyped.getOptionalTyped(opticFinder2);
/* 27 */     Dynamic<?> dynamic = (Dynamic)inputTyped.get(DSL.remainderFinder());
/* 28 */     if (optional.isEmpty() && dynamic.get("Saddle").asBoolean(false)) {
/* 29 */       Typed<?> typed = (Typed)type.pointTyped(inputTyped.getOps()).orElseThrow(IllegalStateException::new);
/* 30 */       typed = typed.set(opticFinder, Pair.of(TypeReferences.ITEM_NAME.typeName(), "minecraft:saddle"));
/* 31 */       Dynamic<?> dynamic2 = dynamic.emptyMap();
/* 32 */       dynamic2 = dynamic2.set("Count", dynamic2.createByte((byte)1));
/* 33 */       dynamic2 = dynamic2.set("Damage", dynamic2.createShort((short)0));
/* 34 */       typed = typed.set(DSL.remainderFinder(), dynamic2);
/* 35 */       dynamic.remove("Saddle");
/* 36 */       return inputTyped.set(opticFinder2, typed).set(DSL.remainderFinder(), dynamic);
/*    */     } 
/* 38 */     return inputTyped;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityHorseSaddleFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */