/*     */ package net.minecraft.village;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.PointOfInterestTypeTags;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.poi.PointOfInterestType;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class VillagerProfession extends Record {
/*     */   private final Text id;
/*     */   private final Predicate<RegistryEntry<PointOfInterestType>> heldWorkstation;
/*     */   private final Predicate<RegistryEntry<PointOfInterestType>> acquirableWorkstation;
/*     */   private final ImmutableSet<Item> gatherableItems;
/*     */   private final ImmutableSet<Block> secondaryJobSites;
/*     */   @Nullable
/*     */   private final SoundEvent workSound;
/*     */   public static final Predicate<RegistryEntry<PointOfInterestType>> IS_ACQUIRABLE_JOB_SITE;
/*  30 */   public static final RegistryKey<VillagerProfession> NONE = of("none"), ARMORER = of("armorer"), BUTCHER = of("butcher"), CARTOGRAPHER = of("cartographer"), CLERIC = of("cleric"), FARMER = of("farmer"), FISHERMAN = of("fisherman"), FLETCHER = of("fletcher"), LEATHERWORKER = of("leatherworker"), LIBRARIAN = of("librarian"), MASON = of("mason"), NITWIT = of("nitwit"), SHEPHERD = of("shepherd"), TOOLSMITH = of("toolsmith"), WEAPONSMITH = of("weaponsmith"); static { IS_ACQUIRABLE_JOB_SITE = (poiType -> poiType.isIn(PointOfInterestTypeTags.ACQUIRABLE_JOB_SITE)); }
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
/*     */   private static RegistryKey<VillagerProfession> of(String id) {
/*  48 */     return RegistryKey.of(RegistryKeys.VILLAGER_PROFESSION, Identifier.ofVanilla(id));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, RegistryKey<PointOfInterestType> heldWorkstation, @Nullable SoundEvent workSound) {
/*  54 */     return register(registry, key, entry -> entry.matchesKey(registryKey), entry -> entry.matchesKey(registryKey), workSound);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, Predicate<RegistryEntry<PointOfInterestType>> heldWorkstation, Predicate<RegistryEntry<PointOfInterestType>> acquirableWorkstation, @Nullable SoundEvent workSound) {
/*  64 */     return register(registry, key, heldWorkstation, acquirableWorkstation, ImmutableSet.of(), ImmutableSet.of(), workSound);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, RegistryKey<PointOfInterestType> heldWorkstation, ImmutableSet<Item> gatherableItems, ImmutableSet<Block> secondaryJobSites, @Nullable SoundEvent workSound) {
/*  76 */     return register(registry, key, entry -> entry.matchesKey(registryKey), entry -> entry.matchesKey(registryKey), gatherableItems, secondaryJobSites, workSound);
/*     */   }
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
/*     */   private static VillagerProfession register(Registry<VillagerProfession> registry, RegistryKey<VillagerProfession> key, Predicate<RegistryEntry<PointOfInterestType>> heldWorkstation, Predicate<RegistryEntry<PointOfInterestType>> acquirableWorkstation, ImmutableSet<Item> gatherableItems, ImmutableSet<Block> secondaryJobSites, @Nullable SoundEvent workSound) {
/*  89 */     return (VillagerProfession)Registry.register(registry, key, new VillagerProfession(
/*     */ 
/*     */ 
/*     */           
/*  93 */           (Text)Text.translatable("entity." + key.getValue().getNamespace() + ".villager." + key.getValue().getPath()), heldWorkstation, acquirableWorkstation, gatherableItems, secondaryJobSites, workSound));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static VillagerProfession registerAndGetDefault(Registry<VillagerProfession> registry) {
/* 104 */     register(registry, NONE, PointOfInterestType.NONE, IS_ACQUIRABLE_JOB_SITE, null);
/* 105 */     register(registry, ARMORER, PointOfInterestTypes.ARMORER, SoundEvents.ENTITY_VILLAGER_WORK_ARMORER);
/* 106 */     register(registry, BUTCHER, PointOfInterestTypes.BUTCHER, SoundEvents.ENTITY_VILLAGER_WORK_BUTCHER);
/* 107 */     register(registry, CARTOGRAPHER, PointOfInterestTypes.CARTOGRAPHER, SoundEvents.ENTITY_VILLAGER_WORK_CARTOGRAPHER);
/* 108 */     register(registry, CLERIC, PointOfInterestTypes.CLERIC, SoundEvents.ENTITY_VILLAGER_WORK_CLERIC);
/*     */     
/* 110 */     register(registry, FARMER, PointOfInterestTypes.FARMER, ImmutableSet.of(Items.WHEAT, Items.WHEAT_SEEDS, Items.BEETROOT_SEEDS, Items.BONE_MEAL), ImmutableSet.of(Blocks.FARMLAND), SoundEvents.ENTITY_VILLAGER_WORK_FARMER);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     register(registry, FISHERMAN, PointOfInterestTypes.FISHERMAN, SoundEvents.ENTITY_VILLAGER_WORK_FISHERMAN);
/* 118 */     register(registry, FLETCHER, PointOfInterestTypes.FLETCHER, SoundEvents.ENTITY_VILLAGER_WORK_FLETCHER);
/* 119 */     register(registry, LEATHERWORKER, PointOfInterestTypes.LEATHERWORKER, SoundEvents.ENTITY_VILLAGER_WORK_LEATHERWORKER);
/* 120 */     register(registry, LIBRARIAN, PointOfInterestTypes.LIBRARIAN, SoundEvents.ENTITY_VILLAGER_WORK_LIBRARIAN);
/* 121 */     register(registry, MASON, PointOfInterestTypes.MASON, SoundEvents.ENTITY_VILLAGER_WORK_MASON);
/* 122 */     register(registry, NITWIT, PointOfInterestType.NONE, PointOfInterestType.NONE, null);
/* 123 */     register(registry, SHEPHERD, PointOfInterestTypes.SHEPHERD, SoundEvents.ENTITY_VILLAGER_WORK_SHEPHERD);
/* 124 */     register(registry, TOOLSMITH, PointOfInterestTypes.TOOLSMITH, SoundEvents.ENTITY_VILLAGER_WORK_TOOLSMITH);
/* 125 */     return register(registry, WEAPONSMITH, PointOfInterestTypes.WEAPONSMITH, SoundEvents.ENTITY_VILLAGER_WORK_WEAPONSMITH);
/*     */   }
/*     */   
/*     */   public VillagerProfession(Text text, Predicate<RegistryEntry<PointOfInterestType>> predicate, Predicate<RegistryEntry<PointOfInterestType>> predicate2, ImmutableSet<Item> immutableSet, ImmutableSet<Block> immutableSet2, @Nullable SoundEvent soundEvent) {
/*     */     this.id = text;
/*     */     this.heldWorkstation = predicate;
/*     */     this.acquirableWorkstation = predicate2;
/*     */     this.gatherableItems = immutableSet;
/*     */     this.secondaryJobSites = immutableSet2;
/*     */     this.workSound = soundEvent;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/village/VillagerProfession;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/village/VillagerProfession;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/village/VillagerProfession;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/village/VillagerProfession;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/village/VillagerProfession;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/village/VillagerProfession;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Text id() {
/*     */     return this.id;
/*     */   }
/*     */   
/*     */   public Predicate<RegistryEntry<PointOfInterestType>> heldWorkstation() {
/*     */     return this.heldWorkstation;
/*     */   }
/*     */   
/*     */   public Predicate<RegistryEntry<PointOfInterestType>> acquirableWorkstation() {
/*     */     return this.acquirableWorkstation;
/*     */   }
/*     */   
/*     */   public ImmutableSet<Item> gatherableItems() {
/*     */     return this.gatherableItems;
/*     */   }
/*     */   
/*     */   public ImmutableSet<Block> secondaryJobSites() {
/*     */     return this.secondaryJobSites;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public SoundEvent workSound() {
/*     */     return this.workSound;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\VillagerProfession.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */