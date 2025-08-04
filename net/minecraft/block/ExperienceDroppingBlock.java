/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public class ExperienceDroppingBlock extends Block {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)IntProvider.createValidatingCodec(0, 10).fieldOf("experience").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, ExperienceDroppingBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<ExperienceDroppingBlock> CODEC;
/*    */   private final IntProvider experienceDropped;
/*    */   
/*    */   public MapCodec<? extends ExperienceDroppingBlock> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ExperienceDroppingBlock(IntProvider experienceDropped, AbstractBlock.Settings settings) {
/* 23 */     super(settings);
/* 24 */     this.experienceDropped = experienceDropped;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 29 */     super.onStacksDropped(state, world, pos, tool, dropExperience);
/* 30 */     if (dropExperience)
/* 31 */       dropExperienceWhenMined(world, pos, tool, this.experienceDropped); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ExperienceDroppingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */