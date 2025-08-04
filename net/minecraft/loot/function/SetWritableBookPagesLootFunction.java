/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.component.type.WritableBookContentComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.text.RawFilteredPair;
/*    */ import net.minecraft.util.collection.ListOperation;
/*    */ 
/*    */ public class SetWritableBookPagesLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)WritableBookContentComponent.PAGES_CODEC.fieldOf("pages").forGetter(()), (App)ListOperation.createCodec(100).forGetter(()))).apply((Applicative)instance, SetWritableBookPagesLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetWritableBookPagesLootFunction> CODEC;
/*    */   
/*    */   private final List<RawFilteredPair<String>> pages;
/*    */   
/*    */   private final ListOperation operation;
/*    */ 
/*    */   
/*    */   protected SetWritableBookPagesLootFunction(List<LootCondition> conditions, List<RawFilteredPair<String>> pages, ListOperation operation) {
/* 29 */     super(conditions);
/* 30 */     this.pages = pages;
/* 31 */     this.operation = operation;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 36 */     stack.apply(DataComponentTypes.WRITABLE_BOOK_CONTENT, WritableBookContentComponent.DEFAULT, this::apply);
/* 37 */     return stack;
/*    */   }
/*    */   
/*    */   public WritableBookContentComponent apply(WritableBookContentComponent current) {
/* 41 */     List<RawFilteredPair<String>> list = this.operation.apply(current.pages(), this.pages, 100);
/* 42 */     return current.withPages(list);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetWritableBookPagesLootFunction> getType() {
/* 47 */     return LootFunctionTypes.SET_WRITABLE_BOOK_PAGES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetWritableBookPagesLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */