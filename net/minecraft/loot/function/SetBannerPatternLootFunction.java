/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.entity.BannerPattern;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.BannerPatternsComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.DyeColor;
/*    */ 
/*    */ public class SetBannerPatternLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)BannerPatternsComponent.CODEC.fieldOf("patterns").forGetter(()), (App)Codec.BOOL.fieldOf("append").forGetter(()))).apply((Applicative)instance, SetBannerPatternLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetBannerPatternLootFunction> CODEC;
/*    */   
/*    */   private final BannerPatternsComponent patterns;
/*    */   
/*    */   private final boolean append;
/*    */ 
/*    */   
/*    */   SetBannerPatternLootFunction(List<LootCondition> conditions, BannerPatternsComponent patterns, boolean append) {
/* 31 */     super(conditions);
/* 32 */     this.patterns = patterns;
/* 33 */     this.append = append;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 38 */     if (this.append) {
/* 39 */       stack.apply(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT, this.patterns, (current, newPatterns) -> (new BannerPatternsComponent.Builder()).addAll(current).addAll(newPatterns).build());
/*    */ 
/*    */     
/*    */     }
/*    */     else {
/*    */ 
/*    */       
/* 46 */       stack.set(DataComponentTypes.BANNER_PATTERNS, this.patterns);
/*    */     } 
/*    */     
/* 49 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetBannerPatternLootFunction> getType() {
/* 54 */     return LootFunctionTypes.SET_BANNER_PATTERN;
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     extends ConditionalLootFunction.Builder<Builder>
/*    */   {
/*    */     private final BannerPatternsComponent.Builder patterns;
/*    */     
/*    */     private final boolean append;
/*    */     
/*    */     Builder(boolean append) {
/* 66 */       this.patterns = new BannerPatternsComponent.Builder(); this.append = append;
/*    */     }
/*    */     
/*    */     protected Builder getThisBuilder() {
/* 70 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public LootFunction build() {
/* 75 */       return new SetBannerPatternLootFunction(getConditions(), this.patterns.build(), this.append);
/*    */     }
/*    */     
/*    */     public Builder pattern(RegistryEntry<BannerPattern> pattern, DyeColor color) {
/* 79 */       this.patterns.add(pattern, color);
/* 80 */       return this; } } public static Builder builder(boolean append) { return new Builder(append); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetBannerPatternLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */