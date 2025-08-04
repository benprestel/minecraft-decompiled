/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.command.argument.NbtPathArgumentType;
/*     */ import net.minecraft.nbt.NbtElement;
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
/*     */ final class Operation
/*     */   extends Record
/*     */ {
/*     */   private final NbtPathArgumentType.NbtPath parsedSourcePath;
/*     */   private final NbtPathArgumentType.NbtPath parsedTargetPath;
/*     */   private final CopyNbtLootFunction.Operator operator;
/*     */   public static final Codec<Operation> CODEC;
/*     */   
/*     */   static {
/* 124 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NbtPathArgumentType.NbtPath.CODEC.fieldOf("source").forGetter(Operation::parsedSourcePath), (App)NbtPathArgumentType.NbtPath.CODEC.fieldOf("target").forGetter(Operation::parsedTargetPath), (App)CopyNbtLootFunction.Operator.CODEC.fieldOf("op").forGetter(Operation::operator)).apply((Applicative)instance, Operation::new));
/*     */   }
/*     */ 
/*     */   
/*     */   public CopyNbtLootFunction.Operator operator() {
/*     */     return this.operator;
/*     */   }
/*     */   
/*     */   public void execute(Supplier<NbtElement> itemNbtGetter, NbtElement sourceEntityNbt) {
/*     */     try {
/* 134 */       List<NbtElement> list = this.parsedSourcePath.get(sourceEntityNbt);
/* 135 */       if (!list.isEmpty()) {
/* 136 */         this.operator.merge(itemNbtGetter.get(), this.parsedTargetPath, list);
/*     */       }
/* 138 */     } catch (CommandSyntaxException commandSyntaxException) {}
/*     */   }
/*     */   
/*     */   public NbtPathArgumentType.NbtPath parsedTargetPath() {
/*     */     return this.parsedTargetPath;
/*     */   }
/*     */   
/*     */   public NbtPathArgumentType.NbtPath parsedSourcePath() {
/*     */     return this.parsedSourcePath;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;
/*     */   }
/*     */   
/*     */   Operation(NbtPathArgumentType.NbtPath nbtPath, NbtPathArgumentType.NbtPath nbtPath2, CopyNbtLootFunction.Operator operator) {
/*     */     this.parsedSourcePath = nbtPath;
/*     */     this.parsedTargetPath = nbtPath2;
/*     */     this.operator = operator;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyNbtLootFunction$Operation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */