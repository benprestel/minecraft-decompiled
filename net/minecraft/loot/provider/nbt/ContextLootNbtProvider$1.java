/*    */ package net.minecraft.loot.provider.nbt;
/*    */ 
/*    */ import java.util.Set;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ContextLootNbtProvider.Target
/*    */ {
/*    */   public NbtElement getNbt(LootContext context) {
/* 21 */     BlockEntity blockEntity = (BlockEntity)context.get(LootContextParameters.BLOCK_ENTITY);
/* 22 */     return (blockEntity != null) ? (NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)blockEntity.getWorld().getRegistryManager()) : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 27 */     return "block_entity";
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getRequiredParameters() {
/* 32 */     return Set.of(LootContextParameters.BLOCK_ENTITY);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\nbt\ContextLootNbtProvider$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */