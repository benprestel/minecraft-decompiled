/*    */ package net.minecraft.dialog;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.dialog.input.BooleanInputControl;
/*    */ import net.minecraft.dialog.input.InputControl;
/*    */ import net.minecraft.dialog.input.NumberRangeInputControl;
/*    */ import net.minecraft.dialog.input.SingleOptionInputControl;
/*    */ import net.minecraft.dialog.input.TextInputControl;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class InputControlTypes {
/*    */   public static MapCodec<? extends InputControl> registerAndGetDefault(Registry<MapCodec<? extends InputControl>> registry) {
/* 14 */     Registry.register(registry, Identifier.ofVanilla("boolean"), BooleanInputControl.CODEC);
/* 15 */     Registry.register(registry, Identifier.ofVanilla("number_range"), NumberRangeInputControl.CODEC);
/* 16 */     Registry.register(registry, Identifier.ofVanilla("single_option"), SingleOptionInputControl.CODEC);
/* 17 */     return (MapCodec<? extends InputControl>)Registry.register(registry, Identifier.ofVanilla("text"), TextInputControl.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\InputControlTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */