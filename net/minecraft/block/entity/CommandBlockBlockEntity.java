/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CommandBlock;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.server.command.CommandOutput;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.CommandBlockExecutor;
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
/*     */ public class CommandBlockBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   private static final boolean DEFAULT_POWERED = false;
/*     */   private static final boolean DEFAULT_AUTO = false;
/*     */   private static final boolean DEFAULT_CONDITION_MET = false;
/*     */   private boolean powered;
/*     */   private boolean auto;
/*     */   private boolean conditionMet;
/*     */   private final CommandBlockExecutor commandExecutor;
/*     */   
/*     */   public CommandBlockBlockEntity(BlockPos pos, BlockState state) {
/*  73 */     super(BlockEntityType.COMMAND_BLOCK, pos, state); this.powered = false; this.auto = false; this.conditionMet = false; this.commandExecutor = new CommandBlockExecutor(this)
/*     */       {
/*     */         public void setCommand(String command) {
/*     */           super.setCommand(command);
/*     */           this.field_11921.markDirty();
/*     */         }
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
/*     */         public ServerWorld getWorld() {
/*     */           return (ServerWorld)this.field_11921.world;
/*     */         }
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
/*     */         public void markDirty() {
/*     */           BlockState blockState = this.field_11921.world.getBlockState(this.field_11921.pos);
/*     */           getWorld().updateListeners(this.field_11921.pos, blockState, blockState, 3);
/*     */         }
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
/*     */         public Vec3d getPos() {
/*     */           return Vec3d.ofCenter((Vec3i)this.field_11921.pos);
/*     */         }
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
/*     */         public ServerCommandSource getSource() {
/*     */           Direction direction = (Direction)this.field_11921.getCachedState().get((Property)CommandBlock.FACING);
/*     */           return new ServerCommandSource((CommandOutput)this, Vec3d.ofCenter((Vec3i)this.field_11921.pos), new Vec2f(0.0F, direction.getPositiveHorizontalDegrees()), getWorld(), 2, getName().getString(), getName(), getWorld().getServer(), null);
/*     */         }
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
/*     */         public boolean isEditable() {
/* 186 */           return !this.field_11921.isRemoved();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   protected void writeData(WriteView view) {
/*     */     super.writeData(view);
/*     */     this.commandExecutor.writeData(view);
/*     */     view.putBoolean("powered", isPowered());
/*     */     view.putBoolean("conditionMet", isConditionMet());
/*     */     view.putBoolean("auto", isAuto());
/*     */   }
/*     */   
/*     */   protected void readData(ReadView view) {
/*     */     super.readData(view);
/*     */     this.commandExecutor.readData(view);
/*     */     this.powered = view.getBoolean("powered", false);
/*     */     this.conditionMet = view.getBoolean("conditionMet", false);
/*     */     setAuto(view.getBoolean("auto", false));
/*     */   }
/*     */   
/*     */   public CommandBlockExecutor getCommandExecutor() {
/*     */     return this.commandExecutor;
/*     */   }
/*     */   
/*     */   public void setPowered(boolean powered) {
/*     */     this.powered = powered;
/*     */   }
/*     */   
/*     */   public boolean isPowered() {
/*     */     return this.powered;
/*     */   }
/*     */   
/*     */   public boolean isAuto() {
/*     */     return this.auto;
/*     */   }
/*     */   
/*     */   public void setAuto(boolean auto) {
/*     */     boolean bl = this.auto;
/*     */     this.auto = auto;
/*     */     if (!bl && auto && !this.powered && this.world != null && getCommandBlockType() != Type.SEQUENCE)
/*     */       scheduleAutoTick(); 
/*     */   }
/*     */   
/*     */   public void updateCommandBlock() {
/*     */     Type type = getCommandBlockType();
/*     */     if (type == Type.AUTO && (this.powered || this.auto) && this.world != null)
/*     */       scheduleAutoTick(); 
/*     */   }
/*     */   
/*     */   private void scheduleAutoTick() {
/*     */     Block block = getCachedState().getBlock();
/*     */     if (block instanceof CommandBlock) {
/*     */       updateConditionMet();
/*     */       this.world.scheduleBlockTick(this.pos, block, 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isConditionMet() {
/*     */     return this.conditionMet;
/*     */   }
/*     */   
/*     */   public boolean updateConditionMet() {
/*     */     this.conditionMet = true;
/*     */     if (isConditionalCommandBlock()) {
/*     */       BlockPos blockPos = this.pos.offset(((Direction)this.world.getBlockState(this.pos).get((Property)CommandBlock.FACING)).getOpposite());
/*     */       if (this.world.getBlockState(blockPos).getBlock() instanceof CommandBlock) {
/*     */         BlockEntity blockEntity = this.world.getBlockEntity(blockPos);
/*     */         this.conditionMet = (blockEntity instanceof CommandBlockBlockEntity && ((CommandBlockBlockEntity)blockEntity).getCommandExecutor().getSuccessCount() > 0);
/*     */       } else {
/*     */         this.conditionMet = false;
/*     */       } 
/*     */     } 
/*     */     return this.conditionMet;
/*     */   }
/*     */   
/*     */   public Type getCommandBlockType() {
/*     */     BlockState blockState = getCachedState();
/*     */     if (blockState.isOf(Blocks.COMMAND_BLOCK))
/*     */       return Type.REDSTONE; 
/*     */     if (blockState.isOf(Blocks.REPEATING_COMMAND_BLOCK))
/*     */       return Type.AUTO; 
/*     */     return blockState.isOf(Blocks.CHAIN_COMMAND_BLOCK) ? Type.SEQUENCE : Type.REDSTONE;
/*     */   }
/*     */   
/*     */   public boolean isConditionalCommandBlock() {
/*     */     BlockState blockState = this.world.getBlockState(getPos());
/*     */     return (blockState.getBlock() instanceof CommandBlock) ? ((Boolean)blockState.get((Property)CommandBlock.CONDITIONAL)).booleanValue() : false;
/*     */   }
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/*     */     super.readComponents(components);
/*     */     this.commandExecutor.setCustomName((Text)components.get(DataComponentTypes.CUSTOM_NAME));
/*     */   }
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/*     */     super.addComponents(builder);
/*     */     builder.add(DataComponentTypes.CUSTOM_NAME, this.commandExecutor.getCustomName());
/*     */   }
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/*     */     super.removeFromCopiedStackData(view);
/*     */     view.remove("CustomName");
/*     */     view.remove("conditionMet");
/*     */     view.remove("powered");
/*     */   }
/*     */   
/*     */   public enum Type {
/*     */     SEQUENCE, AUTO, REDSTONE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\CommandBlockBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */