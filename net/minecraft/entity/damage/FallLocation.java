/*    */ package net.minecraft.entity.damage;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public final class FallLocation
/*    */   extends Record
/*    */ {
/*    */   private final String id;
/*    */   public static final FallLocation GENERIC = new FallLocation("generic");
/*    */   public static final FallLocation LADDER = new FallLocation("ladder");
/*    */   public static final FallLocation VINES = new FallLocation("vines");
/*    */   public static final FallLocation WEEPING_VINES = new FallLocation("weeping_vines");
/*    */   
/*    */   public static FallLocation fromBlockState(BlockState state) {
/* 22 */     if (state.isOf(Blocks.LADDER) || state.isIn(BlockTags.TRAPDOORS))
/* 23 */       return LADDER; 
/* 24 */     if (state.isOf(Blocks.VINE))
/* 25 */       return VINES; 
/* 26 */     if (state.isOf(Blocks.WEEPING_VINES) || state.isOf(Blocks.WEEPING_VINES_PLANT))
/* 27 */       return WEEPING_VINES; 
/* 28 */     if (state.isOf(Blocks.TWISTING_VINES) || state.isOf(Blocks.TWISTING_VINES_PLANT)) {
/* 29 */       return TWISTING_VINES;
/*    */     }
/* 31 */     return state.isOf(Blocks.SCAFFOLDING) ? SCAFFOLDING : OTHER_CLIMBABLE;
/*    */   } public static final FallLocation TWISTING_VINES = new FallLocation("twisting_vines"); public static final FallLocation SCAFFOLDING = new FallLocation("scaffolding"); public static final FallLocation OTHER_CLIMBABLE = new FallLocation("other_climbable"); public static final FallLocation WATER = new FallLocation("water"); public FallLocation(String string) {
/*    */     this.id = string;
/*    */   }
/*    */   @Nullable
/*    */   public static FallLocation fromEntity(LivingEntity entity) {
/* 37 */     Optional<BlockPos> optional = entity.getClimbingPos();
/* 38 */     if (optional.isPresent()) {
/* 39 */       BlockState blockState = entity.getWorld().getBlockState(optional.get());
/* 40 */       return fromBlockState(blockState);
/*    */     } 
/* 42 */     return entity.isTouchingWater() ? WATER : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getDeathMessageKey() {
/* 47 */     return "death.fell.accident." + this.id;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/damage/FallLocation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/damage/FallLocation;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/damage/FallLocation;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/damage/FallLocation;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/damage/FallLocation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/damage/FallLocation;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String id() {
/*    */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\FallLocation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */