/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*    */ import net.fabricmc.fabric.api.block.v1.FabricBlockState;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.state.property.Property;
/*    */ 
/*    */ public class BlockState extends AbstractBlock.AbstractBlockState implements FabricBlockState {
/*    */   public static final Codec<BlockState> CODEC = createCodec(Registries.BLOCK.getCodec(), Block::getDefaultState).stable();
/*    */   
/*    */   public BlockState(Block block, Reference2ObjectArrayMap<Property<?>, Comparable<?>> reference2ObjectArrayMap, MapCodec<BlockState> mapCodec) {
/* 14 */     super(block, reference2ObjectArrayMap, mapCodec);
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState asBlockState() {
/* 19 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BlockState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */