/*   */ package net.minecraft.world.gen.root;
/*   */ import com.mojang.datafixers.kinds.App;
/*   */ import com.mojang.serialization.Codec;
/*   */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*   */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*   */ 
/*   */ public final class AboveRootPlacement extends Record {
/*   */   static {
/* 9 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("above_root_provider").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("above_root_placement_chance").forGetter(())).apply((Applicative)instance, AboveRootPlacement::new));
/*   */   }
/*   */   
/*   */   private final BlockStateProvider aboveRootProvider;
/*   */   private final float aboveRootPlacementChance;
/*   */   public static final Codec<AboveRootPlacement> CODEC;
/*   */   
/*   */   public AboveRootPlacement(BlockStateProvider blockStateProvider, float f) {
/*   */     this.aboveRootProvider = blockStateProvider;
/*   */     this.aboveRootPlacementChance = f;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/root/AboveRootPlacement;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/world/gen/root/AboveRootPlacement;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/root/AboveRootPlacement;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/world/gen/root/AboveRootPlacement;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/root/AboveRootPlacement;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/world/gen/root/AboveRootPlacement;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public BlockStateProvider aboveRootProvider() {
/*   */     return this.aboveRootProvider;
/*   */   }
/*   */   
/*   */   public float aboveRootPlacementChance() {
/*   */     return this.aboveRootPlacementChance;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\root\AboveRootPlacement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */