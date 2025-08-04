/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class BlockEntityBlockStateFix extends ChoiceFix {
/*    */   public BlockEntityBlockStateFix(Schema schema, boolean bl) {
/* 14 */     super(schema, bl, "BlockEntityBlockStateFix", TypeReferences.BLOCK_ENTITY, "minecraft:piston");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 19 */     Type<?> type = getOutputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:piston");
/* 20 */     Type<?> type2 = type.findFieldType("blockState");
/* 21 */     OpticFinder<?> opticFinder = DSL.fieldFinder("blockState", type2);
/* 22 */     Dynamic<?> dynamic = (Dynamic)inputTyped.get(DSL.remainderFinder());
/* 23 */     int i = dynamic.get("blockId").asInt(0);
/* 24 */     dynamic = dynamic.remove("blockId");
/* 25 */     int j = dynamic.get("blockData").asInt(0) & 0xF;
/* 26 */     dynamic = dynamic.remove("blockData");
/* 27 */     Dynamic<?> dynamic2 = BlockStateFlattening.lookupState(i << 4 | j);
/* 28 */     Typed<?> typed = (Typed)type.pointTyped(inputTyped.getOps()).orElseThrow(() -> new IllegalStateException("Could not create new piston block entity."));
/*    */ 
/*    */ 
/*    */     
/* 32 */     return typed.set(DSL.remainderFinder(), dynamic).set(opticFinder, (Typed)((Pair)type2.readTyped(dynamic2).result().orElseThrow(() -> new IllegalStateException("Could not parse newly created block state tag."))).getFirst());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockEntityBlockStateFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */