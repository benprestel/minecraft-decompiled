/*    */ package net.minecraft.loot.provider.nbt;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class StorageLootNbtProvider extends Record implements LootNbtProvider {
/*    */   private final Identifier source;
/*    */   
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("source").forGetter(StorageLootNbtProvider::source)).apply((Applicative)instance, StorageLootNbtProvider::new));
/*    */   }
/*    */   public static final MapCodec<StorageLootNbtProvider> CODEC;
/*    */   
/*    */   public LootNbtProviderType getType() {
/* 18 */     return LootNbtProviderTypes.STORAGE;
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtElement getNbt(LootContext context) {
/* 23 */     return (NbtElement)context.getWorld().getServer().getDataCommandStorage().get(this.source);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getRequiredParameters() {
/* 28 */     return Set.of();
/*    */   }
/*    */   
/*    */   public StorageLootNbtProvider(Identifier source) {
/*    */     this.source = source;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/nbt/StorageLootNbtProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/nbt/StorageLootNbtProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/nbt/StorageLootNbtProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/nbt/StorageLootNbtProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/nbt/StorageLootNbtProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/nbt/StorageLootNbtProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier source() {
/*    */     return this.source;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\nbt\StorageLootNbtProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */