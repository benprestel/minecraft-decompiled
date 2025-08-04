/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.type.InstrumentComponent;
/*    */ import net.minecraft.item.Instrument;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public class SetInstrumentLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)TagKey.codec(RegistryKeys.INSTRUMENT).fieldOf("options").forGetter(())).apply((Applicative)instance, SetInstrumentLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<SetInstrumentLootFunction> CODEC;
/*    */   private final TagKey<Instrument> options;
/*    */   
/*    */   private SetInstrumentLootFunction(List<LootCondition> conditions, TagKey<Instrument> options) {
/* 27 */     super(conditions);
/* 28 */     this.options = options;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetInstrumentLootFunction> getType() {
/* 33 */     return LootFunctionTypes.SET_INSTRUMENT;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 38 */     Registry<Instrument> registry = context.getWorld().getRegistryManager().getOrThrow(RegistryKeys.INSTRUMENT);
/* 39 */     Optional<RegistryEntry<Instrument>> optional = registry.getRandomEntry(this.options, context.getRandom());
/* 40 */     if (optional.isPresent()) {
/* 41 */       stack.set(DataComponentTypes.INSTRUMENT, new InstrumentComponent(optional.get()));
/*    */     }
/*    */     
/* 44 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(TagKey<Instrument> options) {
/* 48 */     return builder(conditions -> new SetInstrumentLootFunction(conditions, tagKey));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetInstrumentLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */