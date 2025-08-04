/*    */ package net.minecraft.predicate.component;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Type<T extends ComponentPredicate>
/*    */ {
/*    */   private final Codec<T> predicateCodec;
/*    */   private final MapCodec<ComponentPredicate.Typed<T>> typedCodec;
/*    */   private final PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<T>> typedPacketCodec;
/*    */   
/*    */   public Type(Codec<T> predicateCodec) {
/* 46 */     this.predicateCodec = predicateCodec;
/*    */     
/* 48 */     this.typedCodec = RecordCodecBuilder.mapCodec(instance -> instance.group((App)codec.fieldOf("value").forGetter(ComponentPredicate.Typed::predicate)).apply((Applicative)instance, ()));
/*    */ 
/*    */ 
/*    */     
/* 52 */     this.typedPacketCodec = PacketCodecs.registryCodec(predicateCodec).xmap(predicate -> new ComponentPredicate.Typed<>(this, (T)predicate), ComponentPredicate.Typed::predicate);
/*    */   }
/*    */   
/*    */   public Codec<T> getPredicateCodec() {
/* 56 */     return this.predicateCodec;
/*    */   }
/*    */   
/*    */   public MapCodec<ComponentPredicate.Typed<T>> getTypedCodec() {
/* 60 */     return this.typedCodec;
/*    */   }
/*    */   
/*    */   public PacketCodec<RegistryByteBuf, ComponentPredicate.Typed<T>> getTypedPacketCodec() {
/* 64 */     return this.typedPacketCodec;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\component\ComponentPredicate$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */