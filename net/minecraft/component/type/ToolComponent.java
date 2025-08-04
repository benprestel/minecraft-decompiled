/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class ToolComponent extends Record {
/*    */   private final List<Rule> rules;
/*    */   private final float defaultMiningSpeed;
/*    */   private final int damagePerBlock;
/*    */   private final boolean canDestroyBlocksInCreative;
/*    */   public static final Codec<ToolComponent> CODEC;
/* 19 */   public static final PacketCodec<RegistryByteBuf, ToolComponent> PACKET_CODEC = PacketCodec.tuple(Rule.PACKET_CODEC.collect(PacketCodecs.toList()), ToolComponent::rules, PacketCodecs.FLOAT, ToolComponent::defaultMiningSpeed, PacketCodecs.VAR_INT, ToolComponent::damagePerBlock, PacketCodecs.BOOLEAN, ToolComponent::canDestroyBlocksInCreative, ToolComponent::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Rule.CODEC.listOf().fieldOf("rules").forGetter(ToolComponent::rules), (App)Codec.FLOAT.optionalFieldOf("default_mining_speed", Float.valueOf(1.0F)).forGetter(ToolComponent::defaultMiningSpeed), (App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("damage_per_block", Integer.valueOf(1)).forGetter(ToolComponent::damagePerBlock), (App)Codec.BOOL.optionalFieldOf("can_destroy_blocks_in_creative", Boolean.valueOf(true)).forGetter(ToolComponent::canDestroyBlocksInCreative)).apply((Applicative)instance, ToolComponent::new)); }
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
/*    */   public float getSpeed(BlockState state) {
/* 40 */     for (Rule rule : this.rules) {
/* 41 */       if (rule.speed.isPresent() && state.isIn(rule.blocks)) {
/* 42 */         return ((Float)rule.speed.get()).floatValue();
/*    */       }
/*    */     } 
/*    */     
/* 46 */     return this.defaultMiningSpeed;
/*    */   }
/*    */   public ToolComponent(List<Rule> list, float f, int i, boolean bl) { this.rules = list; this.defaultMiningSpeed = f; this.damagePerBlock = i; this.canDestroyBlocksInCreative = bl; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/ToolComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ToolComponent; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/ToolComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ToolComponent; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/ToolComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/ToolComponent;
/* 50 */     //   0	8	1	object	Ljava/lang/Object; } public boolean isCorrectForDrops(BlockState state) { for (Rule rule : this.rules) {
/* 51 */       if (rule.correctForDrops.isPresent() && state.isIn(rule.blocks)) {
/* 52 */         return ((Boolean)rule.correctForDrops.get()).booleanValue();
/*    */       }
/*    */     } 
/*    */     
/* 56 */     return false; }
/*    */   public List<Rule> rules() { return this.rules; } public float defaultMiningSpeed() { return this.defaultMiningSpeed; } public int damagePerBlock() { return this.damagePerBlock; } public boolean canDestroyBlocksInCreative() {
/*    */     return this.canDestroyBlocksInCreative;
/*    */   } public static final class Rule extends Record
/*    */   {
/* 61 */     final RegistryEntryList<Block> blocks; final Optional<Float> speed; final Optional<Boolean> correctForDrops; public static final Codec<Rule> CODEC; public static final PacketCodec<RegistryByteBuf, Rule> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.registryEntryList(RegistryKeys.BLOCK), Rule::blocks, PacketCodecs.FLOAT.collect(PacketCodecs::optional), Rule::speed, PacketCodecs.BOOLEAN.collect(PacketCodecs::optional), Rule::correctForDrops, Rule::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.BLOCK).fieldOf("blocks").forGetter(Rule::blocks), (App)Codecs.POSITIVE_FLOAT.optionalFieldOf("speed").forGetter(Rule::speed), (App)Codec.BOOL.optionalFieldOf("correct_for_drops").forGetter(Rule::correctForDrops)).apply((Applicative)instance, Rule::new)); }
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
/*    */     public static Rule ofAlwaysDropping(RegistryEntryList<Block> blocks, float speed) {
/* 79 */       return new Rule(blocks, Optional.of(Float.valueOf(speed)), Optional.of(Boolean.valueOf(true)));
/*    */     }
/*    */     
/*    */     public static Rule ofNeverDropping(RegistryEntryList<Block> blocks) {
/* 83 */       return new Rule(blocks, Optional.empty(), Optional.of(Boolean.valueOf(false)));
/*    */     }
/*    */     
/*    */     public static Rule of(RegistryEntryList<Block> blocks, float speed) {
/* 87 */       return new Rule(blocks, Optional.of(Float.valueOf(speed)), Optional.empty());
/*    */     }
/*    */     
/*    */     public Rule(RegistryEntryList<Block> registryEntryList, Optional<Float> optional, Optional<Boolean> optional2) {
/*    */       this.blocks = registryEntryList;
/*    */       this.speed = optional;
/*    */       this.correctForDrops = optional2;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/ToolComponent$Rule;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/component/type/ToolComponent$Rule;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/ToolComponent$Rule;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/component/type/ToolComponent$Rule;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/ToolComponent$Rule;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/component/type/ToolComponent$Rule;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public RegistryEntryList<Block> blocks() {
/*    */       return this.blocks;
/*    */     }
/*    */     
/*    */     public Optional<Float> speed() {
/*    */       return this.speed;
/*    */     }
/*    */     
/*    */     public Optional<Boolean> correctForDrops() {
/*    */       return this.correctForDrops;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ToolComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */