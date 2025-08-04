/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Lookup
/*     */ {
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   
/*     */   public Lookup(RegistryWrapper.WrapperLookup registries) {
/*  96 */     this.registries = registries;
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup createRegistryLookup() {
/* 100 */     return this.registries;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable getLootTable(RegistryKey<LootTable> key) {
/* 106 */     return this.registries.<LootTable>getOptional(RegistryKeys.LOOT_TABLE).flatMap(registryEntryLookup -> registryEntryLookup.getOptional(registryKey)).map(RegistryEntry::value).orElse(LootTable.EMPTY);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ReloadableRegistries$Lookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */