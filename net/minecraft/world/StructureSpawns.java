/*    */ package net.minecraft.world;public final class StructureSpawns extends Record { private final BoundingBox boundingBox;
/*    */   private final Pool<SpawnSettings.SpawnEntry> spawns;
/*    */   public static final Codec<StructureSpawns> CODEC;
/*    */   
/*    */   public StructureSpawns(BoundingBox boundingBox, Pool<SpawnSettings.SpawnEntry> pool) {
/*    */     this.boundingBox = boundingBox;
/*    */     this.spawns = pool;
/*    */   }
/*    */   
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BoundingBox.CODEC.fieldOf("bounding_box").forGetter(StructureSpawns::boundingBox), (App)Pool.createCodec(SpawnSettings.SpawnEntry.CODEC).fieldOf("spawns").forGetter(StructureSpawns::spawns)).apply((Applicative)instance, StructureSpawns::new));
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/StructureSpawns;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/StructureSpawns;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/StructureSpawns;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/StructureSpawns;
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/StructureSpawns;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/StructureSpawns;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public BoundingBox boundingBox() {
/*    */     return this.boundingBox;
/*    */   } public Pool<SpawnSettings.SpawnEntry> spawns() {
/*    */     return this.spawns;
/*    */   }
/*    */   public enum BoundingBox implements StringIdentifiable { PIECE("piece"),
/*    */     STRUCTURE("full");
/*    */     BoundingBox(String name) {
/* 26 */       this.name = name;
/*    */     }
/*    */     public static final Codec<BoundingBox> CODEC = (Codec<BoundingBox>)StringIdentifiable.createCodec(BoundingBox::values); private final String name;
/*    */     
/*    */     public String asString() {
/* 31 */       return this.name;
/*    */     }
/*    */     
/*    */     static {
/*    */     
/*    */     } }
/*    */    }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\StructureSpawns.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */