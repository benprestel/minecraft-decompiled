/*    */ package net.minecraft.structure.rule.blockentity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class AppendLootRuleBlockEntityModifier implements RuleBlockEntityModifier {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootTable.TABLE_KEY.fieldOf("loot_table").forGetter(())).apply((Applicative)instance, AppendLootRuleBlockEntityModifier::new));
/*    */   }
/*    */   public static final MapCodec<AppendLootRuleBlockEntityModifier> CODEC;
/*    */   private final RegistryKey<LootTable> lootTable;
/*    */   
/*    */   public AppendLootRuleBlockEntityModifier(RegistryKey<LootTable> lootTable) {
/* 19 */     this.lootTable = lootTable;
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtCompound modifyBlockEntityNbt(Random random, @Nullable NbtCompound nbt) {
/* 24 */     NbtCompound nbtCompound = (nbt == null) ? new NbtCompound() : nbt.copy();
/* 25 */     nbtCompound.put("LootTable", LootTable.TABLE_KEY, this.lootTable);
/* 26 */     nbtCompound.putLong("LootTableSeed", random.nextLong());
/* 27 */     return nbtCompound;
/*    */   }
/*    */ 
/*    */   
/*    */   public RuleBlockEntityModifierType<?> getType() {
/* 32 */     return RuleBlockEntityModifierType.APPEND_LOOT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\blockentity\AppendLootRuleBlockEntityModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */