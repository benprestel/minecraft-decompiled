/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ public class AndLootFunction implements LootFunction {
/*    */   public static final MapCodec<AndLootFunction> CODEC;
/*    */   public static final Codec<AndLootFunction> INLINE_CODEC;
/*    */   
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootFunctionTypes.BASE_CODEC.listOf().fieldOf("functions").forGetter(())).apply((Applicative)instance, AndLootFunction::new));
/*    */ 
/*    */     
/* 18 */     INLINE_CODEC = LootFunctionTypes.BASE_CODEC.listOf().xmap(AndLootFunction::new, function -> function.terms);
/*    */   }
/*    */   private final List<LootFunction> terms; private final BiFunction<ItemStack, LootContext, ItemStack> applier;
/*    */   
/*    */   private AndLootFunction(List<LootFunction> terms) {
/* 23 */     this.terms = terms;
/* 24 */     this.applier = LootFunctionTypes.join((List)terms);
/*    */   }
/*    */   
/*    */   public static AndLootFunction create(List<LootFunction> terms) {
/* 28 */     return new AndLootFunction(List.copyOf(terms));
/*    */   }
/*    */   
/*    */   public ItemStack apply(ItemStack itemStack, LootContext lootContext) {
/* 32 */     return this.applier.apply(itemStack, lootContext);
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 37 */     super.validate(reporter);
/*    */     
/* 39 */     for (int i = 0; i < this.terms.size(); i++) {
/* 40 */       ((LootFunction)this.terms.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("functions", i)));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<AndLootFunction> getType() {
/* 46 */     return LootFunctionTypes.SEQUENCE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\AndLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */