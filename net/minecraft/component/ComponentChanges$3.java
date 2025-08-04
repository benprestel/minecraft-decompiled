/*     */ package net.minecraft.component;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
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
/*     */ class null
/*     */   implements PacketCodec<RegistryByteBuf, ComponentChanges>
/*     */ {
/*     */   null(ComponentChanges.PacketCodecFunction packetCodecFunction) {}
/*     */   
/*     */   public ComponentChanges decode(RegistryByteBuf registryByteBuf) {
/*  78 */     int i = registryByteBuf.readVarInt();
/*  79 */     int j = registryByteBuf.readVarInt();
/*  80 */     if (i == 0 && j == 0) {
/*  81 */       return ComponentChanges.EMPTY;
/*     */     }
/*  83 */     int k = i + j;
/*  84 */     Reference2ObjectArrayMap reference2ObjectArrayMap = new Reference2ObjectArrayMap(Math.min(k, 65536));
/*     */     int l;
/*  86 */     for (l = 0; l < i; l++) {
/*  87 */       ComponentType<?> componentType = (ComponentType)ComponentType.PACKET_CODEC.decode(registryByteBuf);
/*  88 */       Object object = this.field_58173.<T>apply((ComponentType)componentType).decode(registryByteBuf);
/*  89 */       reference2ObjectArrayMap.put(componentType, Optional.of(object));
/*     */     } 
/*     */     
/*  92 */     for (l = 0; l < j; l++) {
/*  93 */       ComponentType<?> componentType = (ComponentType)ComponentType.PACKET_CODEC.decode(registryByteBuf);
/*  94 */       reference2ObjectArrayMap.put(componentType, Optional.empty());
/*     */     } 
/*     */     
/*  97 */     return new ComponentChanges((Reference2ObjectMap<ComponentType<?>, Optional<?>>)reference2ObjectArrayMap);
/*     */   }
/*     */ 
/*     */   
/*     */   public void encode(RegistryByteBuf registryByteBuf, ComponentChanges componentChanges) {
/* 102 */     if (componentChanges.isEmpty()) {
/* 103 */       registryByteBuf.writeVarInt(0);
/* 104 */       registryByteBuf.writeVarInt(0); return;
/*     */     } 
/* 106 */     int i = 0;
/* 107 */     int j = 0;
/*     */     ObjectIterator<Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>>> objectIterator;
/* 109 */     for (objectIterator = Reference2ObjectMaps.fastIterable(componentChanges.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/*     */ 
/*     */       
/* 112 */       if (((Optional)entry.getValue()).isPresent()) {
/* 113 */         i++; continue;
/*     */       } 
/* 115 */       j++; }
/*     */ 
/*     */ 
/*     */     
/* 119 */     registryByteBuf.writeVarInt(i);
/* 120 */     registryByteBuf.writeVarInt(j);
/*     */     
/* 122 */     for (objectIterator = Reference2ObjectMaps.fastIterable(componentChanges.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/*     */ 
/*     */       
/* 125 */       Optional<?> optional = (Optional)entry.getValue();
/* 126 */       if (optional.isPresent()) {
/* 127 */         ComponentType<?> componentType = (ComponentType)entry.getKey();
/* 128 */         ComponentType.PACKET_CODEC.encode(registryByteBuf, componentType);
/* 129 */         encode(registryByteBuf, componentType, optional.get());
/*     */       }  }
/*     */ 
/*     */     
/* 133 */     for (objectIterator = Reference2ObjectMaps.fastIterable(componentChanges.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/*     */ 
/*     */       
/* 136 */       if (((Optional)entry.getValue()).isEmpty()) {
/* 137 */         ComponentType<?> componentType2 = (ComponentType)entry.getKey();
/* 138 */         ComponentType.PACKET_CODEC.encode(registryByteBuf, componentType2);
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private <T> void encode(RegistryByteBuf buf, ComponentType<T> type, Object value) {
/* 145 */     this.field_58173.<T>apply(type).encode(buf, value);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentChanges$3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */