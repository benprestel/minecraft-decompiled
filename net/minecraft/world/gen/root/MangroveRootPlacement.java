/*    */ package net.minecraft.world.gen.root;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public final class MangroveRootPlacement extends Record {
/*    */   private final RegistryEntryList<Block> canGrowThrough;
/*    */   private final RegistryEntryList<Block> muddyRootsIn;
/*    */   private final BlockStateProvider muddyRootsProvider;
/*    */   
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.BLOCK).fieldOf("can_grow_through").forGetter(()), (App)RegistryCodecs.entryList(RegistryKeys.BLOCK).fieldOf("muddy_roots_in").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("muddy_roots_provider").forGetter(()), (App)Codec.intRange(1, 12).fieldOf("max_root_width").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("max_root_length").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("random_skew_chance").forGetter(())).apply((Applicative)instance, MangroveRootPlacement::new));
/*    */   }
/*    */   
/*    */   private final int maxRootWidth;
/*    */   private final int maxRootLength;
/*    */   private final float randomSkewChance;
/*    */   public static final Codec<MangroveRootPlacement> CODEC;
/*    */   
/*    */   public MangroveRootPlacement(RegistryEntryList<Block> registryEntryList, RegistryEntryList<Block> registryEntryList2, BlockStateProvider blockStateProvider, int i, int j, float f) {
/*    */     this.canGrowThrough = registryEntryList;
/*    */     this.muddyRootsIn = registryEntryList2;
/*    */     this.muddyRootsProvider = blockStateProvider;
/*    */     this.maxRootWidth = i;
/*    */     this.maxRootLength = j;
/*    */     this.randomSkewChance = f;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/root/MangroveRootPlacement;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/root/MangroveRootPlacement;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/root/MangroveRootPlacement;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/root/MangroveRootPlacement;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/root/MangroveRootPlacement;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/root/MangroveRootPlacement;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Block> canGrowThrough() {
/*    */     return this.canGrowThrough;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Block> muddyRootsIn() {
/*    */     return this.muddyRootsIn;
/*    */   }
/*    */   
/*    */   public BlockStateProvider muddyRootsProvider() {
/*    */     return this.muddyRootsProvider;
/*    */   }
/*    */   
/*    */   public int maxRootWidth() {
/*    */     return this.maxRootWidth;
/*    */   }
/*    */   
/*    */   public int maxRootLength() {
/*    */     return this.maxRootLength;
/*    */   }
/*    */   
/*    */   public float randomSkewChance() {
/*    */     return this.randomSkewChance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\root\MangroveRootPlacement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */