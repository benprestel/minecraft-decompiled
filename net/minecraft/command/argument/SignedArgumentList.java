/*    */ package net.minecraft.command.argument;
/*    */ import com.mojang.brigadier.ParseResults;
/*    */ import com.mojang.brigadier.context.CommandContextBuilder;
/*    */ import com.mojang.brigadier.context.ParsedCommandNode;
/*    */ import com.mojang.brigadier.tree.ArgumentCommandNode;
/*    */ import com.mojang.brigadier.tree.CommandNode;
/*    */ import java.util.List;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class SignedArgumentList<S> extends Record {
/*    */   private final List<ParsedArgument<S>> arguments;
/*    */   
/*    */   public SignedArgumentList(List<ParsedArgument<S>> list) {
/*    */     this.arguments = list;
/*    */   }
/*    */   
/*    */   public static <S> boolean isNotEmpty(ParseResults<S> parseResults) {
/* 18 */     return !of(parseResults).arguments().isEmpty();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <S> SignedArgumentList<S> of(ParseResults<S> parseResults) {
/* 25 */     String string = parseResults.getReader().getString();
/* 26 */     CommandContextBuilder<S> commandContextBuilder = parseResults.getContext();
/* 27 */     CommandContextBuilder<S> commandContextBuilder2 = commandContextBuilder;
/* 28 */     List<ParsedArgument<S>> list = collectDecoratableArguments(string, commandContextBuilder2);
/*    */     
/*    */     CommandContextBuilder<S> commandContextBuilder3;
/* 31 */     while ((commandContextBuilder3 = commandContextBuilder2.getChild()) != null && commandContextBuilder3.getRootNode() != commandContextBuilder.getRootNode()) {
/* 32 */       list.addAll(collectDecoratableArguments(string, commandContextBuilder3));
/* 33 */       commandContextBuilder2 = commandContextBuilder3;
/*    */     } 
/*    */     
/* 36 */     return new SignedArgumentList<>(list);
/*    */   }
/*    */   
/*    */   private static <S> List<ParsedArgument<S>> collectDecoratableArguments(String argumentName, CommandContextBuilder<S> builder) {
/* 40 */     List<ParsedArgument<S>> list = new ArrayList<>();
/*    */     
/* 42 */     for (ParsedCommandNode<S> parsedCommandNode : (Iterable<ParsedCommandNode<S>>)builder.getNodes()) {
/* 43 */       CommandNode commandNode = parsedCommandNode.getNode(); if (commandNode instanceof ArgumentCommandNode) { ArgumentCommandNode<S, ?> argumentCommandNode = (ArgumentCommandNode<S, ?>)commandNode; if (argumentCommandNode.getType() instanceof SignedArgumentType) {
/* 44 */           com.mojang.brigadier.context.ParsedArgument<S, ?> parsedArgument = (com.mojang.brigadier.context.ParsedArgument<S, ?>)builder.getArguments().get(argumentCommandNode.getName());
/*    */           
/* 46 */           if (parsedArgument != null) {
/* 47 */             String string = parsedArgument.getRange().get(argumentName);
/* 48 */             list.add(new ParsedArgument<>(argumentCommandNode, string));
/*    */           } 
/*    */         }  }
/*    */     
/*    */     } 
/* 53 */     return list;
/*    */   } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/SignedArgumentList;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList<TS;>; } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/SignedArgumentList;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList<TS;>;
/*    */   } @Nullable
/*    */   public ParsedArgument<S> get(String name) {
/* 58 */     for (ParsedArgument<S> parsedArgument : this.arguments) {
/* 59 */       if (name.equals(parsedArgument.getNodeName())) {
/* 60 */         return parsedArgument;
/*    */       }
/*    */     } 
/*    */     
/* 64 */     return null;
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/SignedArgumentList;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/command/argument/SignedArgumentList;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/command/argument/SignedArgumentList<TS;>;
/*    */   }
/*    */   public List<ParsedArgument<S>> arguments() {
/*    */     return this.arguments;
/*    */   }
/*    */   public static final class ParsedArgument<S> extends Record { public String getNodeName() {
/* 72 */       return this.node.getName();
/*    */     }
/*    */     
/*    */     private final ArgumentCommandNode<S, ?> node;
/*    */     private final String value;
/*    */     
/*    */     public ParsedArgument(ArgumentCommandNode<S, ?> argumentCommandNode, String string) {
/*    */       this.node = argumentCommandNode;
/*    */       this.value = string;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument<TS;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument<TS;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/command/argument/SignedArgumentList$ParsedArgument<TS;>;
/*    */     }
/*    */     
/*    */     public ArgumentCommandNode<S, ?> node() {
/*    */       return this.node;
/*    */     }
/*    */     
/*    */     public String value() {
/*    */       return this.value;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\SignedArgumentList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */