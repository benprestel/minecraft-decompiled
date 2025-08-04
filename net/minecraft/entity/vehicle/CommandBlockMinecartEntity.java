/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.command.CommandOutput;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.CommandBlockExecutor;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class CommandBlockMinecartEntity
/*     */   extends AbstractMinecartEntity {
/*     */   static final TrackedData<String> COMMAND = DataTracker.registerData(CommandBlockMinecartEntity.class, TrackedDataHandlerRegistry.STRING);
/*     */   static final TrackedData<Text> LAST_OUTPUT = DataTracker.registerData(CommandBlockMinecartEntity.class, TrackedDataHandlerRegistry.TEXT_COMPONENT);
/*     */   
/*     */   public CommandBlockMinecartEntity(EntityType<? extends CommandBlockMinecartEntity> entityType, World world) {
/*  33 */     super(entityType, world); this.commandExecutor = new CommandExecutor(this);
/*     */   }
/*     */   private final CommandBlockExecutor commandExecutor; private static final int EXECUTE_TICK_COOLDOWN = 4; private int lastExecuted;
/*     */   
/*     */   protected Item asItem() {
/*  38 */     return Items.MINECART;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getPickBlockStack() {
/*  43 */     return new ItemStack((ItemConvertible)Items.COMMAND_BLOCK_MINECART);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  48 */     super.initDataTracker(builder);
/*  49 */     builder.add(COMMAND, "");
/*  50 */     builder.add(LAST_OUTPUT, ScreenTexts.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  55 */     super.readCustomData(view);
/*  56 */     this.commandExecutor.readData(view);
/*  57 */     getDataTracker().set(COMMAND, getCommandExecutor().getCommand());
/*  58 */     getDataTracker().set(LAST_OUTPUT, getCommandExecutor().getLastOutput());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  63 */     super.writeCustomData(view);
/*  64 */     this.commandExecutor.writeData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getDefaultContainedBlock() {
/*  69 */     return Blocks.COMMAND_BLOCK.getDefaultState();
/*     */   }
/*     */   
/*     */   public CommandBlockExecutor getCommandExecutor() {
/*  73 */     return this.commandExecutor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onActivatorRail(int x, int y, int z, boolean powered) {
/*  78 */     if (powered && this.age - this.lastExecuted >= 4) {
/*  79 */       getCommandExecutor().execute(getWorld());
/*  80 */       this.lastExecuted = this.age;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/*  86 */     return this.commandExecutor.interact(player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  91 */     super.onTrackedDataSet(data);
/*  92 */     if (LAST_OUTPUT.equals(data)) {
/*     */       try {
/*  94 */         this.commandExecutor.setLastOutput((Text)getDataTracker().get(LAST_OUTPUT));
/*  95 */       } catch (Throwable throwable) {}
/*     */     }
/*  97 */     else if (COMMAND.equals(data)) {
/*  98 */       this.commandExecutor.setCommand((String)getDataTracker().get(COMMAND));
/*     */     } 
/*     */   }
/*     */   
/*     */   public class CommandExecutor extends CommandBlockExecutor { public CommandExecutor(CommandBlockMinecartEntity commandBlockMinecartEntity) {}
/*     */     
/*     */     public ServerWorld getWorld() {
/* 105 */       return (ServerWorld)this.field_7745.getWorld();
/*     */     }
/*     */ 
/*     */     
/*     */     public void markDirty() {
/* 110 */       this.field_7745.getDataTracker().set(CommandBlockMinecartEntity.COMMAND, getCommand());
/* 111 */       this.field_7745.getDataTracker().set(CommandBlockMinecartEntity.LAST_OUTPUT, getLastOutput());
/*     */     }
/*     */ 
/*     */     
/*     */     public Vec3d getPos() {
/* 116 */       return this.field_7745.getPos();
/*     */     }
/*     */     
/*     */     public CommandBlockMinecartEntity getMinecart() {
/* 120 */       return this.field_7745;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public ServerCommandSource getSource() {
/* 126 */       return new ServerCommandSource((CommandOutput)this, this.field_7745.getPos(), this.field_7745.getRotationClient(), getWorld(), 2, getName().getString(), this.field_7745.getDisplayName(), getWorld().getServer(), this.field_7745);
/*     */     }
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
/*     */     public boolean isEditable() {
/* 140 */       return !this.field_7745.isRemoved();
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\CommandBlockMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */