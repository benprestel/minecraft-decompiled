/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.VariantSelectorProvider;
/*    */ import net.minecraft.entity.spawn.SpawnCondition;
/*    */ import net.minecraft.entity.spawn.SpawnConditionSelectors;
/*    */ import net.minecraft.entity.spawn.SpawnContext;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.ModelAndTexture;
/*    */ 
/*    */ public final class ChickenVariant extends Record implements VariantSelectorProvider<SpawnContext, SpawnCondition> {
/*    */   private final ModelAndTexture<Model> modelAndTexture;
/*    */   private final SpawnConditionSelectors spawnConditions;
/*    */   public static final Codec<ChickenVariant> CODEC;
/*    */   public static final Codec<ChickenVariant> NETWORK_CODEC;
/*    */   
/* 22 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ModelAndTexture.createMapCodec(Model.CODEC, Model.NORMAL).forGetter(ChickenVariant::modelAndTexture), (App)SpawnConditionSelectors.CODEC.fieldOf("spawn_conditions").forGetter(ChickenVariant::spawnConditions)).apply((Applicative)instance, ChickenVariant::new));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 29 */     NETWORK_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ModelAndTexture.createMapCodec(Model.CODEC, Model.NORMAL).forGetter(ChickenVariant::modelAndTexture)).apply((Applicative)instance, ChickenVariant::new)); } public static final Codec<RegistryEntry<ChickenVariant>> ENTRY_CODEC = (Codec<RegistryEntry<ChickenVariant>>)RegistryFixedCodec.of(RegistryKeys.CHICKEN_VARIANT); public static final PacketCodec<RegistryByteBuf, RegistryEntry<ChickenVariant>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.CHICKEN_VARIANT);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private ChickenVariant(ModelAndTexture<Model> modelAndTexture) {
/* 36 */     this(modelAndTexture, SpawnConditionSelectors.EMPTY);
/*    */   }
/*    */   
/*    */   public List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> getSelectors()
/*    */   {
/* 41 */     return this.spawnConditions.selectors(); }
/*    */   public ChickenVariant(ModelAndTexture<Model> modelAndTexture, SpawnConditionSelectors spawnConditionSelectors) { this.modelAndTexture = modelAndTexture;
/*    */     this.spawnConditions = spawnConditionSelectors; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/passive/ChickenVariant;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/ChickenVariant; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/passive/ChickenVariant;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/ChickenVariant; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/passive/ChickenVariant;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/passive/ChickenVariant;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public ModelAndTexture<Model> modelAndTexture() {
/*    */     return this.modelAndTexture;
/*    */   } public SpawnConditionSelectors spawnConditions() {
/*    */     return this.spawnConditions;
/*    */   } public enum Model implements StringIdentifiable
/*    */   {
/*    */     NORMAL("normal"),
/*    */     COLD("cold"); Model(String id) {
/* 52 */       this.id = id;
/*    */     }
/*    */     public static final Codec<Model> CODEC = (Codec<Model>)StringIdentifiable.createCodec(Model::values); private final String id;
/*    */     
/*    */     public String asString() {
/* 57 */       return this.id;
/*    */     }
/*    */     
/*    */     static {
/*    */     
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\ChickenVariant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */