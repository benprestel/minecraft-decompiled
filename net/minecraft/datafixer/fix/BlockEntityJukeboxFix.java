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
/*    */ public class BlockEntityJukeboxFix extends ChoiceFix {
/*    */   public BlockEntityJukeboxFix(Schema schema, boolean bl) {
/* 14 */     super(schema, bl, "BlockEntityJukeboxFix", TypeReferences.BLOCK_ENTITY, "minecraft:jukebox");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 19 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:jukebox");
/* 20 */     Type<?> type2 = type.findFieldType("RecordItem");
/* 21 */     OpticFinder<?> opticFinder = DSL.fieldFinder("RecordItem", type2);
/* 22 */     Dynamic<?> dynamic = (Dynamic)inputTyped.get(DSL.remainderFinder());
/* 23 */     int i = dynamic.get("Record").asInt(0);
/* 24 */     if (i > 0) {
/* 25 */       dynamic.remove("Record");
/* 26 */       String string = ItemInstanceTheFlatteningFix.getItem(ItemIdFix.fromId(i), 0);
/* 27 */       if (string != null) {
/* 28 */         Dynamic<?> dynamic2 = dynamic.emptyMap();
/* 29 */         dynamic2 = dynamic2.set("id", dynamic2.createString(string));
/* 30 */         dynamic2 = dynamic2.set("Count", dynamic2.createByte((byte)1));
/*    */ 
/*    */         
/* 33 */         return inputTyped.set(opticFinder, (Typed)((Pair)type2.readTyped(dynamic2).result().orElseThrow(() -> new IllegalStateException("Could not create record item stack."))).getFirst()).set(DSL.remainderFinder(), dynamic);
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 39 */     return inputTyped;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockEntityJukeboxFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */