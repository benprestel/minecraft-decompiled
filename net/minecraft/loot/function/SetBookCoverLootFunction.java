/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.type.WrittenBookContentComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.text.RawFilteredPair;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public class SetBookCoverLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)RawFilteredPair.createCodec(Codec.string(0, 32)).optionalFieldOf("title").forGetter(()), (App)Codec.STRING.optionalFieldOf("author").forGetter(()), (App)Codecs.rangedInt(0, 3).optionalFieldOf("generation").forGetter(()))).apply((Applicative)instance, SetBookCoverLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetBookCoverLootFunction> CODEC;
/*    */   
/*    */   private final Optional<String> author;
/*    */   
/*    */   private final Optional<RawFilteredPair<String>> title;
/*    */   
/*    */   private final Optional<Integer> generation;
/*    */ 
/*    */   
/*    */   public SetBookCoverLootFunction(List<LootCondition> conditions, Optional<RawFilteredPair<String>> title, Optional<String> author, Optional<Integer> generation) {
/* 33 */     super(conditions);
/* 34 */     this.author = author;
/* 35 */     this.title = title;
/* 36 */     this.generation = generation;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 41 */     stack.apply(DataComponentTypes.WRITTEN_BOOK_CONTENT, WrittenBookContentComponent.DEFAULT, this::apply);
/* 42 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   private WrittenBookContentComponent apply(WrittenBookContentComponent current) {
/* 47 */     Objects.requireNonNull(current);
/* 48 */     Objects.requireNonNull(current);
/* 49 */     Objects.requireNonNull(current); return new WrittenBookContentComponent(this.title.orElseGet(current::title), this.author.orElseGet(current::author), ((Integer)this.generation.orElseGet(current::generation)).intValue(), current
/* 50 */         .pages(), current
/* 51 */         .resolved());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetBookCoverLootFunction> getType() {
/* 57 */     return LootFunctionTypes.SET_BOOK_COVER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetBookCoverLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */