/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public final class ContainerLootComponent extends Record implements TooltipAppender {
/*    */   private final RegistryKey<LootTable> lootTable;
/*    */   private final long seed;
/* 17 */   private static final Text UNKNOWN_LOOT_TABLE_TOOLTIP_TEXT = (Text)Text.translatable("item.container.loot_table.unknown"); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)LootTable.TABLE_KEY.fieldOf("loot_table").forGetter(ContainerLootComponent::lootTable), (App)Codec.LONG.optionalFieldOf("seed", Long.valueOf(0L)).forGetter(ContainerLootComponent::seed)).apply((Applicative)instance, ContainerLootComponent::new)); }
/*    */    public static final Codec<ContainerLootComponent> CODEC;
/*    */   public long seed() {
/*    */     return this.seed;
/*    */   }
/*    */   public RegistryKey<LootTable> lootTable() {
/*    */     return this.lootTable;
/*    */   }
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 26 */     textConsumer.accept(UNKNOWN_LOOT_TABLE_TOOLTIP_TEXT);
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/ContainerLootComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/ContainerLootComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/ContainerLootComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ContainerLootComponent;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/ContainerLootComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ContainerLootComponent;
/*    */   }
/*    */   
/*    */   public ContainerLootComponent(RegistryKey<LootTable> registryKey, long l) {
/*    */     this.lootTable = registryKey;
/*    */     this.seed = l;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ContainerLootComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */