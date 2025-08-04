/*    */ package net.minecraft.command;public final class MacroInvocation extends Record { private final List<String> segments;
/*    */   private final List<String> variables;
/*    */   
/*    */   public MacroInvocation(List<String> list, List<String> list2) {
/*    */     this.segments = list;
/*    */     this.variables = list2;
/*    */   }
/*    */   
/*    */   public static MacroInvocation parse(String command) {
/* 10 */     ImmutableList.Builder<String> builder = ImmutableList.builder();
/* 11 */     ImmutableList.Builder<String> builder2 = ImmutableList.builder();
/* 12 */     int i = command.length();
/* 13 */     int j = 0;
/* 14 */     int k = command.indexOf('$');
/*    */     
/* 16 */     while (k != -1) {
/* 17 */       if (k == i - 1 || command.charAt(k + 1) != '(') {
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
/* 33 */         k = command.indexOf('$', k + 1); continue;
/*    */       }  builder.add(command.substring(j, k)); int l = command.indexOf(')', k + 1); if (l == -1)
/*    */         throw new IllegalArgumentException("Unterminated macro variable");  String string = command.substring(k + 2, l); if (!isValidMacroName(string))
/*    */         throw new IllegalArgumentException("Invalid macro variable name '" + string + "'");  builder2.add(string); j = l + 1; k = command.indexOf('$', j);
/* 37 */     }  if (j == 0) {
/* 38 */       throw new IllegalArgumentException("No variables in macro");
/*    */     }
/* 40 */     if (j != i) {
/* 41 */       builder.add(command.substring(j));
/*    */     }
/*    */     
/* 44 */     return new MacroInvocation((List<String>)builder.build(), (List<String>)builder2.build());
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean isValidMacroName(String name) {
/* 49 */     for (int i = 0; i < name.length(); i++) {
/* 50 */       char c = name.charAt(i);
/* 51 */       if (!Character.isLetterOrDigit(c) && c != '_') {
/* 52 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 56 */     return true;
/*    */   }
/*    */   
/*    */   public String apply(List<String> arguments) {
/* 60 */     StringBuilder stringBuilder = new StringBuilder();
/*    */     
/* 62 */     for (int i = 0; i < this.variables.size(); i++) {
/* 63 */       stringBuilder.append(this.segments.get(i)).append(arguments.get(i));
/* 64 */       CommandFunction.validateCommandLength(stringBuilder);
/*    */     } 
/*    */     
/* 67 */     if (this.segments.size() > this.variables.size()) {
/* 68 */       stringBuilder.append((String)this.segments.getLast());
/*    */     }
/*    */     
/* 71 */     CommandFunction.validateCommandLength(stringBuilder);
/* 72 */     return stringBuilder.toString();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/MacroInvocation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/MacroInvocation;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/MacroInvocation;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/command/MacroInvocation;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/MacroInvocation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/command/MacroInvocation;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<String> segments() {
/*    */     return this.segments;
/*    */   }
/*    */   
/*    */   public List<String> variables() {
/*    */     return this.variables;
/*    */   } }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\MacroInvocation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */