/*    */ package net.minecraft.world.tick;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class Tick<T> extends Record {
/*    */   private final T type;
/*    */   private final BlockPos pos;
/*    */   private final int delay;
/*    */   private final TickPriority priority;
/*    */   
/*    */   public static final Hash.Strategy<Tick<?>> HASH_STRATEGY = new Hash.Strategy<Tick<?>>() {
/*    */       public int hashCode(Tick<?> tick) {
/* 16 */         return 31 * tick.pos().hashCode() + tick.type().hashCode();
/*    */       }
/*    */       
/*    */       public boolean equals(@Nullable Tick<?> tick, @Nullable Tick<?> tick2) {
/* 20 */         if (tick == tick2) {
/* 21 */           return true;
/*    */         }
/* 23 */         return (tick == null || tick2 == null) ? false : ((tick.type() == tick2.type() && tick.pos().equals(tick2.pos())));
/*    */       }
/*    */     };
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> Codec<Tick<T>> createCodec(Codec<T> typeCodec) {
/* 30 */     MapCodec<BlockPos> mapCodec = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("x").forGetter(Vec3i::getX), (App)Codec.INT.fieldOf("y").forGetter(Vec3i::getY), (App)Codec.INT.fieldOf("z").forGetter(Vec3i::getZ)).apply((Applicative)instance, BlockPos::new));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     return RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf("i").forGetter(Tick::type), (App)mapCodec.forGetter(Tick::pos), (App)Codec.INT.fieldOf("t").forGetter(Tick::delay), (App)TickPriority.CODEC.fieldOf("p").forGetter(Tick::priority)).apply((Applicative)instance, Tick::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> List<Tick<T>> filter(List<Tick<T>> ticks, ChunkPos chunkPos) {
/* 47 */     long l = chunkPos.toLong();
/* 48 */     return ticks.stream().filter(tick -> (ChunkPos.toLong(tick.pos()) == l)).toList();
/*    */   }
/*    */   
/*    */   public OrderedTick<T> createOrderedTick(long time, long subTickOrder) {
/* 52 */     return new OrderedTick<>(this.type, this.pos, time + this.delay, this.priority, subTickOrder);
/*    */   }
/*    */   
/*    */   public static <T> Tick<T> create(T type, BlockPos pos) {
/* 56 */     return new Tick<>(type, pos, 0, TickPriority.NORMAL);
/*    */   }
/*    */   
/*    */   public Tick(T object, BlockPos blockPos, int i, TickPriority tickPriority) {
/*    */     this.type = object;
/*    */     this.pos = blockPos;
/*    */     this.delay = i;
/*    */     this.priority = tickPriority;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/tick/Tick;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/Tick;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/Tick<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/tick/Tick;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/Tick;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/Tick<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/tick/Tick;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/tick/Tick;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/world/tick/Tick<TT;>;
/*    */   }
/*    */   
/*    */   public T type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public int delay() {
/*    */     return this.delay;
/*    */   }
/*    */   
/*    */   public TickPriority priority() {
/*    */     return this.priority;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\Tick.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */