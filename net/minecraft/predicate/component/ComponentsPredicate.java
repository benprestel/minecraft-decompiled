/*    */ package net.minecraft.predicate.component;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class ComponentsPredicate extends Record implements Predicate<ComponentsAccess> {
/*    */   private final ComponentMapPredicate exact;
/*    */   private final Map<ComponentPredicate.Type<?>, ComponentPredicate> partial;
/* 16 */   public static final ComponentsPredicate EMPTY = new ComponentsPredicate(ComponentMapPredicate.EMPTY, Map.of()); public static final MapCodec<ComponentsPredicate> CODEC; public static final PacketCodec<RegistryByteBuf, ComponentsPredicate> PACKET_CODEC = PacketCodec.tuple(ComponentMapPredicate.PACKET_CODEC, ComponentsPredicate::exact, ComponentPredicate.PREDICATES_MAP_PACKET_CODEC, ComponentsPredicate::partial, ComponentsPredicate::new); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ComponentMapPredicate.CODEC.optionalFieldOf("components", ComponentMapPredicate.EMPTY).forGetter(ComponentsPredicate::exact), (App)ComponentPredicate.PREDICATES_MAP_CODEC.optionalFieldOf("predicates", Map.of()).forGetter(ComponentsPredicate::partial)).apply((Applicative)instance, ComponentsPredicate::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public ComponentsPredicate(ComponentMapPredicate componentMapPredicate, Map<ComponentPredicate.Type<?>, ComponentPredicate> map) {
/*    */     this.exact = componentMapPredicate;
/*    */     this.partial = map;
/*    */   }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/component/ComponentsPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/component/ComponentsPredicate;
/*    */   }
/*    */   
/*    */   public boolean test(ComponentsAccess componentsAccess) {
/* 31 */     if (!this.exact.test(componentsAccess)) {
/* 32 */       return false;
/*    */     }
/* 34 */     for (ComponentPredicate componentPredicate : this.partial.values()) {
/* 35 */       if (!componentPredicate.test(componentsAccess)) {
/* 36 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 40 */     return true;
/*    */   }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/component/ComponentsPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/component/ComponentsPredicate; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/component/ComponentsPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/component/ComponentsPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public ComponentMapPredicate exact() {
/*    */     return this.exact;
/*    */   } public boolean isEmpty() {
/* 45 */     return (this.exact.isEmpty() && this.partial.isEmpty());
/*    */   }
/*    */   
/*    */   public Map<ComponentPredicate.Type<?>, ComponentPredicate> partial() {
/*    */     return this.partial;
/*    */   }
/*    */   
/*    */   public static class Builder {
/* 53 */     private ComponentMapPredicate exact = ComponentMapPredicate.EMPTY; private final ImmutableMap.Builder<ComponentPredicate.Type<?>, ComponentPredicate> partial = ImmutableMap.builder();
/*    */     
/*    */     public static Builder create() {
/* 56 */       return new Builder();
/*    */     }
/*    */     
/*    */     public <T extends ComponentPredicate> Builder partial(ComponentPredicate.Type<T> type, T predicate) {
/* 60 */       this.partial.put(type, predicate);
/* 61 */       return this;
/*    */     }
/*    */     
/*    */     public Builder exact(ComponentMapPredicate exact) {
/* 65 */       this.exact = exact;
/* 66 */       return this;
/*    */     }
/*    */     
/*    */     public ComponentsPredicate build() {
/* 70 */       return new ComponentsPredicate(this.exact, (Map<ComponentPredicate.Type<?>, ComponentPredicate>)this.partial.buildOrThrow());
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\component\ComponentsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */