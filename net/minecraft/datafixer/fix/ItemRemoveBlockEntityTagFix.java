/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.List;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class ItemRemoveBlockEntityTagFix
/*    */   extends DataFix {
/*    */   public ItemRemoveBlockEntityTagFix(Schema outputSchema, Set<String> itemIds) {
/* 21 */     super(outputSchema, true);
/* 22 */     this.itemIds = itemIds;
/*    */   }
/*    */   private final Set<String> itemIds;
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 27 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 28 */     OpticFinder<?> opticFinder = type.findField("tag");
/* 29 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("BlockEntityTag");
/* 30 */     Type<?> type2 = getInputSchema().getType(TypeReferences.ENTITY);
/*    */     
/* 32 */     OpticFinder<?> opticFinder3 = DSL.namedChoice("minecraft:falling_block", getInputSchema().getChoiceType(TypeReferences.ENTITY, "minecraft:falling_block"));
/*    */     
/* 34 */     OpticFinder<?> opticFinder4 = opticFinder3.type().findField("TileEntityData");
/* 35 */     Type<?> type3 = getInputSchema().getType(TypeReferences.STRUCTURE);
/* 36 */     OpticFinder<?> opticFinder5 = type3.findField("blocks");
/* 37 */     OpticFinder<?> opticFinder6 = DSL.typeFinder(((List.ListType)opticFinder5.type()).getElement());
/* 38 */     OpticFinder<?> opticFinder7 = opticFinder6.type().findField("nbt");
/* 39 */     OpticFinder<String> opticFinder8 = DSL.fieldFinder("id", IdentifierNormalizingSchema.getIdentifierType());
/* 40 */     return TypeRewriteRule.seq(
/* 41 */         fixTypeEverywhereTyped("ItemRemoveBlockEntityTagFix", type, typed -> typed.updateTyped(opticFinder, ())), new TypeRewriteRule[] {
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 46 */           fixTypeEverywhereTyped("FallingBlockEntityRemoveBlockEntityTagFix", type2, typed -> typed.updateTyped(opticFinder, ())), 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 51 */           fixTypeEverywhereTyped("StructureRemoveBlockEntityTagFix", type3, typed -> typed.updateTyped(opticFinder, ())), 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 60 */           convertUnchecked("ItemRemoveBlockEntityTagFix - update block entity type", getInputSchema().getType(TypeReferences.BLOCK_ENTITY), getOutputSchema().getType(TypeReferences.BLOCK_ENTITY))
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private Typed<?> method_71758(Typed<?> typed, OpticFinder<?> opticFinder, OpticFinder<String> opticFinder2, String string) {
/* 67 */     Optional<? extends Typed<?>> optional = typed.getOptionalTyped(opticFinder);
/* 68 */     if (optional.isEmpty()) {
/* 69 */       return typed;
/*    */     }
/* 71 */     String string2 = ((Typed)optional.get()).getOptional(opticFinder2).orElse("");
/* 72 */     return !this.itemIds.contains(string2) ? typed : Util.apply(typed, typed.getType(), dynamic -> dynamic.remove(string));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemRemoveBlockEntityTagFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */