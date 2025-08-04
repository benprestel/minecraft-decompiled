/*    */ package net.minecraft.entity.spawn;
/*    */ 
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public final class SpawnContext extends Record {
/*    */   public static SpawnContext of(ServerWorldAccess world, BlockPos pos) {
/* 10 */     RegistryEntry<Biome> registryEntry = world.getBiome(pos);
/* 11 */     return new SpawnContext(pos, world, registryEntry);
/*    */   }
/*    */   
/*    */   private final BlockPos pos;
/*    */   private final ServerWorldAccess world;
/*    */   private final RegistryEntry<Biome> biome;
/*    */   
/*    */   public SpawnContext(BlockPos blockPos, ServerWorldAccess serverWorldAccess, RegistryEntry<Biome> registryEntry) {
/*    */     this.pos = blockPos;
/*    */     this.world = serverWorldAccess;
/*    */     this.biome = registryEntry;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/spawn/SpawnContext;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/SpawnContext;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/spawn/SpawnContext;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/SpawnContext;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/spawn/SpawnContext;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/spawn/SpawnContext;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public ServerWorldAccess world() {
/*    */     return this.world;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Biome> biome() {
/*    */     return this.biome;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\spawn\SpawnContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */