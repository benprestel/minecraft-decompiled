/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DebugStickStateComponent
/*    */   extends Record
/*    */ {
/*    */   private final Map<RegistryEntry<Block>, Property<?>> properties;
/*    */   public static final DebugStickStateComponent DEFAULT = new DebugStickStateComponent(Map.of());
/*    */   public static final Codec<DebugStickStateComponent> CODEC = Codec.dispatchedMap(Registries.BLOCK.getEntryCodec(), block -> Codec.STRING.comapFlatMap((), Property::getName)).xmap(DebugStickStateComponent::new, DebugStickStateComponent::properties);
/*    */   
/*    */   public DebugStickStateComponent with(RegistryEntry<Block> block, Property<?> property) {
/* 23 */     return new DebugStickStateComponent(Util.mapWith(this.properties, block, property));
/*    */   }
/*    */   
/*    */   public DebugStickStateComponent(Map<RegistryEntry<Block>, Property<?>> map) {
/*    */     this.properties = map;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/DebugStickStateComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DebugStickStateComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/DebugStickStateComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DebugStickStateComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/DebugStickStateComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/DebugStickStateComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<RegistryEntry<Block>, Property<?>> properties() {
/*    */     return this.properties;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\DebugStickStateComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */