/*    */ package net.minecraft.server.function;
/*    */ 
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.SourcedCommandAction;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ExpandedMacro<T>
/*    */   extends Record implements CommandFunction<T>, Procedure<T> {
/*    */   public Procedure<T> withMacroReplaced(@Nullable NbtCompound arguments, CommandDispatcher<T> dispatcher) throws MacroException {
/* 13 */     return this;
/*    */   }
/*    */   
/*    */   private final Identifier id;
/*    */   private final List<SourcedCommandAction<T>> entries;
/*    */   
/*    */   public ExpandedMacro(Identifier identifier, List<SourcedCommandAction<T>> list) {
/*    */     this.id = identifier;
/*    */     this.entries = list;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/function/ExpandedMacro;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/function/ExpandedMacro;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/server/function/ExpandedMacro<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/function/ExpandedMacro;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/function/ExpandedMacro;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/server/function/ExpandedMacro<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/function/ExpandedMacro;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/function/ExpandedMacro;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/server/function/ExpandedMacro<TT;>;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public List<SourcedCommandAction<T>> entries() {
/*    */     return this.entries;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\ExpandedMacro.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */