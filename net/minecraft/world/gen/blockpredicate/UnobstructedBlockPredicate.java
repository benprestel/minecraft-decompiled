/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ final class UnobstructedBlockPredicate extends Record implements BlockPredicate {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Vec3i.CODEC.optionalFieldOf("offset", Vec3i.ZERO).forGetter(UnobstructedBlockPredicate::offset)).apply((Applicative)instance, UnobstructedBlockPredicate::new));
/*    */   }
/*    */   private final Vec3i offset;
/*    */   public static MapCodec<UnobstructedBlockPredicate> CODEC;
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 18 */     return BlockPredicateType.UNOBSTRUCTED;
/*    */   }
/*    */   
/*    */   public boolean test(StructureWorldAccess structureWorldAccess, BlockPos blockPos) {
/* 22 */     return structureWorldAccess.doesNotIntersectEntities(null, VoxelShapes.fullCube().offset((Vec3i)blockPos));
/*    */   }
/*    */   
/*    */   UnobstructedBlockPredicate(Vec3i vec3i) {
/*    */     this.offset = vec3i;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/blockpredicate/UnobstructedBlockPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/blockpredicate/UnobstructedBlockPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/blockpredicate/UnobstructedBlockPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/blockpredicate/UnobstructedBlockPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/blockpredicate/UnobstructedBlockPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/blockpredicate/UnobstructedBlockPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Vec3i offset() {
/*    */     return this.offset;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\UnobstructedBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */