/*    */ package net.minecraft.state.property;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class BooleanProperty
/*    */   extends Property<Boolean>
/*    */ {
/*    */   private static final List<Boolean> VALUES = List.of(Boolean.valueOf(true), Boolean.valueOf(false));
/*    */   private static final int TRUE_ORDINAL = 0;
/*    */   private static final int FALSE_ORDINAL = 1;
/*    */   
/*    */   private BooleanProperty(String name) {
/* 18 */     super(name, Boolean.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Boolean> getValues() {
/* 23 */     return VALUES;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static BooleanProperty of(String name) {
/* 33 */     return new BooleanProperty(name);
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Boolean> parse(String name) {
/* 38 */     switch (name) { case "true": case "false":  }  return 
/*    */ 
/*    */       
/* 41 */       Optional.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public String name(Boolean boolean_) {
/* 46 */     return boolean_.toString();
/*    */   }
/*    */   
/*    */   public int ordinal(Boolean boolean_) {
/* 50 */     return boolean_.booleanValue() ? 0 : 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\property\BooleanProperty.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */