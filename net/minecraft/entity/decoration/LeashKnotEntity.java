/*     */ package net.minecraft.entity.decoration;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.Leashable;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.network.EntityTrackerEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LeashKnotEntity extends BlockAttachedEntity {
/*     */   public LeashKnotEntity(EntityType<? extends LeashKnotEntity> entityType, World world) {
/*  32 */     super((EntityType)entityType, world);
/*     */   }
/*     */   public static final double field_30455 = 0.375D;
/*     */   public LeashKnotEntity(World world, BlockPos pos) {
/*  36 */     super(EntityType.LEASH_KNOT, world, pos);
/*  37 */     setPosition(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {}
/*     */ 
/*     */   
/*     */   protected void updateAttachmentPosition() {
/*  46 */     setPos(this.attachedBlockPos.getX() + 0.5D, this.attachedBlockPos.getY() + 0.375D, this.attachedBlockPos.getZ() + 0.5D);
/*  47 */     double d = getType().getWidth() / 2.0D;
/*  48 */     double e = getType().getHeight();
/*  49 */     setBoundingBox(new Box(getX() - d, getY(), getZ() - d, getX() + d, getY() + e, getZ() + d));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/*  54 */     return (distance < 1024.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBreak(ServerWorld world, @Nullable Entity breaker) {
/*  59 */     playSound(SoundEvents.ITEM_LEAD_UNTIED, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {}
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/*  72 */     if ((getWorld()).isClient) {
/*  73 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     }
/*  75 */     if (player.getStackInHand(hand).isOf(Items.SHEARS)) {
/*  76 */       ActionResult actionResult = super.interact(player, hand);
/*  77 */       if (actionResult instanceof ActionResult.Success) { ActionResult.Success success = (ActionResult.Success)actionResult; if (success.shouldIncrementStat()) {
/*  78 */           return actionResult;
/*     */         } }
/*     */     
/*     */     } 
/*  82 */     boolean bl = false;
/*     */     
/*  84 */     List<Leashable> list = Leashable.collectLeashablesHeldBy((Entity)player); for (Leashable leashable : list) {
/*  85 */       if (leashable.canBeLeashedTo(this)) {
/*  86 */         leashable.attachLeash(this, true);
/*  87 */         bl = true;
/*     */       } 
/*     */     } 
/*     */     
/*  91 */     boolean bl2 = false;
/*  92 */     if (!bl && !player.shouldCancelInteraction()) {
/*  93 */       List<Leashable> list2 = Leashable.collectLeashablesHeldBy(this); for (Leashable leashable2 : list2) {
/*  94 */         if (leashable2.canBeLeashedTo((Entity)player)) {
/*  95 */           leashable2.attachLeash((Entity)player, true);
/*  96 */           bl2 = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 101 */     if (bl || bl2) {
/*     */ 
/*     */       
/* 104 */       emitGameEvent((RegistryEntry)GameEvent.BLOCK_ATTACH, (Entity)player);
/* 105 */       playSoundIfNotSilent(SoundEvents.ITEM_LEAD_TIED);
/* 106 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*     */     return super.interact(player, hand);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHeldLeashUpdate(Leashable heldLeashable) {
/* 113 */     if (Leashable.collectLeashablesHeldBy(this).isEmpty()) {
/* 114 */       discard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStayAttached() {
/* 120 */     return getWorld().getBlockState(this.attachedBlockPos).isIn(BlockTags.FENCES);
/*     */   }
/*     */   
/*     */   public static LeashKnotEntity getOrCreate(World world, BlockPos pos) {
/* 124 */     int i = pos.getX();
/* 125 */     int j = pos.getY();
/* 126 */     int k = pos.getZ();
/*     */     
/* 128 */     List<LeashKnotEntity> list = world.getNonSpectatingEntities(LeashKnotEntity.class, new Box(i - 1.0D, j - 1.0D, k - 1.0D, i + 1.0D, j + 1.0D, k + 1.0D)); for (LeashKnotEntity leashKnotEntity : list) {
/* 129 */       if (leashKnotEntity.getAttachedBlockPos().equals(pos)) {
/* 130 */         return leashKnotEntity;
/*     */       }
/*     */     } 
/*     */     
/* 134 */     LeashKnotEntity leashKnotEntity2 = new LeashKnotEntity(world, pos);
/* 135 */     world.spawnEntity(leashKnotEntity2);
/* 136 */     return leashKnotEntity2;
/*     */   }
/*     */   
/*     */   public void onPlace() {
/* 140 */     playSound(SoundEvents.ITEM_LEAD_TIED, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 145 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket(this, 0, getAttachedBlockPos());
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashPos(float tickProgress) {
/* 150 */     return getLerpedPos(tickProgress).add(0.0D, 0.2D, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/* 155 */     return new ItemStack((ItemConvertible)Items.LEAD);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\LeashKnotEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */