/*   */ package net.minecraft.entity.spawn;
/*   */ import com.mojang.serialization.Codec;
/*   */ import com.mojang.serialization.MapCodec;
/*   */ import net.minecraft.entity.VariantSelectorProvider;
/*   */ import net.minecraft.registry.Registries;
/*   */ 
/*   */ public interface SpawnCondition extends VariantSelectorProvider.SelectorCondition<SpawnContext> {
/*   */   static {
/* 9 */     CODEC = Registries.SPAWN_CONDITION_TYPE.getCodec().dispatch(SpawnCondition::getCodec, codec -> codec);
/*   */   }
/*   */   
/*   */   public static final Codec<SpawnCondition> CODEC;
/*   */   
/*   */   MapCodec<? extends SpawnCondition> getCodec();
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\spawn\SpawnCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */