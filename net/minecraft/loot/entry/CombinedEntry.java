/*    */ package net.minecraft.loot.entry;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.loot.LootChoice;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public abstract class CombinedEntry extends LootPoolEntry {
/*    */   public static final ErrorReporter.Error EMPTY_CHILDREN_LIST_ERROR = new ErrorReporter.Error() {
/*    */       public String getMessage() {
/* 17 */         return "Empty children list";
/*    */       }
/*    */     };
/*    */   
/*    */   protected final List<LootPoolEntry> children;
/*    */   
/*    */   protected CombinedEntry(List<LootPoolEntry> terms, List<LootCondition> conditions) {
/* 24 */     super(conditions);
/* 25 */     this.children = terms;
/* 26 */     this.predicate = combine((List)terms);
/*    */   } private final EntryCombiner predicate; @FunctionalInterface
/*    */   public static interface Factory<T extends CombinedEntry> {
/*    */     T create(List<LootPoolEntry> param1List, List<LootCondition> param1List1); }
/*    */   public void validate(LootTableReporter reporter) {
/* 31 */     super.validate(reporter);
/* 32 */     if (this.children.isEmpty()) {
/* 33 */       reporter.report(EMPTY_CHILDREN_LIST_ERROR);
/*    */     }
/*    */     
/* 36 */     for (int i = 0; i < this.children.size(); i++) {
/* 37 */       ((LootPoolEntry)this.children.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("children", i)));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract EntryCombiner combine(List<? extends EntryCombiner> paramList);
/*    */   
/*    */   public final boolean expand(LootContext lootContext, Consumer<LootChoice> consumer) {
/* 45 */     return !test(lootContext) ? false : this.predicate.expand(lootContext, consumer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T extends CombinedEntry> MapCodec<T> createCodec(Factory<T> factory) {
/* 50 */     return RecordCodecBuilder.mapCodec(instance -> {
/*    */           Objects.requireNonNull(factory);
/*    */           return instance.group((App)LootPoolEntryTypes.CODEC.listOf().optionalFieldOf("children", List.of()).forGetter(())).and(addConditionsField(instance).t1()).apply((Applicative)instance, factory::create);
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\CombinedEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */