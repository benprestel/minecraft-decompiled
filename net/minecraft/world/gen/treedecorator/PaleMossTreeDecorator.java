/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*    */ import net.minecraft.world.gen.feature.VegetationConfiguredFeatures;
/*    */ import org.apache.commons.lang3.mutable.Mutable;
/*    */ import org.apache.commons.lang3.mutable.MutableObject;
/*    */ 
/*    */ public class PaleMossTreeDecorator extends TreeDecorator {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.floatRange(0.0F, 1.0F).fieldOf("leaves_probability").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("trunk_probability").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("ground_probability").forGetter(())).apply((Applicative)instance, PaleMossTreeDecorator::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<PaleMossTreeDecorator> CODEC;
/*    */   
/*    */   private final float leavesProbability;
/*    */   
/*    */   private final float trunkProbability;
/*    */   
/*    */   private final float groundProbability;
/*    */   
/*    */   protected TreeDecoratorType<?> getType() {
/* 34 */     return TreeDecoratorType.PALE_MOSS;
/*    */   }
/*    */   
/*    */   public PaleMossTreeDecorator(float leavesProbability, float trunkProbability, float groundProbability) {
/* 38 */     this.leavesProbability = leavesProbability;
/* 39 */     this.trunkProbability = trunkProbability;
/* 40 */     this.groundProbability = groundProbability;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generate(TreeDecorator.Generator generator) {
/* 45 */     Random random = generator.getRandom();
/* 46 */     StructureWorldAccess structureWorldAccess = (StructureWorldAccess)generator.getWorld();
/* 47 */     List<BlockPos> list = Util.copyShuffled(generator.getLogPositions(), random);
/* 48 */     if (list.isEmpty())
/* 49 */       return;  MutableObject mutableObject = new MutableObject(list.getFirst());
/* 50 */     list.forEach(pos -> {
/*    */           if (pos.getY() < ((BlockPos)mutable.getValue()).getY()) {
/*    */             mutable.setValue(pos);
/*    */           }
/*    */         });
/* 55 */     BlockPos blockPos = (BlockPos)mutableObject.getValue();
/* 56 */     if (random.nextFloat() < this.groundProbability) {
/* 57 */       structureWorldAccess.getRegistryManager()
/* 58 */         .getOptional(RegistryKeys.CONFIGURED_FEATURE)
/* 59 */         .flatMap(registry -> registry.getOptional(VegetationConfiguredFeatures.PALE_MOSS_PATCH))
/*    */         
/* 61 */         .ifPresent(entry -> ((ConfiguredFeature)entry.value()).generate(structureWorldAccess, structureWorldAccess.toServerWorld().getChunkManager().getChunkGenerator(), random, blockPos.up()));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 66 */     generator.getLogPositions().forEach(pos -> {
/*    */           if (random.nextFloat() < this.trunkProbability) {
/*    */             BlockPos blockPos = pos.down();
/*    */             if (generator.isAir(blockPos)) {
/*    */               decorate(blockPos, generator);
/*    */             }
/*    */           } 
/*    */         });
/* 74 */     generator.getLeavesPositions().forEach(pos -> {
/*    */           if (random.nextFloat() < this.leavesProbability) {
/*    */             BlockPos blockPos = pos.down();
/*    */             if (generator.isAir(blockPos)) {
/*    */               decorate(blockPos, generator);
/*    */             }
/*    */           } 
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   private static void decorate(BlockPos pos, TreeDecorator.Generator generator) {
/* 86 */     while (generator.isAir(pos.down()) && generator.getRandom().nextFloat() >= 0.5D) {
/* 87 */       generator.replace(pos, (BlockState)Blocks.PALE_HANGING_MOSS.getDefaultState().with((Property)HangingMossBlock.TIP, Boolean.valueOf(false)));
/* 88 */       pos = pos.down();
/*    */     } 
/*    */     
/* 91 */     generator.replace(pos, (BlockState)Blocks.PALE_HANGING_MOSS.getDefaultState().with((Property)HangingMossBlock.TIP, Boolean.valueOf(true)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\PaleMossTreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */