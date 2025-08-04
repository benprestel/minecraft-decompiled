/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.Hash;
/*    */ import java.util.Comparator;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class OrderedTick<T>
/*    */   extends Record
/*    */ {
/*    */   private final T type;
/*    */   private final BlockPos pos;
/*    */   private final long triggerTick;
/*    */   private final TickPriority priority;
/*    */   private final long subTickOrder;
/*    */   public static final Comparator<OrderedTick<?>> TRIGGER_TICK_COMPARATOR;
/*    */   public static final Comparator<OrderedTick<?>> BASIC_COMPARATOR;
/*    */   
/*    */   public static final Hash.Strategy<OrderedTick<?>> HASH_STRATEGY = new Hash.Strategy<OrderedTick<?>>()
/*    */     {
/*    */       public int hashCode(OrderedTick<?> orderedTick) {
/* 24 */         return 31 * orderedTick.pos().hashCode() + orderedTick.type().hashCode();
/*    */       }
/*    */       
/*    */       public boolean equals(@Nullable OrderedTick<?> orderedTick, @Nullable OrderedTick<?> orderedTick2) {
/* 28 */         if (orderedTick == orderedTick2) {
/* 29 */           return true;
/*    */         }
/* 31 */         return (orderedTick == null || orderedTick2 == null) ? false : ((orderedTick.type() == orderedTick2.type() && orderedTick.pos().equals(orderedTick2.pos())));
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   public OrderedTick(T type, BlockPos pos, long triggerTick, long subTickOrder) {
/* 37 */     this(type, pos, triggerTick, TickPriority.NORMAL, subTickOrder);
/*    */   }
/*    */   
/*    */   public OrderedTick(T object, BlockPos blockPos, long l, TickPriority tickPriority, long m) {
/* 41 */     blockPos = blockPos.toImmutable();
/* 42 */     this.type = object; this.pos = blockPos; this.triggerTick = l; this.priority = tickPriority; this.subTickOrder = m;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> OrderedTick<T> create(T type, BlockPos pos) {
/* 50 */     return new OrderedTick<>(type, pos, 0L, TickPriority.NORMAL, 0L);
/*    */   }
/*    */   
/*    */   public Tick<T> toTick(long time) {
/* 54 */     return new Tick<>(this.type, this.pos, (int)(this.triggerTick - time), this.priority);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/tick/OrderedTick;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/OrderedTick;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/OrderedTick<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/tick/OrderedTick;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/OrderedTick;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/world/tick/OrderedTick<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/tick/OrderedTick;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/tick/OrderedTick;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/world/tick/OrderedTick<TT;>;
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
/*    */   public long triggerTick() {
/*    */     return this.triggerTick;
/*    */   }
/*    */   
/*    */   public TickPriority priority() {
/*    */     return this.priority;
/*    */   }
/*    */   
/*    */   public long subTickOrder() {
/*    */     return this.subTickOrder;
/*    */   }
/*    */   
/*    */   static {
/*    */     TRIGGER_TICK_COMPARATOR = ((first, second) -> {
/*    */         int i = Long.compare(first.triggerTick, second.triggerTick);
/*    */         if (i != 0)
/*    */           return i; 
/*    */         i = first.priority.compareTo(second.priority);
/*    */         return (i != 0) ? i : Long.compare(first.subTickOrder, second.subTickOrder);
/*    */       });
/*    */     BASIC_COMPARATOR = ((first, second) -> {
/*    */         int i = first.priority.compareTo(second.priority);
/*    */         return (i != 0) ? i : Long.compare(first.subTickOrder, second.subTickOrder);
/*    */       });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\OrderedTick.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */