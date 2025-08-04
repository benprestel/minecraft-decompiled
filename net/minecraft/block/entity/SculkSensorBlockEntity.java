/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.SculkSensorBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.BlockPositionSource;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.PositionSource;
/*     */ import net.minecraft.world.event.Vibrations;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SculkSensorBlockEntity extends BlockEntity implements GameEventListener.Holder<Vibrations.VibrationListener>, Vibrations {
/*     */   private static final int DEFAULT_LAST_VIBRATION_FREQUENCY = 0;
/*     */   private Vibrations.ListenerData listenerData;
/*     */   
/*     */   protected SculkSensorBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
/*  26 */     super(blockEntityType, blockPos, blockState); this.lastVibrationFrequency = 0;
/*  27 */     this.callback = createCallback();
/*  28 */     this.listenerData = new Vibrations.ListenerData();
/*  29 */     this.listener = new Vibrations.VibrationListener(this);
/*     */   }
/*     */   private final Vibrations.VibrationListener listener; private final Vibrations.Callback callback; private int lastVibrationFrequency;
/*     */   public SculkSensorBlockEntity(BlockPos pos, BlockState state) {
/*  33 */     this(BlockEntityType.SCULK_SENSOR, pos, state);
/*     */   }
/*     */   
/*     */   public Vibrations.Callback createCallback() {
/*  37 */     return new VibrationCallback(this, getPos());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  42 */     super.readData(view);
/*  43 */     this.lastVibrationFrequency = view.getInt("last_vibration_frequency", 0);
/*  44 */     this.listenerData = view.read("listener", Vibrations.ListenerData.CODEC).orElseGet(net.minecraft.world.event.Vibrations.ListenerData::new);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  49 */     super.writeData(view);
/*  50 */     view.putInt("last_vibration_frequency", this.lastVibrationFrequency);
/*  51 */     view.put("listener", Vibrations.ListenerData.CODEC, this.listenerData);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.ListenerData getVibrationListenerData() {
/*  56 */     return this.listenerData;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.Callback getVibrationCallback() {
/*  61 */     return this.callback;
/*     */   }
/*     */   
/*     */   public int getLastVibrationFrequency() {
/*  65 */     return this.lastVibrationFrequency;
/*     */   }
/*     */   
/*     */   public void setLastVibrationFrequency(int lastVibrationFrequency) {
/*  69 */     this.lastVibrationFrequency = lastVibrationFrequency;
/*     */   }
/*     */   
/*     */   public Vibrations.VibrationListener getEventListener() {
/*  73 */     return this.listener;
/*     */   }
/*     */   
/*     */   protected class VibrationCallback implements Vibrations.Callback {
/*     */     public static final int RANGE = 8;
/*     */     protected final BlockPos pos;
/*     */     private final PositionSource positionSource;
/*     */     
/*     */     public VibrationCallback(SculkSensorBlockEntity sculkSensorBlockEntity, BlockPos pos) {
/*  82 */       this.pos = pos;
/*  83 */       this.positionSource = (PositionSource)new BlockPositionSource(pos);
/*     */     }
/*     */ 
/*     */     
/*     */     public int getRange() {
/*  88 */       return 8;
/*     */     }
/*     */ 
/*     */     
/*     */     public PositionSource getPositionSource() {
/*  93 */       return this.positionSource;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean triggersAvoidCriterion() {
/*  98 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, @Nullable GameEvent.Emitter emitter) {
/* 103 */       if (pos.equals(this.pos) && (event.matches((RegistryEntry)GameEvent.BLOCK_DESTROY) || event.matches((RegistryEntry)GameEvent.BLOCK_PLACE)))
/*     */       {
/*     */         
/* 106 */         return false;
/*     */       }
/*     */       return (Vibrations.getFrequency(event) == 0) ? false : SculkSensorBlock.isInactive(this.field_44618.getCachedState());
/*     */     }
/*     */     
/*     */     public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, @Nullable Entity sourceEntity, @Nullable Entity entity, float distance) {
/* 112 */       BlockState blockState = this.field_44618.getCachedState();
/* 113 */       if (SculkSensorBlock.isInactive(blockState)) {
/* 114 */         int i = Vibrations.getFrequency(event);
/* 115 */         this.field_44618.setLastVibrationFrequency(i);
/* 116 */         int j = Vibrations.getSignalStrength(distance, getRange());
/* 117 */         Block block = blockState.getBlock(); if (block instanceof SculkSensorBlock) { SculkSensorBlock sculkSensorBlock = (SculkSensorBlock)block;
/* 118 */           sculkSensorBlock.setActive(sourceEntity, (World)world, this.pos, blockState, j, i); }
/*     */       
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void onListen() {
/* 125 */       this.field_44618.markDirty();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean requiresTickingChunksAround() {
/* 130 */       return true;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SculkSensorBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */