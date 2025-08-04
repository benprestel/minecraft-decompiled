/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.component.type.PotionContentsComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.potion.Potion;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class SetPotionLootFunction extends ConditionalLootFunction {
/*    */   public static final MapCodec<SetPotionLootFunction> CODEC;
/*    */   
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)Potion.CODEC.fieldOf("id").forGetter(())).apply((Applicative)instance, SetPotionLootFunction::new));
/*    */   }
/*    */   private final RegistryEntry<Potion> potion;
/*    */   
/*    */   private SetPotionLootFunction(List<LootCondition> conditions, RegistryEntry<Potion> potion) {
/* 21 */     super(conditions);
/* 22 */     this.potion = potion;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetPotionLootFunction> getType() {
/* 27 */     return LootFunctionTypes.SET_POTION;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 32 */     stack.apply(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT, this.potion, PotionContentsComponent::with);
/* 33 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(RegistryEntry<Potion> potion) {
/* 37 */     return builder(conditions -> new SetPotionLootFunction(conditions, registryEntry));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetPotionLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */