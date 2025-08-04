/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.sound.BlockSoundGroup;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class BlockSetType
/*     */   extends Record
/*     */ {
/*     */   private final String name;
/*     */   private final boolean canOpenByHand;
/*     */   private final boolean canOpenByWindCharge;
/*     */   private final boolean canButtonBeActivatedByArrows;
/*     */   private final ActivationRule pressurePlateSensitivity;
/*     */   private final BlockSoundGroup soundType;
/*     */   private final SoundEvent doorClose;
/*     */   private final SoundEvent doorOpen;
/*     */   private final SoundEvent trapdoorClose;
/*     */   private final SoundEvent trapdoorOpen;
/*     */   private final SoundEvent pressurePlateClickOff;
/*     */   private final SoundEvent pressurePlateClickOn;
/*     */   private final SoundEvent buttonClickOff;
/*     */   private final SoundEvent buttonClickOn;
/*     */   private static final Map<String, BlockSetType> VALUES = (Map<String, BlockSetType>)new Object2ObjectArrayMap();
/*     */   public static final Codec<BlockSetType> CODEC = Codec.stringResolver(BlockSetType::name, VALUES::get);
/*     */   public static final BlockSetType IRON = register(new BlockSetType("iron", false, false, false, ActivationRule.EVERYTHING, BlockSoundGroup.IRON, SoundEvents.BLOCK_IRON_DOOR_CLOSE, SoundEvents.BLOCK_IRON_DOOR_OPEN, SoundEvents.BLOCK_IRON_TRAPDOOR_CLOSE, SoundEvents.BLOCK_IRON_TRAPDOOR_OPEN, SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF, SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType COPPER = register(new BlockSetType("copper", true, true, false, ActivationRule.EVERYTHING, BlockSoundGroup.COPPER, SoundEvents.BLOCK_COPPER_DOOR_CLOSE, SoundEvents.BLOCK_COPPER_DOOR_OPEN, SoundEvents.BLOCK_COPPER_TRAPDOOR_CLOSE, SoundEvents.BLOCK_COPPER_TRAPDOOR_OPEN, SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF, SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType GOLD = register(new BlockSetType("gold", false, true, false, ActivationRule.EVERYTHING, BlockSoundGroup.METAL, SoundEvents.BLOCK_IRON_DOOR_CLOSE, SoundEvents.BLOCK_IRON_DOOR_OPEN, SoundEvents.BLOCK_IRON_TRAPDOOR_CLOSE, SoundEvents.BLOCK_IRON_TRAPDOOR_OPEN, SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF, SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType STONE = register(new BlockSetType("stone", true, true, false, ActivationRule.MOBS, BlockSoundGroup.STONE, SoundEvents.BLOCK_IRON_DOOR_CLOSE, SoundEvents.BLOCK_IRON_DOOR_OPEN, SoundEvents.BLOCK_IRON_TRAPDOOR_CLOSE, SoundEvents.BLOCK_IRON_TRAPDOOR_OPEN, SoundEvents.BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF, SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType POLISHED_BLACKSTONE = register(new BlockSetType("polished_blackstone", true, true, false, ActivationRule.MOBS, BlockSoundGroup.STONE, SoundEvents.BLOCK_IRON_DOOR_CLOSE, SoundEvents.BLOCK_IRON_DOOR_OPEN, SoundEvents.BLOCK_IRON_TRAPDOOR_CLOSE, SoundEvents.BLOCK_IRON_TRAPDOOR_OPEN, SoundEvents.BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_STONE_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF, SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType OAK = register(new BlockSetType("oak"));
/*     */   public static final BlockSetType SPRUCE = register(new BlockSetType("spruce"));
/*     */   public static final BlockSetType BIRCH = register(new BlockSetType("birch"));
/*     */   public static final BlockSetType ACACIA = register(new BlockSetType("acacia"));
/*     */   public static final BlockSetType CHERRY = register(new BlockSetType("cherry", true, true, true, ActivationRule.EVERYTHING, BlockSoundGroup.CHERRY_WOOD, SoundEvents.BLOCK_CHERRY_WOOD_DOOR_CLOSE, SoundEvents.BLOCK_CHERRY_WOOD_DOOR_OPEN, SoundEvents.BLOCK_CHERRY_WOOD_TRAPDOOR_CLOSE, SoundEvents.BLOCK_CHERRY_WOOD_TRAPDOOR_OPEN, SoundEvents.BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_CHERRY_WOOD_BUTTON_CLICK_OFF, SoundEvents.BLOCK_CHERRY_WOOD_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType JUNGLE = register(new BlockSetType("jungle"));
/*     */   public static final BlockSetType DARK_OAK = register(new BlockSetType("dark_oak"));
/*     */   public static final BlockSetType PALE_OAK = register(new BlockSetType("pale_oak"));
/*     */   public static final BlockSetType CRIMSON = register(new BlockSetType("crimson", true, true, true, ActivationRule.EVERYTHING, BlockSoundGroup.NETHER_WOOD, SoundEvents.BLOCK_NETHER_WOOD_DOOR_CLOSE, SoundEvents.BLOCK_NETHER_WOOD_DOOR_OPEN, SoundEvents.BLOCK_NETHER_WOOD_TRAPDOOR_CLOSE, SoundEvents.BLOCK_NETHER_WOOD_TRAPDOOR_OPEN, SoundEvents.BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_NETHER_WOOD_BUTTON_CLICK_OFF, SoundEvents.BLOCK_NETHER_WOOD_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType WARPED = register(new BlockSetType("warped", true, true, true, ActivationRule.EVERYTHING, BlockSoundGroup.NETHER_WOOD, SoundEvents.BLOCK_NETHER_WOOD_DOOR_CLOSE, SoundEvents.BLOCK_NETHER_WOOD_DOOR_OPEN, SoundEvents.BLOCK_NETHER_WOOD_TRAPDOOR_CLOSE, SoundEvents.BLOCK_NETHER_WOOD_TRAPDOOR_OPEN, SoundEvents.BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_NETHER_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_NETHER_WOOD_BUTTON_CLICK_OFF, SoundEvents.BLOCK_NETHER_WOOD_BUTTON_CLICK_ON));
/*     */   public static final BlockSetType MANGROVE = register(new BlockSetType("mangrove"));
/*     */   public static final BlockSetType BAMBOO = register(new BlockSetType("bamboo", true, true, true, ActivationRule.EVERYTHING, BlockSoundGroup.BAMBOO_WOOD, SoundEvents.BLOCK_BAMBOO_WOOD_DOOR_CLOSE, SoundEvents.BLOCK_BAMBOO_WOOD_DOOR_OPEN, SoundEvents.BLOCK_BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BLOCK_BAMBOO_WOOD_TRAPDOOR_OPEN, SoundEvents.BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_BAMBOO_WOOD_BUTTON_CLICK_OFF, SoundEvents.BLOCK_BAMBOO_WOOD_BUTTON_CLICK_ON));
/*     */   
/*     */   public BlockSetType(String name) {
/* 202 */     this(name, true, true, true, ActivationRule.EVERYTHING, BlockSoundGroup.WOOD, SoundEvents.BLOCK_WOODEN_DOOR_CLOSE, SoundEvents.BLOCK_WOODEN_DOOR_OPEN, SoundEvents.BLOCK_WOODEN_TRAPDOOR_CLOSE, SoundEvents.BLOCK_WOODEN_TRAPDOOR_OPEN, SoundEvents.BLOCK_WOODEN_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_WOODEN_PRESSURE_PLATE_CLICK_ON, SoundEvents.BLOCK_WOODEN_BUTTON_CLICK_OFF, SoundEvents.BLOCK_WOODEN_BUTTON_CLICK_ON);
/*     */   }
/*     */   public BlockSetType(String string, boolean bl, boolean bl2, boolean bl3, ActivationRule activationRule, BlockSoundGroup blockSoundGroup, SoundEvent soundEvent, SoundEvent soundEvent2, SoundEvent soundEvent3, SoundEvent soundEvent4, SoundEvent soundEvent5, SoundEvent soundEvent6, SoundEvent soundEvent7, SoundEvent soundEvent8) {
/*     */     this.name = string;
/*     */     this.canOpenByHand = bl;
/*     */     this.canOpenByWindCharge = bl2;
/*     */     this.canButtonBeActivatedByArrows = bl3;
/*     */     this.pressurePlateSensitivity = activationRule;
/*     */     this.soundType = blockSoundGroup;
/*     */     this.doorClose = soundEvent;
/*     */     this.doorOpen = soundEvent2;
/*     */     this.trapdoorClose = soundEvent3;
/*     */     this.trapdoorOpen = soundEvent4;
/*     */     this.pressurePlateClickOff = soundEvent5;
/*     */     this.pressurePlateClickOn = soundEvent6;
/*     */     this.buttonClickOff = soundEvent7;
/*     */     this.buttonClickOn = soundEvent8;
/*     */   }
/* 220 */   private static BlockSetType register(BlockSetType blockSetType) { VALUES.put(blockSetType.name, blockSetType);
/* 221 */     return blockSetType; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/BlockSetType;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/block/BlockSetType; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/BlockSetType;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/block/BlockSetType; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/BlockSetType;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/block/BlockSetType;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/* 225 */   public String name() { return this.name; } public boolean canOpenByHand() { return this.canOpenByHand; } public boolean canOpenByWindCharge() { return this.canOpenByWindCharge; } public boolean canButtonBeActivatedByArrows() { return this.canButtonBeActivatedByArrows; } public ActivationRule pressurePlateSensitivity() { return this.pressurePlateSensitivity; } public BlockSoundGroup soundType() { return this.soundType; } public SoundEvent doorClose() { return this.doorClose; } public SoundEvent doorOpen() { return this.doorOpen; } public SoundEvent trapdoorClose() { return this.trapdoorClose; } public SoundEvent trapdoorOpen() { return this.trapdoorOpen; } public SoundEvent pressurePlateClickOff() { return this.pressurePlateClickOff; } public static Stream<BlockSetType> stream() { return VALUES.values().stream(); } public SoundEvent pressurePlateClickOn() { return this.pressurePlateClickOn; } public SoundEvent buttonClickOff() { return this.buttonClickOff; } public SoundEvent buttonClickOn() { return this.buttonClickOn; } static { Objects.requireNonNull(VALUES); } public enum ActivationRule { EVERYTHING, MOBS; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BlockSetType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */