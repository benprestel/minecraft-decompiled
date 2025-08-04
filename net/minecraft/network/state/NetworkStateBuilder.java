/*     */ package net.minecraft.network.state;
/*     */ 
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.network.NetworkPhase;
/*     */ import net.minecraft.network.NetworkSide;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.handler.PacketBundleHandler;
/*     */ import net.minecraft.network.handler.SideValidatingDispatchingCodecBuilder;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.BundleSplitterPacket;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketCodecModifier;
/*     */ import net.minecraft.util.Unit;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetworkStateBuilder<T extends PacketListener, B extends ByteBuf, C>
/*     */ {
/*     */   final NetworkPhase phase;
/*     */   final NetworkSide side;
/*     */   private final List<PacketType<T, ?, B, C>> packetTypes;
/*     */   @Nullable
/*     */   private PacketBundleHandler bundleHandler;
/*     */   
/*     */   public NetworkStateBuilder(NetworkPhase phase, NetworkSide side) {
/*  31 */     this.packetTypes = new ArrayList<>(); this.phase = phase;
/*  32 */     this.side = side;
/*     */   }
/*     */   
/*     */   public <P extends Packet<? super T>> NetworkStateBuilder<T, B, C> add(net.minecraft.network.packet.PacketType<P> type, PacketCodec<? super B, P> codec) {
/*  36 */     this.packetTypes.add(new PacketType<>(type, codec, null));
/*  37 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <P extends Packet<? super T>> NetworkStateBuilder<T, B, C> add(net.minecraft.network.packet.PacketType<P> type, PacketCodec<? super B, P> codec, PacketCodecModifier<B, P, C> modifier) {
/*  43 */     this.packetTypes.add(new PacketType<>(type, codec, modifier));
/*  44 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <P extends net.minecraft.network.packet.BundlePacket<? super T>, D extends BundleSplitterPacket<? super T>> NetworkStateBuilder<T, B, C> addBundle(net.minecraft.network.packet.PacketType<P> id, Function<Iterable<Packet<? super T>>, P> bundler, D splitter) {
/*  50 */     PacketCodec<ByteBuf, D> packetCodec = PacketCodec.unit(splitter);
/*  51 */     net.minecraft.network.packet.PacketType<D> packetType = splitter.getPacketType();
/*  52 */     this.packetTypes.add(new PacketType<>(packetType, (PacketCodec)packetCodec, null));
/*  53 */     this.bundleHandler = PacketBundleHandler.create(id, bundler, (BundleSplitterPacket)splitter);
/*  54 */     return this;
/*     */   }
/*     */   
/*     */   PacketCodec<ByteBuf, Packet<? super T>> createCodec(Function<ByteBuf, B> bufUpgrader, List<PacketType<T, ?, B, C>> packetTypes, C context) {
/*  58 */     SideValidatingDispatchingCodecBuilder<ByteBuf, T> sideValidatingDispatchingCodecBuilder = new SideValidatingDispatchingCodecBuilder(this.side);
/*     */     
/*  60 */     for (PacketType<T, ?, B, C> packetType : packetTypes) {
/*  61 */       packetType.add(sideValidatingDispatchingCodecBuilder, bufUpgrader, context);
/*     */     }
/*     */     
/*  64 */     return sideValidatingDispatchingCodecBuilder.build();
/*     */   }
/*     */   
/*     */   private static NetworkState.Unbound createState(NetworkPhase phase, NetworkSide side, List<? extends PacketType<?, ?, ?, ?>> types) {
/*  68 */     return new NetworkState.Unbound(phase, side, types)
/*     */       {
/*     */         public NetworkPhase phase() {
/*  71 */           return this.field_58187;
/*     */         }
/*     */ 
/*     */         
/*     */         public NetworkSide side() {
/*  76 */           return this.field_58188;
/*     */         }
/*     */ 
/*     */         
/*     */         public void forEachPacketType(NetworkState.Unbound.PacketTypeConsumer callback) {
/*  81 */           for (int i = 0; i < this.field_52285.size(); i++) {
/*  82 */             NetworkStateBuilder.PacketType<?, ?, ?, ?> packetType = this.field_52285.get(i);
/*  83 */             callback.accept(packetType.type, i);
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public NetworkStateFactory<T, B> buildFactory(C context) {
/*  90 */     List<PacketType<T, ?, B, C>> list = List.copyOf(this.packetTypes);
/*  91 */     PacketBundleHandler packetBundleHandler = this.bundleHandler;
/*  92 */     NetworkState.Unbound unbound = createState(this.phase, this.side, list);
/*  93 */     return new NetworkStateFactory<T, B>(this, list, context, packetBundleHandler, unbound)
/*     */       {
/*     */         public NetworkState<T> bind(Function<ByteBuf, B> registryBinder)
/*     */         {
/*  97 */           return new NetworkStateBuilder.NetworkStateImpl<>(this.field_58193.phase, this.field_58193.side, this.field_58193.createCodec(registryBinder, this.field_58189, this.field_58190), this.field_58191);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public NetworkState.Unbound buildUnbound() {
/* 103 */           return this.field_58192;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public ContextAwareNetworkStateFactory<T, B, C> buildContextAwareFactory() {
/* 109 */     List<PacketType<T, ?, B, C>> list = List.copyOf(this.packetTypes);
/* 110 */     PacketBundleHandler packetBundleHandler = this.bundleHandler;
/* 111 */     NetworkState.Unbound unbound = createState(this.phase, this.side, list);
/* 112 */     return new ContextAwareNetworkStateFactory<T, B, C>(this, list, packetBundleHandler, unbound)
/*     */       {
/*     */         public NetworkState<T> bind(Function<ByteBuf, B> registryBinder, C context)
/*     */         {
/* 116 */           return new NetworkStateBuilder.NetworkStateImpl<>(this.field_58197.phase, this.field_58197.side, this.field_58197.createCodec(registryBinder, this.field_58194, context), this.field_58195);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public NetworkState.Unbound buildUnbound() {
/* 122 */           return this.field_58196;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <L extends PacketListener, B extends ByteBuf> NetworkStateFactory<L, B> build(NetworkPhase type, NetworkSide side, Consumer<NetworkStateBuilder<L, B, Unit>> registrar) {
/* 130 */     NetworkStateBuilder<L, B, Unit> networkStateBuilder = new NetworkStateBuilder<>(type, side);
/* 131 */     registrar.accept(networkStateBuilder);
/* 132 */     return networkStateBuilder.buildFactory(Unit.INSTANCE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends net.minecraft.network.listener.ServerPacketListener, B extends ByteBuf> NetworkStateFactory<T, B> c2s(NetworkPhase type, Consumer<NetworkStateBuilder<T, B, Unit>> registrar) {
/* 138 */     return build(type, NetworkSide.SERVERBOUND, registrar);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends net.minecraft.network.listener.ClientPacketListener, B extends ByteBuf> NetworkStateFactory<T, B> s2c(NetworkPhase type, Consumer<NetworkStateBuilder<T, B, Unit>> registrar) {
/* 144 */     return build(type, NetworkSide.CLIENTBOUND, registrar);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <L extends PacketListener, B extends ByteBuf, C> ContextAwareNetworkStateFactory<L, B, C> buildContextAware(NetworkPhase type, NetworkSide side, Consumer<NetworkStateBuilder<L, B, C>> registrar) {
/* 150 */     NetworkStateBuilder<L, B, C> networkStateBuilder = new NetworkStateBuilder<>(type, side);
/* 151 */     registrar.accept(networkStateBuilder);
/* 152 */     return networkStateBuilder.buildContextAwareFactory();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends net.minecraft.network.listener.ServerPacketListener, B extends ByteBuf, C> ContextAwareNetworkStateFactory<T, B, C> contextAwareC2S(NetworkPhase type, Consumer<NetworkStateBuilder<T, B, C>> registrar) {
/* 158 */     return buildContextAware(type, NetworkSide.SERVERBOUND, registrar);
/*     */   } private static final class PacketType<T extends PacketListener, P extends Packet<? super T>, B extends ByteBuf, C> extends Record {
/*     */     final net.minecraft.network.packet.PacketType<P> type; private final PacketCodec<? super B, P> codec; @Nullable
/*     */     private final PacketCodecModifier<B, P, C> modifier; PacketType(net.minecraft.network.packet.PacketType<P> packetType, PacketCodec<? super B, P> packetCodec, @Nullable PacketCodecModifier<B, P, C> packetCodecModifier) {
/*     */       this.type = packetType;
/*     */       this.codec = packetCodec;
/*     */       this.modifier = packetCodecModifier;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType<TT;TP;TB;TC;>;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType<TT;TP;TB;TC;>;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$PacketType<TT;TP;TB;TC;>;
/*     */     } public net.minecraft.network.packet.PacketType<P> type() {
/*     */       return this.type;
/*     */     }
/*     */     public PacketCodec<? super B, P> codec() {
/*     */       return this.codec;
/*     */     }
/*     */     public void add(SideValidatingDispatchingCodecBuilder<ByteBuf, T> builder, Function<ByteBuf, B> bufUpgrader, C context) { PacketCodec<? super B, P> packetCodec;
/* 178 */       if (this.modifier != null) {
/* 179 */         packetCodec = this.modifier.apply(this.codec, context);
/*     */       } else {
/* 181 */         packetCodec = this.codec;
/*     */       } 
/*     */       
/* 184 */       PacketCodec<ByteBuf, P> packetCodec2 = packetCodec.mapBuf(bufUpgrader);
/* 185 */       builder.add(this.type, packetCodec2); } @Nullable public PacketCodecModifier<B, P, C> modifier() { return this.modifier; }
/* 186 */   } public static <T extends net.minecraft.network.listener.ClientPacketListener, B extends ByteBuf, C> ContextAwareNetworkStateFactory<T, B, C> contextAwareS2C(NetworkPhase type, Consumer<NetworkStateBuilder<T, B, C>> registrar) { return buildContextAware(type, NetworkSide.CLIENTBOUND, registrar); } private static final class NetworkStateImpl<L extends PacketListener> extends Record implements NetworkState<L> { private final NetworkPhase id; private final NetworkSide side; private final PacketCodec<ByteBuf, Packet<? super L>> codec; @Nullable private final PacketBundleHandler bundleHandler; NetworkStateImpl(NetworkPhase networkPhase, NetworkSide networkSide, PacketCodec<ByteBuf, Packet<? super L>> packetCodec, @Nullable PacketBundleHandler packetBundleHandler) { this.id = networkPhase; this.side = networkSide; this.codec = packetCodec; this.bundleHandler = packetBundleHandler; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #186	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl<TL;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #186	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl<TL;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #186	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 186 */       //   0	8	0	this	Lnet/minecraft/network/state/NetworkStateBuilder$NetworkStateImpl<TL;>; } public NetworkPhase id() { return this.id; } public NetworkSide side() { return this.side; } public PacketCodec<ByteBuf, Packet<? super L>> codec() { return this.codec; } @Nullable public PacketBundleHandler bundleHandler() { return this.bundleHandler; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\NetworkStateBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */