/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.state.property.Property;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class TagPredicate
/*     */   implements BlockPredicateArgumentType.BlockPredicate
/*     */ {
/*     */   private final RegistryEntryList<Block> tag;
/*     */   @Nullable
/*     */   private final NbtCompound nbt;
/*     */   private final Map<String, String> properties;
/*     */   
/*     */   TagPredicate(RegistryEntryList<Block> tag, Map<String, String> properties, @Nullable NbtCompound nbt) {
/* 118 */     this.tag = tag;
/* 119 */     this.properties = properties;
/* 120 */     this.nbt = nbt;
/*     */   }
/*     */   
/*     */   public boolean test(CachedBlockPosition cachedBlockPosition) {
/* 124 */     BlockState blockState = cachedBlockPosition.getBlockState();
/* 125 */     if (!blockState.isIn(this.tag)) {
/* 126 */       return false;
/*     */     }
/* 128 */     for (Map.Entry<String, String> entry : this.properties.entrySet()) {
/* 129 */       Property<?> property = blockState.getBlock().getStateManager().getProperty(entry.getKey());
/* 130 */       if (property == null) {
/* 131 */         return false;
/*     */       }
/*     */       
/* 134 */       Comparable<?> comparable = property.parse(entry.getValue()).orElse(null);
/* 135 */       if (comparable == null) {
/* 136 */         return false;
/*     */       }
/*     */       
/* 139 */       if (blockState.get(property) != comparable) {
/* 140 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 144 */     if (this.nbt != null) {
/*     */ 
/*     */       
/* 147 */       BlockEntity blockEntity = cachedBlockPosition.getBlockEntity();
/* 148 */       return (blockEntity != null && NbtHelper.matches((NbtElement)this.nbt, (NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)cachedBlockPosition.getWorld().getRegistryManager()), true));
/*     */     } 
/*     */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasNbt() {
/* 156 */     return (this.nbt != null);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockPredicateArgumentType$TagPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */