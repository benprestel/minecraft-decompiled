/*    */ package net.minecraft.server.filter;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.network.message.FilterMask;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class FilteredMessage
/*    */   extends Record
/*    */ {
/*    */   private final String raw;
/*    */   private final FilterMask mask;
/*    */   
/*    */   public static FilteredMessage permitted(String raw) {
/* 14 */     return new FilteredMessage(raw, FilterMask.PASS_THROUGH); } public static final FilteredMessage EMPTY = permitted(""); public FilteredMessage(String string, FilterMask filterMask) {
/*    */     this.raw = string;
/*    */     this.mask = filterMask;
/*    */   } public static FilteredMessage censored(String raw) {
/* 18 */     return new FilteredMessage(raw, FilterMask.FULLY_FILTERED);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String filter() {
/* 23 */     return this.mask.filter(this.raw);
/*    */   }
/*    */   
/*    */   public String getString() {
/* 27 */     return Objects.<String>requireNonNullElse(filter(), "");
/*    */   }
/*    */   
/*    */   public boolean isFiltered() {
/* 31 */     return !this.mask.isPassThrough();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/filter/FilteredMessage;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/filter/FilteredMessage;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/filter/FilteredMessage;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/filter/FilteredMessage;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/filter/FilteredMessage;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/filter/FilteredMessage;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String raw() {
/*    */     return this.raw;
/*    */   }
/*    */   
/*    */   public FilterMask mask() {
/*    */     return this.mask;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\filter\FilteredMessage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */