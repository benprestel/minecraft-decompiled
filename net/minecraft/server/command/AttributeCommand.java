/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.IdentifierArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class AttributeCommand {
/*     */   private static final DynamicCommandExceptionType ENTITY_FAILED_EXCEPTION;
/*     */   private static final Dynamic2CommandExceptionType NO_ATTRIBUTE_EXCEPTION;
/*     */   
/*     */   static {
/*  28 */     ENTITY_FAILED_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.attribute.failed.entity", new Object[] { name }));
/*     */ 
/*     */     
/*  31 */     NO_ATTRIBUTE_EXCEPTION = new Dynamic2CommandExceptionType((entityName, attributeName) -> Text.stringifiedTranslatable("commands.attribute.failed.no_attribute", new Object[] { entityName, attributeName }));
/*     */ 
/*     */     
/*  34 */     NO_MODIFIER_EXCEPTION = new Dynamic3CommandExceptionType((entityName, attributeName, uuid) -> Text.stringifiedTranslatable("commands.attribute.failed.no_modifier", new Object[] { attributeName, entityName, uuid }));
/*     */ 
/*     */     
/*  37 */     MODIFIER_ALREADY_PRESENT_EXCEPTION = new Dynamic3CommandExceptionType((entityName, attributeName, uuid) -> Text.stringifiedTranslatable("commands.attribute.failed.modifier_already_present", new Object[] { uuid, attributeName, entityName }));
/*     */   }
/*     */   private static final Dynamic3CommandExceptionType NO_MODIFIER_EXCEPTION; private static final Dynamic3CommandExceptionType MODIFIER_ALREADY_PRESENT_EXCEPTION;
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  41 */     dispatcher.register(
/*  42 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("attribute")
/*  43 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  44 */         .then(
/*  45 */           CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.entity())
/*  46 */           .then((
/*  47 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("attribute", (ArgumentType<T>)RegistryEntryReferenceArgumentType.registryEntry(registryAccess, RegistryKeys.ATTRIBUTE))
/*  48 */             .then((
/*  49 */               (LiteralArgumentBuilder)CommandManager.literal("get")
/*     */ 
/*     */               
/*  52 */               .executes(context -> executeValueGet((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), 1.0D)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  58 */               .then(
/*  59 */                 CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg())
/*     */ 
/*     */                 
/*  62 */                 .executes(context -> executeValueGet((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), DoubleArgumentType.getDouble(context, "scale"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  70 */             .then((
/*  71 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("base")
/*  72 */               .then(
/*  73 */                 CommandManager.literal("set")
/*  74 */                 .then(
/*  75 */                   CommandManager.<T>argument("value", (ArgumentType<T>)DoubleArgumentType.doubleArg())
/*     */ 
/*     */                   
/*  78 */                   .executes(context -> executeBaseValueSet((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), DoubleArgumentType.getDouble(context, "value"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  86 */               .then((
/*  87 */                 (LiteralArgumentBuilder)CommandManager.literal("get")
/*     */ 
/*     */                 
/*  90 */                 .executes(context -> executeBaseValueGet((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), 1.0D)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  96 */                 .then(
/*  97 */                   CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg())
/*     */ 
/*     */                   
/* 100 */                   .executes(context -> executeBaseValueGet((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), DoubleArgumentType.getDouble(context, "scale"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 108 */               .then(
/* 109 */                 CommandManager.literal("reset")
/*     */ 
/*     */                 
/* 112 */                 .executes(context -> executeResetToBaseValue((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 117 */             .then((
/* 118 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("modifier")
/* 119 */               .then(
/* 120 */                 CommandManager.literal("add")
/* 121 */                 .then(
/* 122 */                   CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/* 123 */                   .then((
/* 124 */                     (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("value", (ArgumentType<T>)DoubleArgumentType.doubleArg())
/* 125 */                     .then(
/* 126 */                       CommandManager.literal("add_value")
/*     */ 
/*     */                       
/* 129 */                       .executes(context -> executeModifierAdd((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), IdentifierArgumentType.getIdentifier(context, "id"), DoubleArgumentType.getDouble(context, "value"), EntityAttributeModifier.Operation.ADD_VALUE))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 138 */                     .then(
/* 139 */                       CommandManager.literal("add_multiplied_base")
/*     */ 
/*     */                       
/* 142 */                       .executes(context -> executeModifierAdd((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), IdentifierArgumentType.getIdentifier(context, "id"), DoubleArgumentType.getDouble(context, "value"), EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 151 */                     .then(
/* 152 */                       CommandManager.literal("add_multiplied_total")
/*     */ 
/*     */                       
/* 155 */                       .executes(context -> executeModifierAdd((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), IdentifierArgumentType.getIdentifier(context, "id"), DoubleArgumentType.getDouble(context, "value"), EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)))))))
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
/* 167 */               .then(
/* 168 */                 CommandManager.literal("remove")
/* 169 */                 .then(CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*     */ 
/*     */ 
/*     */                   
/* 173 */                   .suggests((context, builder) -> CommandSource.suggestIdentifiers(streamModifiers(EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute")), builder))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 179 */                   .executes(context -> executeModifierRemove((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), IdentifierArgumentType.getIdentifier(context, "id"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 187 */               .then(
/* 188 */                 CommandManager.literal("value")
/* 189 */                 .then(
/* 190 */                   CommandManager.literal("get")
/* 191 */                   .then((
/* 192 */                     (RequiredArgumentBuilder)CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*     */ 
/*     */                     
/* 195 */                     .suggests((context, builder) -> CommandSource.suggestIdentifiers(streamModifiers(EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute")), builder))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 201 */                     .executes(context -> executeModifierValueGet((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), IdentifierArgumentType.getIdentifier(context, "id"), 1.0D)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 208 */                     .then(
/* 209 */                       CommandManager.<T>argument("scale", (ArgumentType<T>)DoubleArgumentType.doubleArg())
/*     */ 
/*     */                       
/* 212 */                       .executes(context -> executeModifierValueGet((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), (RegistryEntry<EntityAttribute>)RegistryEntryReferenceArgumentType.getEntityAttribute(context, "attribute"), IdentifierArgumentType.getIdentifier(context, "id"), DoubleArgumentType.getDouble(context, "scale")))))))))));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static EntityAttributeInstance getAttributeInstance(Entity entity, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException {
/* 230 */     EntityAttributeInstance entityAttributeInstance = getLivingEntity(entity).getAttributes().getCustomInstance(attribute);
/* 231 */     if (entityAttributeInstance == null) {
/* 232 */       throw NO_ATTRIBUTE_EXCEPTION.create(entity.getName(), getName(attribute));
/*     */     }
/* 234 */     return entityAttributeInstance;
/*     */   }
/*     */ 
/*     */   
/*     */   private static LivingEntity getLivingEntity(Entity entity) throws CommandSyntaxException {
/* 239 */     if (!(entity instanceof LivingEntity)) {
/* 240 */       throw ENTITY_FAILED_EXCEPTION.create(entity.getName());
/*     */     }
/* 242 */     return (LivingEntity)entity;
/*     */   }
/*     */ 
/*     */   
/*     */   private static LivingEntity getLivingEntityWithAttribute(Entity entity, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException {
/* 247 */     LivingEntity livingEntity = getLivingEntity(entity);
/* 248 */     if (!livingEntity.getAttributes().hasAttribute(attribute)) {
/* 249 */       throw NO_ATTRIBUTE_EXCEPTION.create(entity.getName(), getName(attribute));
/*     */     }
/* 251 */     return livingEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeValueGet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, double multiplier) throws CommandSyntaxException {
/* 256 */     LivingEntity livingEntity = getLivingEntityWithAttribute(target, attribute);
/* 257 */     double d = livingEntity.getAttributeValue(attribute);
/* 258 */     source.sendFeedback(() -> Text.translatable("commands.attribute.value.get.success", new Object[] { getName(registryEntry), entity.getName(), Double.valueOf(d) }), false);
/* 259 */     return (int)(d * multiplier);
/*     */   }
/*     */   
/*     */   private static int executeBaseValueGet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, double multiplier) throws CommandSyntaxException {
/* 263 */     LivingEntity livingEntity = getLivingEntityWithAttribute(target, attribute);
/* 264 */     double d = livingEntity.getAttributeBaseValue(attribute);
/* 265 */     source.sendFeedback(() -> Text.translatable("commands.attribute.base_value.get.success", new Object[] { getName(registryEntry), entity.getName(), Double.valueOf(d) }), false);
/* 266 */     return (int)(d * multiplier);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeModifierValueGet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, Identifier id, double multiplier) throws CommandSyntaxException {
/* 272 */     LivingEntity livingEntity = getLivingEntityWithAttribute(target, attribute);
/* 273 */     AttributeContainer attributeContainer = livingEntity.getAttributes();
/* 274 */     if (!attributeContainer.hasModifierForAttribute(attribute, id)) {
/* 275 */       throw NO_MODIFIER_EXCEPTION.create(target.getName(), getName(attribute), id);
/*     */     }
/* 277 */     double d = attributeContainer.getModifierValue(attribute, id);
/* 278 */     source.sendFeedback(() -> Text.translatable("commands.attribute.modifier.value.get.success", new Object[] { Text.of(identifier), getName(registryEntry), entity.getName(), Double.valueOf(d) }), false);
/* 279 */     return (int)(d * multiplier);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Stream<Identifier> streamModifiers(Entity target, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException {
/* 284 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(target, attribute);
/* 285 */     return entityAttributeInstance.getModifiers().stream().map(EntityAttributeModifier::id);
/*     */   }
/*     */   
/*     */   private static int executeBaseValueSet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, double value) throws CommandSyntaxException {
/* 289 */     getAttributeInstance(target, attribute).setBaseValue(value);
/* 290 */     source.sendFeedback(() -> Text.translatable("commands.attribute.base_value.set.success", new Object[] { getName(registryEntry), entity.getName(), Double.valueOf(d) }), false);
/* 291 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeResetToBaseValue(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException {
/* 295 */     LivingEntity livingEntity = getLivingEntity(target);
/* 296 */     if (!livingEntity.getAttributes().resetToBaseValue(attribute)) {
/* 297 */       throw NO_ATTRIBUTE_EXCEPTION.create(target.getName(), getName(attribute));
/*     */     }
/* 299 */     double d = livingEntity.getAttributeBaseValue(attribute);
/* 300 */     source.sendFeedback(() -> Text.translatable("commands.attribute.base_value.reset.success", new Object[] { getName(registryEntry), entity.getName(), Double.valueOf(d) }), false);
/* 301 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeModifierAdd(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, Identifier id, double value, EntityAttributeModifier.Operation operation) throws CommandSyntaxException {
/* 308 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(target, attribute);
/* 309 */     EntityAttributeModifier entityAttributeModifier = new EntityAttributeModifier(id, value, operation);
/* 310 */     if (entityAttributeInstance.hasModifier(id)) {
/* 311 */       throw MODIFIER_ALREADY_PRESENT_EXCEPTION.create(target.getName(), getName(attribute), id);
/*     */     }
/* 313 */     entityAttributeInstance.addPersistentModifier(entityAttributeModifier);
/* 314 */     source.sendFeedback(() -> Text.translatable("commands.attribute.modifier.add.success", new Object[] { Text.of(identifier), getName(registryEntry), entity.getName() }), false);
/* 315 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifierRemove(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, Identifier id) throws CommandSyntaxException {
/* 320 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(target, attribute);
/* 321 */     if (entityAttributeInstance.removeModifier(id)) {
/* 322 */       source.sendFeedback(() -> Text.translatable("commands.attribute.modifier.remove.success", new Object[] { Text.of(identifier), getName(registryEntry), entity.getName() }), false);
/* 323 */       return 1;
/*     */     } 
/* 325 */     throw NO_MODIFIER_EXCEPTION.create(target.getName(), getName(attribute), id);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Text getName(RegistryEntry<EntityAttribute> attribute) {
/* 330 */     return (Text)Text.translatable(((EntityAttribute)attribute.value()).getTranslationKey());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\AttributeCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */