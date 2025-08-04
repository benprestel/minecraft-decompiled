/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ 
/*    */ public class PointOfInterestRenameFix
/*    */   extends PointOfInterestFix {
/*    */   public PointOfInterestRenameFix(Schema outputSchema, String name, Function<String, String> renamer) {
/* 13 */     super(outputSchema, name);
/* 14 */     this.renamer = renamer;
/*    */   }
/*    */   private final Function<String, String> renamer;
/*    */   
/*    */   protected <T> Stream<Dynamic<T>> update(Stream<Dynamic<T>> dynamics) {
/* 19 */     return dynamics.map(dynamic -> dynamic.update("type", ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\PointOfInterestRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */