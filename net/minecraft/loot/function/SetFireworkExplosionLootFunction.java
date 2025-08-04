/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.type.FireworkExplosionComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ public class SetFireworkExplosionLootFunction extends ConditionalLootFunction {
/* 17 */   public static final FireworkExplosionComponent DEFAULT_EXPLOSION = new FireworkExplosionComponent(FireworkExplosionComponent.Type.SMALL_BALL, IntList.of(), IntList.of(), false, false); public static final MapCodec<SetFireworkExplosionLootFunction> CODEC; final Optional<FireworkExplosionComponent.Type> shape; static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)FireworkExplosionComponent.Type.CODEC.optionalFieldOf("shape").forGetter(()), (App)FireworkExplosionComponent.COLORS_CODEC.optionalFieldOf("colors").forGetter(()), (App)FireworkExplosionComponent.COLORS_CODEC.optionalFieldOf("fade_colors").forGetter(()), (App)Codec.BOOL.optionalFieldOf("trail").forGetter(()), (App)Codec.BOOL.optionalFieldOf("twinkle").forGetter(()))).apply((Applicative)instance, SetFireworkExplosionLootFunction::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final Optional<IntList> colors;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final Optional<IntList> fadeColors;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final Optional<Boolean> trail;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final Optional<Boolean> twinkle;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SetFireworkExplosionLootFunction(List<LootCondition> conditions, Optional<FireworkExplosionComponent.Type> shape, Optional<IntList> colors, Optional<IntList> fadeColors, Optional<Boolean> trail, Optional<Boolean> twinkle) {
/* 46 */     super(conditions);
/* 47 */     this.shape = shape;
/* 48 */     this.colors = colors;
/* 49 */     this.fadeColors = fadeColors;
/* 50 */     this.trail = trail;
/* 51 */     this.twinkle = twinkle;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack process(ItemStack stack, LootContext context) {
/* 56 */     stack.apply(DataComponentTypes.FIREWORK_EXPLOSION, DEFAULT_EXPLOSION, this::apply);
/* 57 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   private FireworkExplosionComponent apply(FireworkExplosionComponent current) {
/* 62 */     Objects.requireNonNull(current);
/* 63 */     Objects.requireNonNull(current);
/* 64 */     Objects.requireNonNull(current);
/* 65 */     Objects.requireNonNull(current);
/* 66 */     Objects.requireNonNull(current); return new FireworkExplosionComponent(this.shape.orElseGet(current::shape), this.colors.orElseGet(current::colors), this.fadeColors.orElseGet(current::fadeColors), ((Boolean)this.trail.orElseGet(current::hasTrail)).booleanValue(), ((Boolean)this.twinkle.orElseGet(current::hasTwinkle)).booleanValue());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetFireworkExplosionLootFunction> getType() {
/* 72 */     return LootFunctionTypes.SET_FIREWORK_EXPLOSION;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetFireworkExplosionLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */