/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.Collection;
/*    */ import java.util.Map;
/*    */ import net.minecraft.advancement.Advancement;
/*    */ import net.minecraft.advancement.AdvancementEntry;
/*    */ import net.minecraft.advancement.AdvancementManager;
/*    */ import net.minecraft.advancement.AdvancementPositioner;
/*    */ import net.minecraft.advancement.PlacedAdvancement;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.resource.JsonDataLoader;
/*    */ import net.minecraft.resource.ResourceManager;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.profiler.Profiler;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class ServerAdvancementLoader extends JsonDataLoader<Advancement> {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private Map<Identifier, AdvancementEntry> advancements;
/*    */   private AdvancementManager manager;
/*    */   private final RegistryWrapper.WrapperLookup registries;
/*    */   
/*    */   public ServerAdvancementLoader(RegistryWrapper.WrapperLookup registries) {
/* 30 */     super(registries, Advancement.CODEC, RegistryKeys.ADVANCEMENT); this.advancements = Map.of(); this.manager = new AdvancementManager();
/* 31 */     this.registries = registries;
/*    */   }
/*    */   
/*    */   protected void apply(Map<Identifier, Advancement> map, ResourceManager resourceManager, Profiler profiler) {
/* 35 */     ImmutableMap.Builder<Identifier, AdvancementEntry> builder = ImmutableMap.builder();
/* 36 */     map.forEach((id, advancement) -> {
/*    */           validate(id, advancement);
/*    */           builder.put(id, new AdvancementEntry(id, advancement));
/*    */         });
/* 40 */     this.advancements = (Map<Identifier, AdvancementEntry>)builder.buildOrThrow();
/* 41 */     AdvancementManager advancementManager = new AdvancementManager();
/* 42 */     advancementManager.addAll(this.advancements.values());
/*    */     
/* 44 */     for (PlacedAdvancement placedAdvancement : advancementManager.getRoots()) {
/* 45 */       if (placedAdvancement.getAdvancementEntry().value().display().isPresent()) {
/* 46 */         AdvancementPositioner.arrangeForTree(placedAdvancement);
/*    */       }
/*    */     } 
/*    */     
/* 50 */     this.manager = advancementManager;
/*    */   }
/*    */   
/*    */   private void validate(Identifier id, Advancement advancement) {
/* 54 */     ErrorReporter.Impl impl = new ErrorReporter.Impl();
/* 55 */     advancement.validate((ErrorReporter)impl, (RegistryEntryLookup.RegistryLookup)this.registries);
/* 56 */     if (!impl.isEmpty()) {
/* 57 */       LOGGER.warn("Found validation problems in advancement {}: \n{}", id, impl.getErrorsAsString());
/*    */     }
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public AdvancementEntry get(Identifier id) {
/* 63 */     return this.advancements.get(id);
/*    */   }
/*    */   
/*    */   public AdvancementManager getManager() {
/* 67 */     return this.manager;
/*    */   }
/*    */   
/*    */   public Collection<AdvancementEntry> getAdvancements() {
/* 71 */     return this.advancements.values();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerAdvancementLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */