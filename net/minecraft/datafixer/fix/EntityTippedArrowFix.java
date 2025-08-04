/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class EntityTippedArrowFix extends EntityRenameFix {
/*    */   public EntityTippedArrowFix(Schema schema, boolean bl) {
/*  8 */     super("EntityTippedArrowFix", schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected String rename(String oldName) {
/* 13 */     return Objects.equals(oldName, "TippedArrow") ? "Arrow" : oldName;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityTippedArrowFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */