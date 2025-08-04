/*     */ package net.minecraft.data.report;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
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
/*     */ final class Registries
/*     */   extends Record
/*     */ {
/*     */   private final Map<RegistryKey<? extends Registry<?>>, DataPackStructureProvider.Entry> registries;
/*     */   private final Map<String, DataPackStructureProvider.FakeRegistry> others;
/*     */   public static final Codec<Registries> CODEC;
/*     */   
/*     */   Registries(Map<RegistryKey<? extends Registry<?>>, DataPackStructureProvider.Entry> map, Map<String, DataPackStructureProvider.FakeRegistry> map2) {
/*     */     this.registries = map;
/*     */     this.others = map2;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/report/DataPackStructureProvider$Registries;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Registries;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/report/DataPackStructureProvider$Registries;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Registries;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/report/DataPackStructureProvider$Registries;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/data/report/DataPackStructureProvider$Registries;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Map<RegistryKey<? extends Registry<?>>, DataPackStructureProvider.Entry> registries() {
/*     */     return this.registries;
/*     */   }
/*     */   
/*     */   public Map<String, DataPackStructureProvider.FakeRegistry> others() {
/*     */     return this.others;
/*     */   }
/*     */   
/*     */   static {
/* 124 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.unboundedMap(DataPackStructureProvider.REGISTRY_KEY_CODEC, DataPackStructureProvider.Entry.CODEC).fieldOf("registries").forGetter(Registries::registries), (App)Codec.unboundedMap((Codec)Codec.STRING, DataPackStructureProvider.FakeRegistry.CODEC).fieldOf("others").forGetter(Registries::others)).apply((Applicative)instance, Registries::new));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\DataPackStructureProvider$Registries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */