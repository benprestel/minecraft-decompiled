/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.state.property.Property;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockPredicateArgumentType implements ArgumentType<BlockPredicateArgumentType.BlockPredicate> {
/*     */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "stone", "minecraft:stone", "stone[foo=bar]", "#stone", "#stone[foo=bar]{baz=nbt}" });
/*     */   private final RegistryWrapper<Block> registryWrapper;
/*     */   
/*     */   public BlockPredicateArgumentType(CommandRegistryAccess commandRegistryAccess) {
/*  35 */     this.registryWrapper = (RegistryWrapper<Block>)commandRegistryAccess.getOrThrow(RegistryKeys.BLOCK);
/*     */   }
/*     */   
/*     */   public static BlockPredicateArgumentType blockPredicate(CommandRegistryAccess commandRegistryAccess) {
/*  39 */     return new BlockPredicateArgumentType(commandRegistryAccess);
/*     */   }
/*     */   
/*     */   public BlockPredicate parse(StringReader stringReader) throws CommandSyntaxException {
/*  43 */     return parse(this.registryWrapper, stringReader);
/*     */   }
/*     */   
/*     */   public static BlockPredicate parse(RegistryWrapper<Block> registryWrapper, StringReader reader) throws CommandSyntaxException {
/*  47 */     return (BlockPredicate)BlockArgumentParser.blockOrTag(registryWrapper, reader, true).map(result -> new StatePredicate(result.blockState(), result.properties().keySet(), result.nbt()), result -> new TagPredicate(result.tag(), result.vagueProperties(), result.nbt()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Predicate<CachedBlockPosition> getBlockPredicate(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  55 */     return (Predicate<CachedBlockPosition>)context.getArgument(name, BlockPredicate.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/*  60 */     return BlockArgumentParser.getSuggestions(this.registryWrapper, builder, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/*  65 */     return EXAMPLES;
/*     */   }
/*     */ 
/*     */   
/*     */   private static class StatePredicate
/*     */     implements BlockPredicate
/*     */   {
/*     */     private final BlockState state;
/*     */     
/*     */     private final Set<Property<?>> properties;
/*     */     @Nullable
/*     */     private final NbtCompound nbt;
/*     */     
/*     */     public StatePredicate(BlockState state, Set<Property<?>> properties, @Nullable NbtCompound nbt) {
/*  79 */       this.state = state;
/*  80 */       this.properties = properties;
/*  81 */       this.nbt = nbt;
/*     */     }
/*     */     
/*     */     public boolean test(CachedBlockPosition cachedBlockPosition) {
/*  85 */       BlockState blockState = cachedBlockPosition.getBlockState();
/*  86 */       if (!blockState.isOf(this.state.getBlock())) {
/*  87 */         return false;
/*     */       }
/*  89 */       for (Property<?> property : this.properties) {
/*  90 */         if (blockState.get(property) != this.state.get(property)) {
/*  91 */           return false;
/*     */         }
/*     */       } 
/*     */       
/*  95 */       if (this.nbt != null) {
/*     */ 
/*     */         
/*  98 */         BlockEntity blockEntity = cachedBlockPosition.getBlockEntity();
/*  99 */         return (blockEntity != null && NbtHelper.matches((NbtElement)this.nbt, (NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)cachedBlockPosition.getWorld().getRegistryManager()), true));
/*     */       } 
/*     */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean hasNbt() {
/* 107 */       return (this.nbt != null);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TagPredicate implements BlockPredicate {
/*     */     private final RegistryEntryList<Block> tag;
/*     */     @Nullable
/*     */     private final NbtCompound nbt;
/*     */     private final Map<String, String> properties;
/*     */     
/*     */     TagPredicate(RegistryEntryList<Block> tag, Map<String, String> properties, @Nullable NbtCompound nbt) {
/* 118 */       this.tag = tag;
/* 119 */       this.properties = properties;
/* 120 */       this.nbt = nbt;
/*     */     }
/*     */     
/*     */     public boolean test(CachedBlockPosition cachedBlockPosition) {
/* 124 */       BlockState blockState = cachedBlockPosition.getBlockState();
/* 125 */       if (!blockState.isIn(this.tag)) {
/* 126 */         return false;
/*     */       }
/* 128 */       for (Map.Entry<String, String> entry : this.properties.entrySet()) {
/* 129 */         Property<?> property = blockState.getBlock().getStateManager().getProperty(entry.getKey());
/* 130 */         if (property == null) {
/* 131 */           return false;
/*     */         }
/*     */         
/* 134 */         Comparable<?> comparable = property.parse(entry.getValue()).orElse(null);
/* 135 */         if (comparable == null) {
/* 136 */           return false;
/*     */         }
/*     */         
/* 139 */         if (blockState.get(property) != comparable) {
/* 140 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 144 */       if (this.nbt != null) {
/*     */ 
/*     */         
/* 147 */         BlockEntity blockEntity = cachedBlockPosition.getBlockEntity();
/* 148 */         return (blockEntity != null && NbtHelper.matches((NbtElement)this.nbt, (NbtElement)blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)cachedBlockPosition.getWorld().getRegistryManager()), true));
/*     */       } 
/*     */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean hasNbt() {
/* 156 */       return (this.nbt != null);
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface BlockPredicate extends Predicate<CachedBlockPosition> {
/*     */     boolean hasNbt();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockPredicateArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */