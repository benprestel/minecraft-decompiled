/*    */ package net.minecraft.data.advancement.vanilla;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.advancement.AdvancementProvider;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ 
/*    */ public class VanillaAdvancementProviders {
/*    */   public static AdvancementProvider createVanillaProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 11 */     return new AdvancementProvider(output, registriesFuture, 
/*    */ 
/*    */         
/* 14 */         List.of(new VanillaEndTabAdvancementGenerator(), new VanillaHusbandryTabAdvancementGenerator(), new VanillaAdventureTabAdvancementGenerator(), new VanillaNetherTabAdvancementGenerator(), new VanillaStoryTabAdvancementGenerator()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\vanilla\VanillaAdvancementProviders.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */