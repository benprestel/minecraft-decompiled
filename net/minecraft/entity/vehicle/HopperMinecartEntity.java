/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.Hopper;
/*     */ import net.minecraft.block.entity.HopperBlockEntity;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.screen.HopperScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class HopperMinecartEntity extends StorageMinecartEntity implements Hopper {
/*     */   private static final boolean DEFAULT_ENABLED = true;
/*     */   
/*     */   public HopperMinecartEntity(EntityType<? extends HopperMinecartEntity> entityType, World world) {
/*  28 */     super(entityType, world); this.enabled = true; this.hopperTicked = false;
/*     */   }
/*     */   private boolean enabled; private boolean hopperTicked;
/*     */   
/*     */   public BlockState getDefaultContainedBlock() {
/*  33 */     return Blocks.HOPPER.getDefaultState();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDefaultBlockOffset() {
/*  38 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  43 */     return 5;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onActivatorRail(int x, int y, int z, boolean powered) {
/*  48 */     boolean bl = !powered;
/*  49 */     if (bl != isEnabled()) {
/*  50 */       setEnabled(bl);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isEnabled() {
/*  55 */     return this.enabled;
/*     */   }
/*     */   
/*     */   public void setEnabled(boolean enabled) {
/*  59 */     this.enabled = enabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getHopperX() {
/*  64 */     return getX();
/*     */   }
/*     */ 
/*     */   
/*     */   public double getHopperY() {
/*  69 */     return getY() + 0.5D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getHopperZ() {
/*  74 */     return getZ();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBlockFromAbove() {
/*  79 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  84 */     this.hopperTicked = false;
/*  85 */     super.tick();
/*  86 */     tickHopper();
/*     */   }
/*     */ 
/*     */   
/*     */   protected double moveAlongTrack(BlockPos pos, RailShape shape, double remainingMovement) {
/*  91 */     double d = super.moveAlongTrack(pos, shape, remainingMovement);
/*  92 */     tickHopper();
/*  93 */     return d;
/*     */   }
/*     */   
/*     */   private void tickHopper() {
/*  97 */     if (!(getWorld()).isClient && isAlive() && isEnabled() && !this.hopperTicked && canOperate()) {
/*  98 */       this.hopperTicked = true;
/*  99 */       markDirty();
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean canOperate() {
/* 104 */     if (HopperBlockEntity.extract(getWorld(), this)) {
/* 105 */       return true;
/*     */     }
/* 107 */     List<ItemEntity> list = getWorld().getEntitiesByClass(ItemEntity.class, getBoundingBox().expand(0.25D, 0.0D, 0.25D), EntityPredicates.VALID_ENTITY);
/* 108 */     for (ItemEntity itemEntity : list) {
/* 109 */       if (HopperBlockEntity.extract(this, itemEntity)) {
/* 110 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 114 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Item asItem() {
/* 120 */     return Items.HOPPER_MINECART;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/* 125 */     return new ItemStack((ItemConvertible)Items.HOPPER_MINECART);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 130 */     super.writeCustomData(view);
/* 131 */     view.putBoolean("Enabled", this.enabled);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 136 */     super.readCustomData(view);
/* 137 */     this.enabled = view.getBoolean("Enabled", true);
/*     */   }
/*     */ 
/*     */   
/*     */   public ScreenHandler getScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 142 */     return (ScreenHandler)new HopperScreenHandler(syncId, playerInventory, this);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\HopperMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */