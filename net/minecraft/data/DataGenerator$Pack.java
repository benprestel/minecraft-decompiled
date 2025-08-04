/*    */ package net.minecraft.data;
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
/*    */ 
/*    */ 
/*    */ public class Pack
/*    */ {
/*    */   private final boolean shouldRun;
/*    */   private final String packName;
/*    */   private final DataOutput output;
/*    */   
/*    */   Pack(DataGenerator dataGenerator, boolean shouldRun, String name, DataOutput output) {
/* 71 */     this.shouldRun = shouldRun;
/* 72 */     this.packName = name;
/* 73 */     this.output = output;
/*    */   }
/*    */   
/*    */   public <T extends DataProvider> T addProvider(DataProvider.Factory<T> factory) {
/* 77 */     T dataProvider = factory.create(this.output);
/* 78 */     String string = this.packName + "/" + this.packName;
/* 79 */     if (!this.field_40827.providerNames.add(string)) {
/* 80 */       throw new IllegalStateException("Duplicate provider: " + string);
/*    */     }
/* 82 */     if (this.shouldRun) {
/* 83 */       this.field_40827.runningProviders.put(string, (DataProvider)dataProvider);
/*    */     }
/*    */     
/* 86 */     return dataProvider;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DataGenerator$Pack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */