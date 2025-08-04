/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.util.Nameable;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ public class CopyNameLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)Source.CODEC.fieldOf("source").forGetter(())).apply((Applicative)instance, CopyNameLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<CopyNameLootFunction> CODEC;
/*    */   private final Source source;
/*    */   
/*    */   private CopyNameLootFunction(List<LootCondition> conditions, Source source) {
/* 26 */     super(conditions);
/* 27 */     this.source = source;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<CopyNameLootFunction> getType() {
/* 32 */     return LootFunctionTypes.COPY_NAME;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 37 */     return Set.of(this.source.parameter);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 42 */     Object object = context.get(this.source.parameter); if (object instanceof Nameable) { Nameable nameable = (Nameable)object;
/* 43 */       stack.set(DataComponentTypes.CUSTOM_NAME, nameable.getCustomName()); }
/*    */ 
/*    */     
/* 46 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(Source source) {
/* 50 */     return builder(conditions -> new CopyNameLootFunction(conditions, source));
/*    */   }
/*    */   
/*    */   public enum Source
/*    */     implements StringIdentifiable {
/*    */     THIS("this", LootContextParameters.THIS_ENTITY),
/*    */     ATTACKING_ENTITY("attacking_entity", LootContextParameters.ATTACKING_ENTITY),
/*    */     LAST_DAMAGE_PLAYER("last_damage_player", LootContextParameters.LAST_DAMAGE_PLAYER),
/*    */     BLOCK_ENTITY("block_entity", LootContextParameters.BLOCK_ENTITY);
/*    */     public static final Codec<Source> CODEC = (Codec<Source>)StringIdentifiable.createCodec(Source::values);
/*    */     private final String name;
/*    */     final ContextParameter<?> parameter;
/*    */     
/*    */     Source(String name, ContextParameter<?> parameter) {
/* 64 */       this.name = name;
/* 65 */       this.parameter = parameter;
/*    */     }
/*    */ 
/*    */     
/*    */     public String asString() {
/* 70 */       return this.name;
/*    */     }
/*    */     
/*    */     static {
/*    */     
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyNameLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */