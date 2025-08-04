/*    */ package net.minecraft.block.jukebox;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JukeboxManager
/*    */ {
/*    */   public static final int TICKS_PER_SECOND = 20;
/*    */   private long ticksSinceSongStarted;
/*    */   
/*    */   public JukeboxManager(ChangeNotifier changeNotifier, BlockPos pos) {
/* 24 */     this.changeNotifier = changeNotifier;
/* 25 */     this.pos = pos;
/*    */   } @Nullable
/*    */   private RegistryEntry<JukeboxSong> song; private final BlockPos pos; private final ChangeNotifier changeNotifier;
/*    */   public boolean isPlaying() {
/* 29 */     return (this.song != null);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public JukeboxSong getSong() {
/* 34 */     return (this.song == null) ? null : (JukeboxSong)this.song.value();
/*    */   }
/*    */   
/*    */   public long getTicksSinceSongStarted() {
/* 38 */     return this.ticksSinceSongStarted;
/*    */   }
/*    */   
/*    */   public void setValues(RegistryEntry<JukeboxSong> song, long ticksPlaying) {
/* 42 */     if (((JukeboxSong)song.value()).shouldStopPlaying(ticksPlaying))
/* 43 */       return;  this.song = song;
/* 44 */     this.ticksSinceSongStarted = ticksPlaying;
/*    */   }
/*    */ 
/*    */   
/*    */   public void startPlaying(WorldAccess world, RegistryEntry<JukeboxSong> song) {
/* 49 */     this.song = song;
/* 50 */     this.ticksSinceSongStarted = 0L;
/* 51 */     int i = world.getRegistryManager().getOrThrow(RegistryKeys.JUKEBOX_SONG).getRawId(this.song.value());
/* 52 */     world.syncWorldEvent(null, 1010, this.pos, i);
/* 53 */     this.changeNotifier.notifyChange();
/*    */   }
/*    */   
/*    */   public void stopPlaying(WorldAccess world, @Nullable BlockState state) {
/* 57 */     if (this.song == null)
/* 58 */       return;  this.song = null;
/* 59 */     this.ticksSinceSongStarted = 0L;
/* 60 */     world.emitGameEvent((RegistryEntry)GameEvent.JUKEBOX_STOP_PLAY, this.pos, GameEvent.Emitter.of(state));
/* 61 */     world.syncWorldEvent(1011, this.pos, 0);
/* 62 */     this.changeNotifier.notifyChange();
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick(WorldAccess world, @Nullable BlockState state) {
/* 67 */     if (this.song == null)
/* 68 */       return;  if (((JukeboxSong)this.song.value()).shouldStopPlaying(this.ticksSinceSongStarted)) {
/* 69 */       stopPlaying(world, state); return;
/*    */     } 
/* 71 */     if (hasSecondPassed()) {
/* 72 */       world.emitGameEvent((RegistryEntry)GameEvent.JUKEBOX_PLAY, this.pos, GameEvent.Emitter.of(state));
/* 73 */       spawnNoteParticles(world, this.pos);
/*    */     } 
/*    */     
/* 76 */     this.ticksSinceSongStarted++;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean hasSecondPassed() {
/* 82 */     return (this.ticksSinceSongStarted % 20L == 0L);
/*    */   }
/*    */   
/*    */   private static void spawnNoteParticles(WorldAccess world, BlockPos pos) {
/* 86 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 87 */       Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)pos).add(0.0D, 1.2000000476837158D, 0.0D);
/* 88 */       float f = world.getRandom().nextInt(4) / 24.0F;
/* 89 */       serverWorld.spawnParticles((ParticleEffect)ParticleTypes.NOTE, vec3d.getX(), vec3d.getY(), vec3d.getZ(), 0, f, 0.0D, 0.0D, 1.0D); }
/*    */   
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface ChangeNotifier {
/*    */     void notifyChange();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\jukebox\JukeboxManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */