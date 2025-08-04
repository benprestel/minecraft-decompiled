/*     */ package net.minecraft.predicate;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class BlockPredicate extends Record {
/*     */   private final Optional<RegistryEntryList<Block>> blocks;
/*     */   private final Optional<StatePredicate> state;
/*     */   private final Optional<NbtPredicate> nbt;
/*     */   private final ComponentsPredicate components;
/*     */   public static final Codec<BlockPredicate> CODEC;
/*  32 */   public static final PacketCodec<RegistryByteBuf, BlockPredicate> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.optional(PacketCodecs.registryEntryList(RegistryKeys.BLOCK)), BlockPredicate::blocks, PacketCodecs.optional(StatePredicate.PACKET_CODEC), BlockPredicate::state, PacketCodecs.optional(NbtPredicate.PACKET_CODEC), BlockPredicate::nbt, ComponentsPredicate.PACKET_CODEC, BlockPredicate::components, BlockPredicate::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.BLOCK).optionalFieldOf("blocks").forGetter(BlockPredicate::blocks), (App)StatePredicate.CODEC.optionalFieldOf("state").forGetter(BlockPredicate::state), (App)NbtPredicate.CODEC.optionalFieldOf("nbt").forGetter(BlockPredicate::nbt), (App)ComponentsPredicate.CODEC.forGetter(BlockPredicate::components)).apply((Applicative)instance, BlockPredicate::new)); }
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
/*     */   public boolean test(ServerWorld world, BlockPos pos) {
/*  53 */     if (!world.isPosLoaded(pos))
/*  54 */       return false; 
/*  55 */     if (!testState(world.getBlockState(pos))) {
/*  56 */       return false;
/*     */     }
/*  58 */     if (this.nbt.isPresent() || !this.components.isEmpty()) {
/*  59 */       BlockEntity blockEntity = world.getBlockEntity(pos);
/*  60 */       if (this.nbt.isPresent() && !testNbt((WorldView)world, blockEntity, this.nbt.get())) {
/*  61 */         return false;
/*     */       }
/*     */       
/*  64 */       if (!this.components.isEmpty() && !testComponents(blockEntity, this.components)) {
/*  65 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  69 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean test(CachedBlockPosition pos) {
/*  74 */     return !testState(pos.getBlockState()) ? false : (!(this.nbt.isPresent() && !testNbt(pos.getWorld(), pos.getBlockEntity(), this.nbt.get())));
/*     */   }
/*     */   
/*     */   private boolean testState(BlockState state) {
/*  78 */     if (this.blocks.isPresent() && !state.isIn(this.blocks.get()))
/*  79 */       return false; 
/*  80 */     return !(this.state.isPresent() && !((StatePredicate)this.state.get()).test(state));
/*     */   }
/*     */   
/*     */   private static boolean testNbt(WorldView world, @Nullable BlockEntity blockEntity, NbtPredicate nbtPredicate) {
/*  84 */     return (blockEntity != null && nbtPredicate.test((NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)world.getRegistryManager())));
/*     */   }
/*     */   public BlockPredicate(Optional<RegistryEntryList<Block>> optional, Optional<StatePredicate> optional2, Optional<NbtPredicate> optional3, ComponentsPredicate componentsPredicate) { this.blocks = optional; this.state = optional2;
/*     */     this.nbt = optional3;
/*     */     this.components = componentsPredicate; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/BlockPredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*  88 */     //   0	7	0	this	Lnet/minecraft/predicate/BlockPredicate; } private static boolean testComponents(@Nullable BlockEntity blockEntity, ComponentsPredicate components) { return (blockEntity != null && components.test((ComponentsAccess)blockEntity.createComponentMap())); }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/BlockPredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/BlockPredicate; } public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/BlockPredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/BlockPredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   } public boolean hasNbt() {
/*  92 */     return this.nbt.isPresent();
/*     */   } public Optional<RegistryEntryList<Block>> blocks() {
/*     */     return this.blocks;
/*     */   } public Optional<StatePredicate> state() {
/*     */     return this.state;
/*     */   } public Optional<NbtPredicate> nbt() {
/*     */     return this.nbt;
/*     */   } public ComponentsPredicate components() {
/*     */     return this.components;
/*     */   }
/* 102 */   public static class Builder { private Optional<RegistryEntryList<Block>> blocks = Optional.empty(); private Optional<StatePredicate> state = Optional.empty(); private Optional<NbtPredicate> nbt = Optional.empty(); private ComponentsPredicate components = ComponentsPredicate.EMPTY;
/*     */     
/*     */     public static Builder create() {
/* 105 */       return new Builder();
/*     */     }
/*     */     
/*     */     public Builder blocks(RegistryEntryLookup<Block> blockRegistry, Block... blocks) {
/* 109 */       return blocks(blockRegistry, Arrays.asList(blocks));
/*     */     }
/*     */     
/*     */     public Builder blocks(RegistryEntryLookup<Block> blockRegistry, Collection<Block> blocks) {
/* 113 */       this.blocks = Optional.of(RegistryEntryList.of(Block::getRegistryEntry, blocks));
/* 114 */       return this;
/*     */     }
/*     */     
/*     */     public Builder tag(RegistryEntryLookup<Block> blockRegistry, TagKey<Block> tag) {
/* 118 */       this.blocks = Optional.of(blockRegistry.getOrThrow(tag));
/* 119 */       return this;
/*     */     }
/*     */     
/*     */     public Builder nbt(NbtCompound nbt) {
/* 123 */       this.nbt = Optional.of(new NbtPredicate(nbt));
/* 124 */       return this;
/*     */     }
/*     */     
/*     */     public Builder state(StatePredicate.Builder state) {
/* 128 */       this.state = state.build();
/* 129 */       return this;
/*     */     }
/*     */     
/*     */     public Builder components(ComponentsPredicate components) {
/* 133 */       this.components = components;
/* 134 */       return this;
/*     */     }
/*     */     
/*     */     public BlockPredicate build() {
/* 138 */       return new BlockPredicate(this.blocks, this.state, this.nbt, this.components);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\BlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */