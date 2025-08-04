/*    */ package net.minecraft.util.context;
/*    */ 
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class ContextParameter<T> {
/*    */   private final Identifier id;
/*    */   
/*    */   public ContextParameter(Identifier id) {
/*  9 */     this.id = id;
/*    */   }
/*    */   
/*    */   public static <T> ContextParameter<T> of(String id) {
/* 13 */     return new ContextParameter<>(Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   public Identifier getId() {
/* 17 */     return this.id;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 21 */     return "<parameter " + String.valueOf(this.id) + ">";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\context\ContextParameter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */