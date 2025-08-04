/*    */ package net.minecraft.component;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Map;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class Component<T> extends Record {
/*    */   private final ComponentType<T> type;
/*    */   private final T value;
/*    */   
/*    */   public static final PacketCodec<RegistryByteBuf, Component<?>> PACKET_CODEC = new PacketCodec<RegistryByteBuf, Component<?>>() {
/*    */       public Component<?> decode(RegistryByteBuf registryByteBuf) {
/* 13 */         ComponentType<?> componentType = (ComponentType)ComponentType.PACKET_CODEC.decode(registryByteBuf);
/* 14 */         return read(registryByteBuf, componentType);
/*    */       }
/*    */       
/*    */       private static <T> Component<T> read(RegistryByteBuf buf, ComponentType<T> type) {
/* 18 */         return new Component<>(type, (T)type.getPacketCodec().decode(buf));
/*    */       }
/*    */       
/*    */       public void encode(RegistryByteBuf registryByteBuf, Component<?> component) {
/* 22 */         write(registryByteBuf, component);
/*    */       }
/*    */       
/*    */       private static <T> void write(RegistryByteBuf buf, Component<T> component) {
/* 26 */         ComponentType.PACKET_CODEC.encode(buf, component.type());
/* 27 */         component.type().getPacketCodec().encode(buf, component.value());
/*    */       }
/*    */     };
/*    */   
/*    */   static Component<?> of(Map.Entry<ComponentType<?>, Object> entry) {
/* 32 */     return of(entry.getKey(), entry.getValue());
/*    */   }
/*    */   
/*    */   public static <T> Component<T> of(ComponentType<T> type, Object value) {
/* 36 */     return new Component<>(type, (T)value);
/*    */   }
/*    */   
/*    */   public void apply(MergedComponentMap components) {
/* 40 */     components.set(this.type, this.value);
/*    */   }
/*    */   
/*    */   public <D> DataResult<D> encode(DynamicOps<D> ops) {
/* 44 */     Codec<T> codec = this.type.getCodec();
/* 45 */     return (codec == null) ? DataResult.error(() -> "Component of type " + String.valueOf(this.type) + " is not encodable") : codec.encodeStart(ops, this.value);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 49 */     return String.valueOf(this.type) + "=>" + String.valueOf(this.type);
/*    */   }
/*    */   
/*    */   public Component(ComponentType<T> componentType, T object) {
/*    */     this.type = componentType;
/*    */     this.value = object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/Component;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/Component;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/component/Component<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/Component;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/Component;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/component/Component<TT;>;
/*    */   }
/*    */   
/*    */   public ComponentType<T> type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public T value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\Component.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */