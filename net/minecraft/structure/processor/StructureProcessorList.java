/*    */ package net.minecraft.structure.processor;
/*    */ 
/*    */ import java.util.List;
/*    */ 
/*    */ public class StructureProcessorList {
/*    */   private final List<StructureProcessor> list;
/*    */   
/*    */   public StructureProcessorList(List<StructureProcessor> list) {
/*  9 */     this.list = list;
/*    */   }
/*    */   
/*    */   public List<StructureProcessor> getList() {
/* 13 */     return this.list;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 17 */     return "ProcessorList[" + String.valueOf(this.list) + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\StructureProcessorList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */