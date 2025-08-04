/*   */ package net.minecraft.dialog.input;
/*   */ import com.mojang.serialization.MapCodec;
/*   */ import net.minecraft.registry.Registries;
/*   */ 
/*   */ public interface InputControl {
/*   */   static {
/* 7 */     CODEC = Registries.INPUT_CONTROL_TYPE.getCodec().dispatchMap(InputControl::getCodec, mapCodec -> mapCodec);
/*   */   }
/*   */   
/*   */   public static final MapCodec<InputControl> CODEC;
/*   */   
/*   */   MapCodec<? extends InputControl> getCodec();
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\input\InputControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */