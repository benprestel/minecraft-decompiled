/*     */ package net.minecraft.loot;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.loot.context.LootContextAware;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import net.minecraft.util.context.ContextType;
/*     */ 
/*     */ public class LootTableReporter {
/*     */   private final ErrorReporter errorReporter;
/*     */   private final ContextType contextType;
/*     */   private final Optional<RegistryEntryLookup.RegistryLookup> dataLookup;
/*     */   private final Set<RegistryKey<?>> referenceStack;
/*     */   
/*     */   public LootTableReporter(ErrorReporter errorReporter, ContextType contextType, RegistryEntryLookup.RegistryLookup dataLookup) {
/*  21 */     this(errorReporter, contextType, Optional.of(dataLookup), Set.of());
/*     */   }
/*     */   
/*     */   public LootTableReporter(ErrorReporter errorReporter, ContextType contextType) {
/*  25 */     this(errorReporter, contextType, Optional.empty(), Set.of());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private LootTableReporter(ErrorReporter errorReporter, ContextType contextType, Optional<RegistryEntryLookup.RegistryLookup> dataLookup, Set<RegistryKey<?>> referenceStack) {
/*  31 */     this.errorReporter = errorReporter;
/*  32 */     this.contextType = contextType;
/*  33 */     this.dataLookup = dataLookup;
/*  34 */     this.referenceStack = referenceStack;
/*     */   }
/*     */   
/*     */   public LootTableReporter makeChild(ErrorReporter.Context context) {
/*  38 */     return new LootTableReporter(this.errorReporter.makeChild(context), this.contextType, this.dataLookup, this.referenceStack);
/*     */   }
/*     */   
/*     */   public LootTableReporter makeChild(ErrorReporter.Context context, RegistryKey<?> key) {
/*  42 */     ImmutableSet immutableSet = ImmutableSet.builder().addAll(this.referenceStack).add(key).build();
/*  43 */     return new LootTableReporter(this.errorReporter.makeChild(context), this.contextType, this.dataLookup, (Set<RegistryKey<?>>)immutableSet);
/*     */   }
/*     */   
/*     */   public boolean isInStack(RegistryKey<?> key) {
/*  47 */     return this.referenceStack.contains(key);
/*     */   }
/*     */   
/*     */   public void report(ErrorReporter.Error error) {
/*  51 */     this.errorReporter.report(error);
/*     */   }
/*     */   
/*     */   public void validateContext(LootContextAware contextAware) {
/*  55 */     Set<ContextParameter<?>> set = contextAware.getAllowedParameters();
/*  56 */     Sets.SetView setView = Sets.difference(set, this.contextType.getAllowed());
/*  57 */     if (!setView.isEmpty()) {
/*  58 */       this.errorReporter.report(new ParametersNotProvidedError((Set<ContextParameter<?>>)setView));
/*     */     }
/*     */   }
/*     */   
/*     */   public RegistryEntryLookup.RegistryLookup getDataLookup() {
/*  63 */     return this.dataLookup.<Throwable>orElseThrow(() -> new UnsupportedOperationException("References not allowed"));
/*     */   }
/*     */   
/*     */   public boolean canUseReferences() {
/*  67 */     return this.dataLookup.isPresent();
/*     */   }
/*     */   
/*     */   public LootTableReporter withContextType(ContextType contextType) {
/*  71 */     return new LootTableReporter(this.errorReporter, contextType, this.dataLookup, this.referenceStack);
/*     */   }
/*     */   
/*     */   public ErrorReporter getErrorReporter() {
/*  75 */     return this.errorReporter;
/*     */   }
/*     */   
/*     */   public static final class ParametersNotProvidedError
/*     */     extends Record
/*     */     implements ErrorReporter.Error {
/*     */     private final Set<ContextParameter<?>> notProvided;
/*     */     
/*     */     public ParametersNotProvidedError(Set<ContextParameter<?>> set) {
/*     */       this.notProvided = set;
/*     */     }
/*     */     
/*     */     public String getMessage() {
/*  88 */       return "Parameters " + String.valueOf(this.notProvided) + " are not provided in this context";
/*     */     } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/LootTableReporter$ParametersNotProvidedError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$ParametersNotProvidedError; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/LootTableReporter$ParametersNotProvidedError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$ParametersNotProvidedError; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/LootTableReporter$ParametersNotProvidedError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/LootTableReporter$ParametersNotProvidedError;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public Set<ContextParameter<?>> notProvided() { return this.notProvided; } }
/*     */   public static final class RecursionError extends Record implements ErrorReporter.Error { private final RegistryKey<?> referenced;
/*     */     public RecursionError(RegistryKey<?> registryKey) {
/*     */       this.referenced = registryKey;
/*     */     }
/*  95 */     public String getMessage() { return String.valueOf(this.referenced.getValue()) + " of type " + String.valueOf(this.referenced.getValue()) + " is recursively called"; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/LootTableReporter$RecursionError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$RecursionError; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/LootTableReporter$RecursionError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$RecursionError; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/LootTableReporter$RecursionError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/LootTableReporter$RecursionError;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public RegistryKey<?> referenced() { return this.referenced; } }
/*     */    public static final class MissingElementError extends Record implements ErrorReporter.Error
/*     */   {
/*     */     private final RegistryKey<?> referenced; public MissingElementError(RegistryKey<?> registryKey) { this.referenced = registryKey; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/LootTableReporter$MissingElementError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$MissingElementError; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/LootTableReporter$MissingElementError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 102 */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$MissingElementError; } public String getMessage() { return "Missing element " + String.valueOf(this.referenced.getValue()) + " of type " + String.valueOf(this.referenced.getRegistry()); } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/LootTableReporter$MissingElementError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/LootTableReporter$MissingElementError;
/* 102 */       //   0	8	1	object	Ljava/lang/Object; } public RegistryKey<?> referenced() { return this.referenced; } } public static final class ReferenceNotAllowedError extends Record implements ErrorReporter.Error { public String getMessage() { return "Reference to " + String.valueOf(this.referenced.getValue()) + " of type " + String.valueOf(this.referenced.getRegistry()) + " was used, but references are not allowed"; }
/*     */ 
/*     */     
/*     */     private final RegistryKey<?> referenced;
/*     */     
/*     */     public ReferenceNotAllowedError(RegistryKey<?> registryKey) {
/*     */       this.referenced = registryKey;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/LootTableReporter$ReferenceNotAllowedError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$ReferenceNotAllowedError;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/LootTableReporter$ReferenceNotAllowedError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/LootTableReporter$ReferenceNotAllowedError;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/LootTableReporter$ReferenceNotAllowedError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/LootTableReporter$ReferenceNotAllowedError;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryKey<?> referenced() {
/*     */       return this.referenced;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\LootTableReporter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */