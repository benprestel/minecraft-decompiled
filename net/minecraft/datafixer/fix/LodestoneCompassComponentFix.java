/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ 
/*    */ public class LodestoneCompassComponentFix extends ComponentFix {
/*    */   public LodestoneCompassComponentFix(Schema outputSchema) {
/*  9 */     super(outputSchema, "LodestoneCompassComponentFix", "minecraft:lodestone_target", "minecraft:lodestone_tracker");
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> fixComponent(Dynamic<T> dynamic) {
/* 14 */     Optional<Dynamic<T>> optional = dynamic.get("pos").result();
/* 15 */     Optional<Dynamic<T>> optional2 = dynamic.get("dimension").result();
/* 16 */     dynamic = dynamic.remove("pos").remove("dimension");
/* 17 */     if (optional.isPresent() && optional2.isPresent()) {
/* 18 */       dynamic = dynamic.set("target", dynamic.emptyMap().set("pos", optional.get()).set("dimension", optional2.get()));
/*    */     }
/*    */     
/* 21 */     return dynamic;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LodestoneCompassComponentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */