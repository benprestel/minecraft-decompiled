/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.TestBlock;
/*     */ import net.minecraft.block.enums.TestBlockMode;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class TestBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String DEFAULT_MESSAGE = "";
/*     */   private static final boolean DEFAULT_POWERED = false;
/*     */   
/*     */   public TestBlockEntity(BlockPos pos, BlockState state) {
/*  28 */     super(BlockEntityType.TEST_BLOCK, pos, state); this.message = ""; this.powered = false;
/*  29 */     this.mode = (TestBlockMode)state.get((Property)TestBlock.MODE);
/*     */   }
/*     */   private TestBlockMode mode; private String message; private boolean powered; private boolean triggered;
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  34 */     view.put("mode", TestBlockMode.CODEC, this.mode);
/*  35 */     view.putString("message", this.message);
/*  36 */     view.putBoolean("powered", this.powered);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  41 */     this.mode = view.read("mode", TestBlockMode.CODEC).orElse(TestBlockMode.FAIL);
/*  42 */     this.message = view.getString("message", "");
/*  43 */     this.powered = view.getBoolean("powered", false);
/*     */   }
/*     */   
/*     */   private void update() {
/*  47 */     if (this.world == null)
/*  48 */       return;  BlockPos blockPos = getPos();
/*  49 */     BlockState blockState = this.world.getBlockState(blockPos);
/*  50 */     if (blockState.isOf(Blocks.TEST_BLOCK)) {
/*  51 */       this.world.setBlockState(blockPos, (BlockState)blockState.with((Property)TestBlock.MODE, (Comparable)this.mode), 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/*  58 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/*  63 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public boolean isPowered() {
/*  67 */     return this.powered;
/*     */   }
/*     */   
/*     */   public void setPowered(boolean powered) {
/*  71 */     this.powered = powered;
/*     */   }
/*     */   
/*     */   public TestBlockMode getMode() {
/*  75 */     return this.mode;
/*     */   }
/*     */   
/*     */   public void setMode(TestBlockMode mode) {
/*  79 */     this.mode = mode;
/*  80 */     update();
/*     */   }
/*     */   
/*     */   private Block getBlock() {
/*  84 */     return getCachedState().getBlock();
/*     */   }
/*     */   
/*     */   public void reset() {
/*  88 */     this.triggered = false;
/*  89 */     if (this.mode == TestBlockMode.START && this.world != null) {
/*  90 */       setPowered(false);
/*  91 */       this.world.updateNeighbors(getPos(), getBlock());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void trigger() {
/*  96 */     if (this.mode == TestBlockMode.START && this.world != null) {
/*  97 */       setPowered(true);
/*  98 */       BlockPos blockPos = getPos();
/*  99 */       this.world.updateNeighbors(blockPos, getBlock());
/* 100 */       this.world.getBlockTickScheduler().isTicking(blockPos, getBlock());
/* 101 */       logMessage(); return;
/*     */     } 
/* 103 */     if (this.mode == TestBlockMode.LOG) {
/* 104 */       logMessage();
/*     */     }
/*     */     
/* 107 */     this.triggered = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void logMessage() {
/* 112 */     if (!this.message.isBlank()) {
/* 113 */       LOGGER.info("Test {} (at {}): {}", new Object[] { this.mode.asString(), getPos(), this.message });
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean hasTriggered() {
/* 118 */     return this.triggered;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/* 122 */     return this.message;
/*     */   }
/*     */   
/*     */   public void setMessage(String message) {
/* 126 */     this.message = message;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\TestBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */