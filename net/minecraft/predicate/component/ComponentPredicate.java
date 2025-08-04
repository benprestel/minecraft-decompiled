/*    */ package net.minecraft.predicate.component;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ComponentPredicate
/*    */ {
/*    */   public static final Codec<Map<Type<?>, ComponentPredicate>> PREDICATES_MAP_CODEC = Codec.dispatchedMap(Registries.DATA_COMPONENT_PREDICATE_TYPE.getCodec(), Type::getPredicateCodec);
/*    */   public static final PacketCodec<RegistryByteBuf, Typed<?>> SINGLE_PREDICATE_PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.DATA_COMPONENT_PREDICATE_TYPE).dispatch(Typed::type, Type::getTypedPacketCodec);
/*    */   public static final PacketCodec<RegistryByteBuf, Map<Type<?>, ComponentPredicate>> PREDICATES_MAP_PACKET_CODEC;
/*    */   
/*    */   static {
/*    */     PREDICATES_MAP_PACKET_CODEC = SINGLE_PREDICATE_PACKET_CODEC.collect(PacketCodecs.toList(64)).xmap(list -> (Map)list.stream().collect(Collectors.toMap(Typed::type, Typed::predicate)), map -> map.entrySet().stream().map(Typed::fromEntry).toList());
/*    */   }
/*    */   
/*    */   boolean test(ComponentsAccess paramComponentsAccess);
/*    */   
/*    */   static MapCodec<Typed<?>> createCodec(String predicateFieldName) {
/* 33 */     return Registries.DATA_COMPONENT_PREDICATE_TYPE.getCodec().dispatchMap(predicateFieldName, Typed::type, Type::getTypedCodec);
/*    */   }
/*    */ 
/*    */   
/*    */   public static final class Type<T extends ComponentPredicate>
/*    */   {
/*    */     private final Codec<T> predicateCodec;
/*    */     
/*    */     private final MapCodec<ComponentPredicate.Typed<T>> typedCodec;
/*    */     
/*    */     private final PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<T>> typedPacketCodec;
/*    */     
/*    */     public Type(Codec<T> predicateCodec) {
/* 46 */       this.predicateCodec = predicateCodec;
/*    */       
/* 48 */       this.typedCodec = RecordCodecBuilder.mapCodec(instance -> instance.group((App)codec.fieldOf("value").forGetter(ComponentPredicate.Typed::predicate)).apply((Applicative)instance, ()));
/*    */ 
/*    */ 
/*    */       
/* 52 */       this.typedPacketCodec = PacketCodecs.registryCodec(predicateCodec).xmap(predicate -> new ComponentPredicate.Typed<>(this, (T)predicate), ComponentPredicate.Typed::predicate);
/*    */     }
/*    */     
/*    */     public Codec<T> getPredicateCodec() {
/* 56 */       return this.predicateCodec;
/*    */     }
/*    */     
/*    */     public MapCodec<ComponentPredicate.Typed<T>> getTypedCodec() {
/* 60 */       return this.typedCodec;
/*    */     }
/*    */     
/*    */     public PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<T>> getTypedPacketCodec() {
/* 64 */       return this.typedPacketCodec;
/*    */     }
/*    */   }
/*    */   
/*    */   public static final class Typed<T extends ComponentPredicate> extends Record {
/*    */     private static <T extends ComponentPredicate> Typed<T> fromEntry(Map.Entry<ComponentPredicate.Type<?>, T> entry) {
/* 70 */       return new Typed<>((ComponentPredicate.Type<T>)entry.getKey(), entry.getValue());
/*    */     }
/*    */     
/*    */     private final ComponentPredicate.Type<T> type;
/*    */     private final T predicate;
/*    */     
/*    */     public Typed(ComponentPredicate.Type<T> type, T componentPredicate) {
/*    */       this.type = type;
/*    */       this.predicate = componentPredicate;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/component/ComponentPredicate$Typed;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/component/ComponentPredicate$Typed;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/component/ComponentPredicate$Typed<TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/component/ComponentPredicate$Typed;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/component/ComponentPredicate$Typed;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/component/ComponentPredicate$Typed<TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/component/ComponentPredicate$Typed;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/component/ComponentPredicate$Typed;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/component/ComponentPredicate$Typed<TT;>;
/*    */     }
/*    */     
/*    */     public ComponentPredicate.Type<T> type() {
/*    */       return this.type;
/*    */     }
/*    */     
/*    */     public T predicate() {
/*    */       return this.predicate;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\component\ComponentPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */