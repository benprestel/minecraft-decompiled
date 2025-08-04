/*    */ package net.minecraft.data.advancement;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.CompletionStage;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.advancement.Advancement;
/*    */ import net.minecraft.advancement.AdvancementEntry;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.DataProvider;
/*    */ import net.minecraft.data.DataWriter;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class AdvancementProvider
/*    */   implements DataProvider {
/*    */   private final DataOutput.PathResolver pathResolver;
/*    */   
/*    */   public AdvancementProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, List<AdvancementTabGenerator> tabGenerators) {
/* 25 */     this.pathResolver = output.getResolver(RegistryKeys.ADVANCEMENT);
/* 26 */     this.tabGenerators = tabGenerators;
/* 27 */     this.registriesFuture = registriesFuture;
/*    */   }
/*    */   private final List<AdvancementTabGenerator> tabGenerators; private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 32 */     return this.registriesFuture.thenCompose(registries -> {
/*    */           Set<Identifier> set = new HashSet<>();
/*    */           List<CompletableFuture<?>> list = new ArrayList<>();
/*    */           Consumer<AdvancementEntry> consumer = ();
/*    */           for (AdvancementTabGenerator advancementTabGenerator : this.tabGenerators) {
/*    */             advancementTabGenerator.accept(registries, consumer);
/*    */           }
/*    */           return CompletableFuture.allOf((CompletableFuture<?>[])list.toArray(()));
/*    */         });
/*    */   }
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
/*    */   public String getName() {
/* 54 */     return "Advancements";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\AdvancementProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */