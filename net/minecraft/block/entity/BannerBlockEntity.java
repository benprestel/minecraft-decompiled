/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.AbstractBannerBlock;
/*     */ import net.minecraft.block.BannerBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BannerPatternsComponent;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Nameable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BannerBlockEntity
/*     */   extends BlockEntity
/*     */   implements Nameable {
/*     */   public static final int MAX_PATTERN_COUNT = 6;
/*     */   private static final String PATTERNS_KEY = "patterns";
/*     */   
/*     */   public BannerBlockEntity(BlockPos pos, BlockState state) {
/*  32 */     this(pos, state, ((AbstractBannerBlock)state.getBlock()).getColor());
/*     */   } @Nullable
/*     */   private Text customName; private final DyeColor baseColor; private BannerPatternsComponent patterns;
/*     */   public BannerBlockEntity(BlockPos pos, BlockState state, DyeColor baseColor) {
/*  36 */     super(BlockEntityType.BANNER, pos, state); this.patterns = BannerPatternsComponent.DEFAULT;
/*  37 */     this.baseColor = baseColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getName() {
/*  42 */     return (Text)((this.customName != null) ? this.customName : Text.translatable("block.minecraft.banner"));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Text getCustomName() {
/*  48 */     return this.customName;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  53 */     super.writeData(view);
/*  54 */     if (!this.patterns.equals(BannerPatternsComponent.DEFAULT)) {
/*  55 */       view.put("patterns", BannerPatternsComponent.CODEC, this.patterns);
/*     */     }
/*     */     
/*  58 */     view.putNullable("CustomName", TextCodecs.CODEC, this.customName);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  63 */     super.readData(view);
/*  64 */     this.customName = tryParseCustomName(view, "CustomName");
/*  65 */     this.patterns = view.read("patterns", BannerPatternsComponent.CODEC).orElse(BannerPatternsComponent.DEFAULT);
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/*  69 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/*  74 */     return createNbt(registries);
/*     */   }
/*     */   
/*     */   public BannerPatternsComponent getPatterns() {
/*  78 */     return this.patterns;
/*     */   }
/*     */   
/*     */   public ItemStack getPickStack() {
/*  82 */     ItemStack itemStack = new ItemStack((ItemConvertible)BannerBlock.getForColor(this.baseColor));
/*  83 */     itemStack.applyComponentsFrom(createComponentMap());
/*  84 */     return itemStack;
/*     */   }
/*     */   
/*     */   public DyeColor getColorForState() {
/*  88 */     return this.baseColor;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/*  93 */     super.readComponents(components);
/*  94 */     this.patterns = (BannerPatternsComponent)components.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT);
/*  95 */     this.customName = (Text)components.get(DataComponentTypes.CUSTOM_NAME);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 100 */     super.addComponents(builder);
/* 101 */     builder.add(DataComponentTypes.BANNER_PATTERNS, this.patterns);
/* 102 */     builder.add(DataComponentTypes.CUSTOM_NAME, this.customName);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 107 */     view.remove("patterns");
/* 108 */     view.remove("CustomName");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BannerBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */