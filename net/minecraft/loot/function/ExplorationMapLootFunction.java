/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import net.minecraft.item.FilledMapItem;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.map.MapDecorationType;
/*     */ import net.minecraft.item.map.MapDecorationTypes;
/*     */ import net.minecraft.item.map.MapState;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.StructureTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ 
/*     */ public class ExplorationMapLootFunction
/*     */   extends ConditionalLootFunction
/*     */ {
/*  34 */   public static final TagKey<Structure> DEFAULT_DESTINATION = StructureTags.ON_TREASURE_MAPS; public static final RegistryEntry<MapDecorationType> DEFAULT_DECORATION = MapDecorationTypes.MANSION; public static final byte DEFAULT_ZOOM = 2; static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)TagKey.unprefixedCodec(RegistryKeys.STRUCTURE).optionalFieldOf("destination", DEFAULT_DESTINATION).forGetter(()), (App)MapDecorationType.CODEC.optionalFieldOf("decoration", DEFAULT_DECORATION).forGetter(()), (App)Codec.BYTE.optionalFieldOf("zoom", Byte.valueOf((byte)2)).forGetter(()), (App)Codec.INT.optionalFieldOf("search_radius", Integer.valueOf(50)).forGetter(()), (App)Codec.BOOL.optionalFieldOf("skip_existing_chunks", Boolean.valueOf(true)).forGetter(()))).apply((Applicative)instance, ExplorationMapLootFunction::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int DEFAULT_SEARCH_RADIUS = 50;
/*     */ 
/*     */   
/*     */   public static final boolean DEFAULT_SKIP_EXISTING_CHUNKS = true;
/*     */ 
/*     */   
/*     */   public static final MapCodec<ExplorationMapLootFunction> CODEC;
/*     */ 
/*     */   
/*     */   private final TagKey<Structure> destination;
/*     */   
/*     */   private final RegistryEntry<MapDecorationType> decoration;
/*     */   
/*     */   private final byte zoom;
/*     */   
/*     */   private final int searchRadius;
/*     */   
/*     */   private final boolean skipExistingChunks;
/*     */ 
/*     */   
/*     */   ExplorationMapLootFunction(List<LootCondition> conditions, TagKey<Structure> destination, RegistryEntry<MapDecorationType> decoration, byte zoom, int searchRadius, boolean skipExistingChunks) {
/*  60 */     super(conditions);
/*  61 */     this.destination = destination;
/*  62 */     this.decoration = decoration;
/*  63 */     this.zoom = zoom;
/*  64 */     this.searchRadius = searchRadius;
/*  65 */     this.skipExistingChunks = skipExistingChunks;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<ExplorationMapLootFunction> getType() {
/*  70 */     return LootFunctionTypes.EXPLORATION_MAP;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  75 */     return Set.of(LootContextParameters.ORIGIN);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  80 */     if (!stack.isOf(Items.MAP)) {
/*  81 */       return stack;
/*     */     }
/*  83 */     Vec3d vec3d = (Vec3d)context.get(LootContextParameters.ORIGIN);
/*  84 */     if (vec3d != null) {
/*  85 */       ServerWorld serverWorld = context.getWorld();
/*  86 */       BlockPos blockPos = serverWorld.locateStructure(this.destination, BlockPos.ofFloored((Position)vec3d), this.searchRadius, this.skipExistingChunks);
/*  87 */       if (blockPos != null) {
/*  88 */         ItemStack itemStack = FilledMapItem.createMap(serverWorld, blockPos.getX(), blockPos.getZ(), this.zoom, true, true);
/*  89 */         FilledMapItem.fillExplorationMap(serverWorld, itemStack);
/*  90 */         MapState.addDecorationsNbt(itemStack, blockPos, "+", this.decoration);
/*  91 */         return itemStack;
/*     */       } 
/*     */     } 
/*     */     
/*  95 */     return stack;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */     extends ConditionalLootFunction.Builder<Builder>
/*     */   {
/*     */     private TagKey<Structure> destination = ExplorationMapLootFunction.DEFAULT_DESTINATION;
/*     */     
/*     */     private RegistryEntry<MapDecorationType> decoration = ExplorationMapLootFunction.DEFAULT_DECORATION;
/*     */     
/*     */     private byte zoom = 2;
/*     */     private int searchRadius = 50;
/*     */     private boolean skipExistingChunks = true;
/*     */     
/*     */     protected Builder getThisBuilder() {
/* 111 */       return this;
/*     */     }
/*     */     
/*     */     public Builder withDestination(TagKey<Structure> destination) {
/* 115 */       this.destination = destination;
/* 116 */       return this;
/*     */     }
/*     */     
/*     */     public Builder withDecoration(RegistryEntry<MapDecorationType> decoration) {
/* 120 */       this.decoration = decoration;
/* 121 */       return this;
/*     */     }
/*     */     
/*     */     public Builder withZoom(byte zoom) {
/* 125 */       this.zoom = zoom;
/* 126 */       return this;
/*     */     }
/*     */     
/*     */     public Builder searchRadius(int searchRadius) {
/* 130 */       this.searchRadius = searchRadius;
/* 131 */       return this;
/*     */     }
/*     */     
/*     */     public Builder withSkipExistingChunks(boolean skipExistingChunks) {
/* 135 */       this.skipExistingChunks = skipExistingChunks;
/* 136 */       return this;
/*     */     }
/*     */     
/*     */     public LootFunction build()
/*     */     {
/* 141 */       return new ExplorationMapLootFunction(getConditions(), this.destination, this.decoration, this.zoom, this.searchRadius, this.skipExistingChunks); } } public static Builder builder() { return new Builder(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ExplorationMapLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */