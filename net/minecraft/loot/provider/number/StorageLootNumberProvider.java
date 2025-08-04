/*    */ package net.minecraft.loot.provider.number;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.command.argument.NbtPathArgumentType;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.nbt.AbstractNbtNumber;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class StorageLootNumberProvider extends Record implements LootNumberProvider {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("storage").forGetter(StorageLootNumberProvider::storage), (App)NbtPathArgumentType.NbtPath.CODEC.fieldOf("path").forGetter(StorageLootNumberProvider::path)).apply((Applicative)instance, StorageLootNumberProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Identifier storage;
/*    */   private final NbtPathArgumentType.NbtPath path;
/*    */   public static final MapCodec<StorageLootNumberProvider> CODEC;
/*    */   
/*    */   public LootNumberProviderType getType() {
/* 25 */     return LootNumberProviderTypes.STORAGE;
/*    */   }
/*    */   
/*    */   private Number getNumber(LootContext context, Number fallback) {
/* 29 */     NbtCompound nbtCompound = context.getWorld().getServer().getDataCommandStorage().get(this.storage);
/*    */     
/*    */     try {
/* 32 */       List<NbtElement> list = this.path.get((NbtElement)nbtCompound);
/* 33 */       if (list.size() == 1) { Object object = list.getFirst(); if (object instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)object;
/* 34 */           return abstractNbtNumber.numberValue(); }  }
/*    */     
/* 36 */     } catch (CommandSyntaxException commandSyntaxException) {}
/*    */ 
/*    */     
/* 39 */     return fallback;
/*    */   }
/*    */ 
/*    */   
/*    */   public float nextFloat(LootContext context) {
/* 44 */     return getNumber(context, Float.valueOf(0.0F)).floatValue();
/*    */   }
/*    */ 
/*    */   
/*    */   public int nextInt(LootContext context) {
/* 49 */     return getNumber(context, Integer.valueOf(0)).intValue();
/*    */   }
/*    */   
/*    */   public StorageLootNumberProvider(Identifier identifier, NbtPathArgumentType.NbtPath nbtPath) {
/*    */     this.storage = identifier;
/*    */     this.path = nbtPath;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/provider/number/StorageLootNumberProvider;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/StorageLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/provider/number/StorageLootNumberProvider;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/provider/number/StorageLootNumberProvider;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/provider/number/StorageLootNumberProvider;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/provider/number/StorageLootNumberProvider;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier storage() {
/*    */     return this.storage;
/*    */   }
/*    */   
/*    */   public NbtPathArgumentType.NbtPath path() {
/*    */     return this.path;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\number\StorageLootNumberProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */