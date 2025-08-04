/*    */ package net.minecraft.screen.sync;
/*    */ 
/*    */ import java.util.IdentityHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.component.Component;
/*    */ import net.minecraft.component.ComponentChanges;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ComponentChangesHash
/*    */   extends Record
/*    */ {
/*    */   private final Map<ComponentType<?>, Integer> addedComponents;
/*    */   private final Set<ComponentType<?>> removedComponents;
/*    */   public static final PacketCodec<RegistryByteBuf, ComponentChangesHash> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.map(java.util.HashMap::new, PacketCodecs.registryValue(RegistryKeys.DATA_COMPONENT_TYPE), PacketCodecs.INTEGER, 256), ComponentChangesHash::addedComponents, PacketCodecs.collection(java.util.HashSet::new, PacketCodecs.registryValue(RegistryKeys.DATA_COMPONENT_TYPE), 256), ComponentChangesHash::removedComponents, ComponentChangesHash::new);
/*    */   
/*    */   public static ComponentChangesHash fromComponents(ComponentChanges changes, ComponentHasher hasher) {
/* 27 */     ComponentChanges.AddedRemovedPair addedRemovedPair = changes.toAddedRemovedPair();
/* 28 */     Map<ComponentType<?>, Integer> map = new IdentityHashMap<>(addedRemovedPair.added().size());
/* 29 */     addedRemovedPair.added().forEach(component -> map.put(component.type(), componentHasher.apply(component)));
/* 30 */     return new ComponentChangesHash(map, addedRemovedPair.removed());
/*    */   }
/*    */   
/*    */   public boolean hashEquals(ComponentChanges changes, ComponentHasher hasher) {
/* 34 */     ComponentChanges.AddedRemovedPair addedRemovedPair = changes.toAddedRemovedPair();
/* 35 */     if (!addedRemovedPair.removed().equals(this.removedComponents))
/* 36 */       return false; 
/* 37 */     if (this.addedComponents.size() != addedRemovedPair.added().size()) {
/* 38 */       return false;
/*    */     }
/* 40 */     for (Component<?> component : (Iterable<Component<?>>)addedRemovedPair.added()) {
/* 41 */       Integer integer = this.addedComponents.get(component.type());
/* 42 */       if (integer == null) {
/* 43 */         return false;
/*    */       }
/*    */       
/* 46 */       Integer integer2 = hasher.apply(component);
/* 47 */       if (!integer2.equals(integer)) {
/* 48 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 52 */     return true;
/*    */   }
/*    */   
/*    */   public ComponentChangesHash(Map<ComponentType<?>, Integer> map, Set<ComponentType<?>> set) {
/*    */     this.addedComponents = map;
/*    */     this.removedComponents = set;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/screen/sync/ComponentChangesHash;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/screen/sync/ComponentChangesHash;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/screen/sync/ComponentChangesHash;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/screen/sync/ComponentChangesHash;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/screen/sync/ComponentChangesHash;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/screen/sync/ComponentChangesHash;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<ComponentType<?>, Integer> addedComponents() {
/*    */     return this.addedComponents;
/*    */   }
/*    */   
/*    */   public Set<ComponentType<?>> removedComponents() {
/*    */     return this.removedComponents;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface ComponentHasher extends Function<Component<?>, Integer> {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\sync\ComponentChangesHash.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */