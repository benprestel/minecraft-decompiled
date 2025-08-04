/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*    */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*    */ 
/*    */ public final class PlacedFeature extends Record {
/*    */   private final RegistryEntry<ConfiguredFeature<?, ?>> feature;
/* 22 */   public static final Codec<RegistryEntry<PlacedFeature>> REGISTRY_CODEC = (Codec<RegistryEntry<PlacedFeature>>)RegistryElementCodec.of(RegistryKeys.PLACED_FEATURE, CODEC); private final List<PlacementModifier> placementModifiers; public static final Codec<PlacedFeature> CODEC; public static final Codec<RegistryEntryList<PlacedFeature>> LIST_CODEC = RegistryCodecs.entryList(RegistryKeys.PLACED_FEATURE, CODEC); public static final Codec<List<RegistryEntryList<PlacedFeature>>> LISTS_CODEC = RegistryCodecs.entryList(RegistryKeys.PLACED_FEATURE, CODEC, true).listOf(); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ConfiguredFeature.REGISTRY_CODEC.fieldOf("feature").forGetter(()), (App)PlacementModifier.CODEC.listOf().fieldOf("placement").forGetter(())).apply((Applicative)instance, PlacedFeature::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean generateUnregistered(StructureWorldAccess world, ChunkGenerator generator, Random random, BlockPos pos) {
/* 33 */     return generate(new FeaturePlacementContext(world, generator, Optional.empty()), random, pos);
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
/*    */   public boolean generate(StructureWorldAccess world, ChunkGenerator generator, Random random, BlockPos pos) {
/* 45 */     return generate(new FeaturePlacementContext(world, generator, Optional.of(this)), random, pos);
/*    */   }
/*    */   
/*    */   private boolean generate(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 49 */     Stream<BlockPos> stream = Stream.of(pos);
/*    */     
/* 51 */     for (PlacementModifier placementModifier : this.placementModifiers) {
/* 52 */       stream = stream.flatMap(posx -> placementModifier.getPositions(featurePlacementContext, random, posx));
/*    */     }
/*    */     
/* 55 */     ConfiguredFeature<?, ?> configuredFeature = (ConfiguredFeature<?, ?>)this.feature.value();
/* 56 */     MutableBoolean mutableBoolean = new MutableBoolean();
/* 57 */     stream.forEach(placedPos -> {
/*    */           if (configuredFeature.generate(featurePlacementContext.getWorld(), featurePlacementContext.getChunkGenerator(), random, placedPos)) {
/*    */             mutableBoolean.setTrue();
/*    */           }
/*    */         });
/* 62 */     return mutableBoolean.isTrue();
/*    */   }
/*    */   
/*    */   public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() {
/* 66 */     return ((ConfiguredFeature)this.feature.value()).getDecoratedFeatures();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 70 */     return "Placed " + String.valueOf(this.feature);
/*    */   }
/*    */   
/*    */   public PlacedFeature(RegistryEntry<ConfiguredFeature<?, ?>> registryEntry, List<PlacementModifier> placementModifiers) {
/*    */     this.feature = registryEntry;
/*    */     this.placementModifiers = placementModifiers;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/PlacedFeature;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/PlacedFeature;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/PlacedFeature;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/PlacedFeature;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<ConfiguredFeature<?, ?>> feature() {
/*    */     return this.feature;
/*    */   }
/*    */   
/*    */   public List<PlacementModifier> placementModifiers() {
/*    */     return this.placementModifiers;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\PlacedFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */