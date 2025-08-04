/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.registry.RegistryWrapper;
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
/*     */ class StatePredicate
/*     */   implements BlockPredicateArgumentType.BlockPredicate
/*     */ {
/*     */   private final BlockState state;
/*     */   private final Set<Property<?>> properties;
/*     */   @Nullable
/*     */   private final NbtCompound nbt;
/*     */   
/*     */   public StatePredicate(BlockState state, Set<Property<?>> properties, @Nullable NbtCompound nbt) {
/*  79 */     this.state = state;
/*  80 */     this.properties = properties;
/*  81 */     this.nbt = nbt;
/*     */   }
/*     */   
/*     */   public boolean test(CachedBlockPosition cachedBlockPosition) {
/*  85 */     BlockState blockState = cachedBlockPosition.getBlockState();
/*  86 */     if (!blockState.isOf(this.state.getBlock())) {
/*  87 */       return false;
/*     */     }
/*  89 */     for (Property<?> property : this.properties) {
/*  90 */       if (blockState.get(property) != this.state.get(property)) {
/*  91 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  95 */     if (this.nbt != null) {
/*     */ 
/*     */       
/*  98 */       BlockEntity blockEntity = cachedBlockPosition.getBlockEntity();
/*  99 */       return (blockEntity != null && NbtHelper.matches((NbtElement)this.nbt, (NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)cachedBlockPosition.getWorld().getRegistryManager()), true));
/*     */     } 
/*     */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasNbt() {
/* 107 */     return (this.nbt != null);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockPredicateArgumentType$StatePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */