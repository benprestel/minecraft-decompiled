/*     */ package net.minecraft.predicate;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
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
/*     */ public class Builder
/*     */ {
/* 102 */   private Optional<RegistryEntryList<Block>> blocks = Optional.empty(); private Optional<StatePredicate> state = Optional.empty(); private Optional<NbtPredicate> nbt = Optional.empty(); private ComponentsPredicate components = ComponentsPredicate.EMPTY;
/*     */   
/*     */   public static Builder create() {
/* 105 */     return new Builder();
/*     */   }
/*     */   
/*     */   public Builder blocks(RegistryEntryLookup<Block> blockRegistry, Block... blocks) {
/* 109 */     return blocks(blockRegistry, Arrays.asList(blocks));
/*     */   }
/*     */   
/*     */   public Builder blocks(RegistryEntryLookup<Block> blockRegistry, Collection<Block> blocks) {
/* 113 */     this.blocks = Optional.of(RegistryEntryList.of(Block::getRegistryEntry, blocks));
/* 114 */     return this;
/*     */   }
/*     */   
/*     */   public Builder tag(RegistryEntryLookup<Block> blockRegistry, TagKey<Block> tag) {
/* 118 */     this.blocks = Optional.of(blockRegistry.getOrThrow(tag));
/* 119 */     return this;
/*     */   }
/*     */   
/*     */   public Builder nbt(NbtCompound nbt) {
/* 123 */     this.nbt = Optional.of(new NbtPredicate(nbt));
/* 124 */     return this;
/*     */   }
/*     */   
/*     */   public Builder state(StatePredicate.Builder state) {
/* 128 */     this.state = state.build();
/* 129 */     return this;
/*     */   }
/*     */   
/*     */   public Builder components(ComponentsPredicate components) {
/* 133 */     this.components = components;
/* 134 */     return this;
/*     */   }
/*     */   
/*     */   public BlockPredicate build() {
/* 138 */     return new BlockPredicate(this.blocks, this.state, this.nbt, this.components);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\BlockPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */