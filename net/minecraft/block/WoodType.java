/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.sound.BlockSoundGroup;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WoodType
/*    */   extends Record
/*    */ {
/*    */   private final String name;
/*    */   private final BlockSetType setType;
/*    */   private final BlockSoundGroup soundType;
/*    */   private final BlockSoundGroup hangingSignSoundType;
/*    */   private final SoundEvent fenceGateClose;
/*    */   private final SoundEvent fenceGateOpen;
/*    */   private static final Map<String, WoodType> VALUES = (Map<String, WoodType>)new Object2ObjectArrayMap();
/*    */   public static final Codec<WoodType> CODEC = Codec.stringResolver(WoodType::name, VALUES::get);
/*    */   public static final WoodType OAK = register(new WoodType("oak", BlockSetType.OAK));
/*    */   public static final WoodType SPRUCE = register(new WoodType("spruce", BlockSetType.SPRUCE));
/*    */   public static final WoodType BIRCH = register(new WoodType("birch", BlockSetType.BIRCH));
/*    */   public static final WoodType ACACIA = register(new WoodType("acacia", BlockSetType.ACACIA));
/*    */   public static final WoodType CHERRY = register(new WoodType("cherry", BlockSetType.CHERRY, BlockSoundGroup.CHERRY_WOOD, BlockSoundGroup.CHERRY_WOOD_HANGING_SIGN, SoundEvents.BLOCK_CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.BLOCK_CHERRY_WOOD_FENCE_GATE_OPEN));
/*    */   public static final WoodType JUNGLE = register(new WoodType("jungle", BlockSetType.JUNGLE));
/*    */   public static final WoodType DARK_OAK = register(new WoodType("dark_oak", BlockSetType.DARK_OAK));
/*    */   public static final WoodType PALE_OAK = register(new WoodType("pale_oak", BlockSetType.PALE_OAK));
/*    */   public static final WoodType CRIMSON = register(new WoodType("crimson", BlockSetType.CRIMSON, BlockSoundGroup.NETHER_WOOD, BlockSoundGroup.NETHER_WOOD_HANGING_SIGN, SoundEvents.BLOCK_NETHER_WOOD_FENCE_GATE_CLOSE, SoundEvents.BLOCK_NETHER_WOOD_FENCE_GATE_OPEN));
/*    */   public static final WoodType WARPED = register(new WoodType("warped", BlockSetType.WARPED, BlockSoundGroup.NETHER_WOOD, BlockSoundGroup.NETHER_WOOD_HANGING_SIGN, SoundEvents.BLOCK_NETHER_WOOD_FENCE_GATE_CLOSE, SoundEvents.BLOCK_NETHER_WOOD_FENCE_GATE_OPEN));
/*    */   public static final WoodType MANGROVE = register(new WoodType("mangrove", BlockSetType.MANGROVE));
/*    */   public static final WoodType BAMBOO = register(new WoodType("bamboo", BlockSetType.BAMBOO, BlockSoundGroup.BAMBOO_WOOD, BlockSoundGroup.BAMBOO_WOOD_HANGING_SIGN, SoundEvents.BLOCK_BAMBOO_WOOD_FENCE_GATE_CLOSE, SoundEvents.BLOCK_BAMBOO_WOOD_FENCE_GATE_OPEN));
/*    */   
/*    */   public WoodType(String name, BlockSetType setType) {
/* 66 */     this(name, setType, BlockSoundGroup.WOOD, BlockSoundGroup.HANGING_SIGN, SoundEvents.BLOCK_FENCE_GATE_CLOSE, SoundEvents.BLOCK_FENCE_GATE_OPEN);
/*    */   }
/*    */   
/*    */   private static WoodType register(WoodType type) {
/* 70 */     VALUES.put(type.name(), type);
/* 71 */     return type;
/*    */   } public WoodType(String string, BlockSetType blockSetType, BlockSoundGroup blockSoundGroup, BlockSoundGroup blockSoundGroup2, SoundEvent soundEvent, SoundEvent soundEvent2) { this.name = string; this.setType = blockSetType; this.soundType = blockSoundGroup;
/*    */     this.hangingSignSoundType = blockSoundGroup2;
/*    */     this.fenceGateClose = soundEvent;
/* 75 */     this.fenceGateOpen = soundEvent2; } public static Stream<WoodType> stream() { return VALUES.values().stream(); }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/WoodType;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/WoodType;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/WoodType;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/WoodType;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/WoodType;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/WoodType;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String name() {
/*    */     return this.name;
/*    */   }
/*    */   
/*    */   public BlockSetType setType() {
/*    */     return this.setType;
/*    */   }
/*    */   
/*    */   public BlockSoundGroup soundType() {
/*    */     return this.soundType;
/*    */   }
/*    */   
/*    */   public BlockSoundGroup hangingSignSoundType() {
/*    */     return this.hangingSignSoundType;
/*    */   }
/*    */   
/*    */   public SoundEvent fenceGateClose() {
/*    */     return this.fenceGateClose;
/*    */   }
/*    */   
/*    */   public SoundEvent fenceGateOpen() {
/*    */     return this.fenceGateOpen;
/*    */   }
/*    */   
/*    */   static {
/*    */     Objects.requireNonNull(VALUES);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WoodType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */