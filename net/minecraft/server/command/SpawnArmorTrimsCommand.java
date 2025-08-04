/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.ToIntFunction;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.command.argument.RegistryKeyArgumentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.EquippableComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.decoration.ArmorStandEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrim;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPatterns;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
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
/*     */ public class SpawnArmorTrimsCommand
/*     */ {
/*  70 */   private static final List<RegistryKey<ArmorTrimPattern>> PATTERNS = List.of((RegistryKey<ArmorTrimPattern>[])new RegistryKey[] { ArmorTrimPatterns.SENTRY, ArmorTrimPatterns.DUNE, ArmorTrimPatterns.COAST, ArmorTrimPatterns.WILD, ArmorTrimPatterns.WARD, ArmorTrimPatterns.EYE, ArmorTrimPatterns.VEX, ArmorTrimPatterns.TIDE, ArmorTrimPatterns.SNOUT, ArmorTrimPatterns.RIB, ArmorTrimPatterns.SPIRE, ArmorTrimPatterns.WAYFINDER, ArmorTrimPatterns.SHAPER, ArmorTrimPatterns.SILENCE, ArmorTrimPatterns.RAISER, ArmorTrimPatterns.HOST, ArmorTrimPatterns.FLOW, ArmorTrimPatterns.BOLT }); private static final List<RegistryKey<ArmorTrimMaterial>> MATERIALS = List.of((RegistryKey<ArmorTrimMaterial>[])new RegistryKey[] { ArmorTrimMaterials.QUARTZ, ArmorTrimMaterials.IRON, ArmorTrimMaterials.NETHERITE, ArmorTrimMaterials.REDSTONE, ArmorTrimMaterials.COPPER, ArmorTrimMaterials.GOLD, ArmorTrimMaterials.EMERALD, ArmorTrimMaterials.DIAMOND, ArmorTrimMaterials.LAPIS, ArmorTrimMaterials.AMETHYST, ArmorTrimMaterials.RESIN }); private static final ToIntFunction<RegistryKey<ArmorTrimPattern>> PATTERN_INDEX_GETTER = Util.lastIndexGetter(PATTERNS); private static final ToIntFunction<RegistryKey<ArmorTrimMaterial>> MATERIAL_INDEX_GETTER = Util.lastIndexGetter(MATERIALS); static { INVALID_PATTERN_EXCEPTION = new DynamicCommandExceptionType(pattern -> Text.stringifiedTranslatable("Invalid pattern", new Object[] { pattern })); }
/*     */   
/*     */   private static final DynamicCommandExceptionType INVALID_PATTERN_EXCEPTION;
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  74 */     dispatcher.register(
/*  75 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("spawn_armor_trims")
/*  76 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  77 */         .then(CommandManager.literal("*_lag_my_game").executes(context -> execute((ServerCommandSource)context.getSource(), (PlayerEntity)((ServerCommandSource)context.getSource()).getPlayerOrThrow()))))
/*  78 */         .then(
/*  79 */           CommandManager.<T>argument("pattern", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.TRIM_PATTERN))
/*     */ 
/*     */           
/*  82 */           .executes(context -> execute((ServerCommandSource)context.getSource(), (PlayerEntity)((ServerCommandSource)context.getSource()).getPlayerOrThrow(), RegistryKeyArgumentType.getKey(context, "pattern", RegistryKeys.TRIM_PATTERN, INVALID_PATTERN_EXCEPTION)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, PlayerEntity player) {
/*  92 */     return execute(source, player, source.getServer().getRegistryManager().getOrThrow(RegistryKeys.TRIM_PATTERN).streamEntries());
/*     */   }
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, PlayerEntity player, RegistryKey<ArmorTrimPattern> pattern) {
/*  97 */     return execute(source, player, Stream.of(source.getServer().getRegistryManager().getOrThrow(RegistryKeys.TRIM_PATTERN).getOptional(pattern).orElseThrow()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int execute(ServerCommandSource source, PlayerEntity player, Stream<RegistryEntry.Reference<ArmorTrimPattern>> patterns) {
/* 104 */     ServerWorld serverWorld = source.getWorld();
/*     */     
/* 106 */     List<RegistryEntry.Reference<ArmorTrimPattern>> list = patterns.sorted(Comparator.comparing(pattern -> Integer.valueOf(PATTERN_INDEX_GETTER.applyAsInt(pattern.registryKey())))).toList();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 112 */     List<RegistryEntry.Reference<ArmorTrimMaterial>> list2 = serverWorld.getRegistryManager().getOrThrow(RegistryKeys.TRIM_MATERIAL).streamEntries().sorted(Comparator.comparing(material -> Integer.valueOf(MATERIAL_INDEX_GETTER.applyAsInt(material.registryKey())))).toList();
/*     */     
/* 114 */     List<RegistryEntry.Reference<Item>> list3 = getArmorItems((RegistryWrapper<Item>)serverWorld.getRegistryManager().getOrThrow(RegistryKeys.ITEM));
/* 115 */     BlockPos blockPos = player.getBlockPos().offset(player.getHorizontalFacing(), 5);
/* 116 */     double d = 3.0D;
/*     */     
/* 118 */     for (int i = 0; i < list2.size(); i++) {
/* 119 */       RegistryEntry.Reference<ArmorTrimMaterial> reference = list2.get(i);
/*     */       
/* 121 */       for (int j = 0; j < list.size(); j++) {
/* 122 */         RegistryEntry.Reference<ArmorTrimPattern> reference2 = list.get(j);
/* 123 */         ArmorTrim armorTrim = new ArmorTrim((RegistryEntry)reference, (RegistryEntry)reference2);
/*     */         
/* 125 */         for (int k = 0; k < list3.size(); k++) {
/* 126 */           RegistryEntry.Reference<Item> reference3 = list3.get(k);
/* 127 */           double e = blockPos.getX() + 0.5D - k * 3.0D;
/* 128 */           double f = blockPos.getY() + 0.5D + i * 3.0D;
/* 129 */           double g = blockPos.getZ() + 0.5D + (j * 10);
/* 130 */           ArmorStandEntity armorStandEntity = new ArmorStandEntity((World)serverWorld, e, f, g);
/* 131 */           armorStandEntity.setYaw(180.0F);
/* 132 */           armorStandEntity.setNoGravity(true);
/* 133 */           ItemStack itemStack = new ItemStack((RegistryEntry)reference3);
/* 134 */           EquippableComponent equippableComponent = Objects.<EquippableComponent>requireNonNull((EquippableComponent)itemStack.get(DataComponentTypes.EQUIPPABLE));
/* 135 */           itemStack.set(DataComponentTypes.TRIM, armorTrim);
/* 136 */           armorStandEntity.equipStack(equippableComponent.slot(), itemStack);
/* 137 */           if (k == 0) {
/* 138 */             armorStandEntity.setCustomName((Text)((ArmorTrimPattern)armorTrim.pattern().value()).getDescription(armorTrim.material()).copy().append(" & ").append(((ArmorTrimMaterial)armorTrim.material().value()).description()));
/*     */ 
/*     */             
/* 141 */             armorStandEntity.setCustomNameVisible(true);
/*     */           } else {
/* 143 */             armorStandEntity.setInvisible(true);
/*     */           } 
/*     */           
/* 146 */           serverWorld.spawnEntity((Entity)armorStandEntity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 151 */     source.sendFeedback(() -> Text.literal("Armorstands with trimmed armor spawned around you"), true);
/* 152 */     return 1;
/*     */   }
/*     */   
/*     */   private static List<RegistryEntry.Reference<Item>> getArmorItems(RegistryWrapper<Item> itemRegistry) {
/* 156 */     List<RegistryEntry.Reference<Item>> list = new ArrayList<>();
/* 157 */     itemRegistry.streamEntries().forEach(entry -> {
/*     */           EquippableComponent equippableComponent = (EquippableComponent)((Item)entry.value()).getComponents().get(DataComponentTypes.EQUIPPABLE);
/*     */           if (equippableComponent != null && equippableComponent.slot().getType() == EquipmentSlot.Type.HUMANOID_ARMOR && equippableComponent.assetId().isPresent()) {
/*     */             list.add(entry);
/*     */           }
/*     */         });
/* 163 */     return list;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SpawnArmorTrimsCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */