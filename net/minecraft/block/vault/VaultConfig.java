/*    */ package net.minecraft.block.vault;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.spawner.EntityDetector;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.loot.LootTables;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ 
/*    */ 
/*    */ public final class VaultConfig
/*    */   extends Record
/*    */ {
/*    */   private final RegistryKey<LootTable> lootTable;
/*    */   private final double activationRange;
/*    */   private final double deactivationRange;
/*    */   private final ItemStack keyItem;
/* 26 */   static VaultConfig DEFAULT = new VaultConfig(); private final Optional<RegistryKey<LootTable>> overrideLootTableToDisplay;
/*    */   private final EntityDetector playerDetector;
/*    */   private final EntityDetector.Selector entitySelector;
/*    */   static final String CONFIG_KEY = "config";
/*    */   static Codec<VaultConfig> codec;
/*    */   
/*    */   static {
/* 33 */     codec = RecordCodecBuilder.create(instance -> instance.group((App)LootTable.TABLE_KEY.lenientOptionalFieldOf("loot_table", DEFAULT.lootTable()).forGetter(VaultConfig::lootTable), (App)Codec.DOUBLE.lenientOptionalFieldOf("activation_range", Double.valueOf(DEFAULT.activationRange())).forGetter(VaultConfig::activationRange), (App)Codec.DOUBLE.lenientOptionalFieldOf("deactivation_range", Double.valueOf(DEFAULT.deactivationRange())).forGetter(VaultConfig::deactivationRange), (App)ItemStack.createOptionalCodec("key_item").forGetter(VaultConfig::keyItem), (App)LootTable.TABLE_KEY.lenientOptionalFieldOf("override_loot_table_to_display").forGetter(VaultConfig::overrideLootTableToDisplay)).apply((Applicative)instance, VaultConfig::new)).validate(VaultConfig::validate);
/*    */   }
/*    */ 
/*    */   
/*    */   private VaultConfig() {
/* 38 */     this(LootTables.TRIAL_CHAMBERS_REWARD_CHEST, 4.0D, 4.5D, new ItemStack((ItemConvertible)Items.TRIAL_KEY), 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 43 */         Optional.empty(), EntityDetector.NON_SPECTATOR_PLAYERS, EntityDetector.Selector.IN_WORLD);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public VaultConfig(RegistryKey<LootTable> lootTable, double activationRange, double deactivationRange, ItemStack keyItem, Optional<RegistryKey<LootTable>> overrideLootTableToDisplay) {
/* 56 */     this(lootTable, activationRange, deactivationRange, keyItem, overrideLootTableToDisplay, DEFAULT.playerDetector(), DEFAULT.entitySelector());
/*    */   }
/*    */   
/*    */   private DataResult<VaultConfig> validate() {
/* 60 */     if (this.activationRange > this.deactivationRange)
/* 61 */       return DataResult.error(() -> "Activation range must (" + this.activationRange + ") be less or equal to deactivation range (" + this.deactivationRange + ")"); 
/* 62 */     return DataResult.success(this);
/*    */   }
/*    */   
/*    */   public VaultConfig(RegistryKey<LootTable> registryKey, double d, double e, ItemStack itemStack, Optional<RegistryKey<LootTable>> optional, EntityDetector entityDetector, EntityDetector.Selector selector) {
/*    */     this.lootTable = registryKey;
/*    */     this.activationRange = d;
/*    */     this.deactivationRange = e;
/*    */     this.keyItem = itemStack;
/*    */     this.overrideLootTableToDisplay = optional;
/*    */     this.playerDetector = entityDetector;
/*    */     this.entitySelector = selector;
/*    */   }
/*    */   
/*    */   public EntityDetector playerDetector() {
/*    */     return this.playerDetector;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/vault/VaultConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/vault/VaultConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/vault/VaultConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/vault/VaultConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/vault/VaultConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/vault/VaultConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<LootTable> lootTable() {
/*    */     return this.lootTable;
/*    */   }
/*    */   
/*    */   public double activationRange() {
/*    */     return this.activationRange;
/*    */   }
/*    */   
/*    */   public double deactivationRange() {
/*    */     return this.deactivationRange;
/*    */   }
/*    */   
/*    */   public ItemStack keyItem() {
/*    */     return this.keyItem;
/*    */   }
/*    */   
/*    */   public Optional<RegistryKey<LootTable>> overrideLootTableToDisplay() {
/*    */     return this.overrideLootTableToDisplay;
/*    */   }
/*    */   
/*    */   public EntityDetector.Selector entitySelector() {
/*    */     return this.entitySelector;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\vault\VaultConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */