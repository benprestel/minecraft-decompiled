/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.type.NbtComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.StringNbtReader;
/*    */ 
/*    */ public class SetCustomDataLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)StringNbtReader.NBT_COMPOUND_CODEC.fieldOf("tag").forGetter(())).apply((Applicative)instance, SetCustomDataLootFunction::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<SetCustomDataLootFunction> CODEC;
/*    */   private final NbtCompound nbt;
/*    */   
/*    */   private SetCustomDataLootFunction(List<LootCondition> conditions, NbtCompound nbt) {
/* 23 */     super(conditions);
/* 24 */     this.nbt = nbt;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetCustomDataLootFunction> getType() {
/* 29 */     return LootFunctionTypes.SET_CUSTOM_DATA;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 34 */     NbtComponent.set(DataComponentTypes.CUSTOM_DATA, stack, nbt -> nbt.copyFrom(this.nbt));
/* 35 */     return stack;
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public static ConditionalLootFunction.Builder<?> builder(NbtCompound nbt) {
/* 40 */     return builder(conditions -> new SetCustomDataLootFunction(conditions, nbtCompound));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetCustomDataLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */