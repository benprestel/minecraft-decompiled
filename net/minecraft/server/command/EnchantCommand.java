/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class EnchantCommand {
/*     */   private static final DynamicCommandExceptionType FAILED_ENTITY_EXCEPTION;
/*     */   private static final DynamicCommandExceptionType FAILED_ITEMLESS_EXCEPTION;
/*     */   
/*  24 */   static { FAILED_ENTITY_EXCEPTION = new DynamicCommandExceptionType(entityName -> Text.stringifiedTranslatable("commands.enchant.failed.entity", new Object[] { entityName }));
/*     */ 
/*     */     
/*  27 */     FAILED_ITEMLESS_EXCEPTION = new DynamicCommandExceptionType(entityName -> Text.stringifiedTranslatable("commands.enchant.failed.itemless", new Object[] { entityName }));
/*     */ 
/*     */     
/*  30 */     FAILED_INCOMPATIBLE_EXCEPTION = new DynamicCommandExceptionType(itemName -> Text.stringifiedTranslatable("commands.enchant.failed.incompatible", new Object[] { itemName }));
/*     */ 
/*     */     
/*  33 */     FAILED_LEVEL_EXCEPTION = new Dynamic2CommandExceptionType((level, maxLevel) -> Text.stringifiedTranslatable("commands.enchant.failed.level", new Object[] { level, maxLevel })); } private static final DynamicCommandExceptionType FAILED_INCOMPATIBLE_EXCEPTION; private static final Dynamic2CommandExceptionType FAILED_LEVEL_EXCEPTION; private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.enchant.failed"));
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  38 */     dispatcher.register(
/*  39 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("enchant")
/*  40 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  41 */         .then(
/*  42 */           CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.entities())
/*  43 */           .then((
/*  44 */             (RequiredArgumentBuilder)CommandManager.<T>argument("enchantment", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(registryAccess, RegistryKeys.ENCHANTMENT))
/*     */ 
/*     */             
/*  47 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<Enchantment>)RegistryEntryReferenceArgumentType.getEnchantment(context, "enchantment"), 1)))
/*     */ 
/*     */             
/*  50 */             .then(
/*  51 */               CommandManager.<T>argument("level", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */ 
/*     */               
/*  54 */               .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntities(context, "targets"), (RegistryEntry<Enchantment>)RegistryEntryReferenceArgumentType.getEnchantment(context, "enchantment"), IntegerArgumentType.getInteger(context, "level")))))));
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
/*     */   private static int execute(ServerCommandSource source, Collection<? extends Entity> targets, RegistryEntry<Enchantment> enchantment, int level) throws CommandSyntaxException {
/*  67 */     Enchantment enchantment2 = (Enchantment)enchantment.value();
/*  68 */     if (level > enchantment2.getMaxLevel()) {
/*  69 */       throw FAILED_LEVEL_EXCEPTION.create(Integer.valueOf(level), Integer.valueOf(enchantment2.getMaxLevel()));
/*     */     }
/*  71 */     int i = 0;
/*     */     
/*  73 */     for (Entity entity : targets) {
/*  74 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/*  75 */         ItemStack itemStack = livingEntity.getMainHandStack();
/*  76 */         if (!itemStack.isEmpty()) {
/*  77 */           if (enchantment2.isAcceptableItem(itemStack) && EnchantmentHelper.isCompatible(EnchantmentHelper.getEnchantments(itemStack).getEnchantments(), enchantment)) {
/*     */             
/*  79 */             itemStack.addEnchantment(enchantment, level);
/*  80 */             i++; continue;
/*  81 */           }  if (targets.size() == 1)
/*  82 */             throw FAILED_INCOMPATIBLE_EXCEPTION.create(itemStack.getName().getString());  continue;
/*     */         } 
/*  84 */         if (targets.size() == 1)
/*  85 */           throw FAILED_ITEMLESS_EXCEPTION.create(livingEntity.getName().getString());  continue; }
/*     */       
/*  87 */       if (targets.size() == 1) {
/*  88 */         throw FAILED_ENTITY_EXCEPTION.create(entity.getName().getString());
/*     */       }
/*     */     } 
/*     */     
/*  92 */     if (i == 0) {
/*  93 */       throw FAILED_EXCEPTION.create();
/*     */     }
/*  95 */     if (targets.size() == 1) {
/*     */       
/*  97 */       source.sendFeedback(() -> Text.translatable("commands.enchant.success.single", new Object[] { Enchantment.getName(registryEntry, i), ((Entity)collection.iterator().next()).getDisplayName() }), true);
/*     */     }
/*     */     else {
/*     */       
/* 101 */       source.sendFeedback(() -> Text.translatable("commands.enchant.success.multiple", new Object[] { Enchantment.getName(registryEntry, i), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 104 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\EnchantCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */