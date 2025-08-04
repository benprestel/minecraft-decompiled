/*    */ package net.minecraft.loot.function;
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.component.type.WrittenBookContentComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.text.RawFilteredPair;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.collection.ListOperation;
/*    */ 
/*    */ public class SetWrittenBookPagesLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)WrittenBookContentComponent.PAGES_CODEC.fieldOf("pages").forGetter(()), (App)ListOperation.UNLIMITED_SIZE_CODEC.forGetter(()))).apply((Applicative)instance, SetWrittenBookPagesLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetWrittenBookPagesLootFunction> CODEC;
/*    */   
/*    */   private final List<RawFilteredPair<Text>> pages;
/*    */   
/*    */   private final ListOperation operation;
/*    */ 
/*    */   
/*    */   protected SetWrittenBookPagesLootFunction(List<LootCondition> conditions, List<RawFilteredPair<Text>> pages, ListOperation operation) {
/* 31 */     super(conditions);
/* 32 */     this.pages = pages;
/* 33 */     this.operation = operation;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 38 */     stack.apply(DataComponentTypes.WRITTEN_BOOK_CONTENT, WrittenBookContentComponent.DEFAULT, this::apply);
/* 39 */     return stack;
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   public WrittenBookContentComponent apply(WrittenBookContentComponent current) {
/* 44 */     List<RawFilteredPair<Text>> list = this.operation.apply(current.pages(), this.pages);
/* 45 */     return current.withPages(list);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetWrittenBookPagesLootFunction> getType() {
/* 50 */     return LootFunctionTypes.SET_WRITTEN_BOOK_PAGES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetWrittenBookPagesLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */