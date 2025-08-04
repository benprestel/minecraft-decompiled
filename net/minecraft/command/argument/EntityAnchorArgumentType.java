/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EntityAnchorArgumentType implements ArgumentType<EntityAnchorArgumentType.EntityAnchor> {
/* 27 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "eyes", "feet" }); private static final DynamicCommandExceptionType INVALID_ANCHOR_EXCEPTION; static { INVALID_ANCHOR_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("argument.anchor.invalid", new Object[] { name })); }
/*    */ 
/*    */   
/*    */   public static EntityAnchor getEntityAnchor(CommandContext<ServerCommandSource> context, String name) {
/* 31 */     return (EntityAnchor)context.getArgument(name, EntityAnchor.class);
/*    */   }
/*    */   
/*    */   public static EntityAnchorArgumentType entityAnchor() {
/* 35 */     return new EntityAnchorArgumentType();
/*    */   }
/*    */   
/*    */   public EntityAnchor parse(StringReader stringReader) throws CommandSyntaxException {
/* 39 */     int i = stringReader.getCursor();
/* 40 */     String string = stringReader.readUnquotedString();
/* 41 */     EntityAnchor entityAnchor = EntityAnchor.fromId(string);
/* 42 */     if (entityAnchor == null) {
/* 43 */       stringReader.setCursor(i);
/* 44 */       throw INVALID_ANCHOR_EXCEPTION.createWithContext(stringReader, string);
/*    */     } 
/* 46 */     return entityAnchor;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 52 */     return CommandSource.suggestMatching(EntityAnchor.ANCHORS.keySet(), builder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 57 */     return EXAMPLES;
/*    */   }
/*    */   public enum EntityAnchor {
/*    */     FEET, EYES; static final Map<String, EntityAnchor> ANCHORS;
/* 61 */     static { FEET = new EntityAnchor("FEET", 0, "feet", (pos, entity) -> pos);
/* 62 */       EYES = new EntityAnchor("EYES", 1, "eyes", (pos, entity) -> new Vec3d(pos.x, pos.y + entity.getStandingEyeHeight(), pos.z)); } private final String id; private final BiFunction<Vec3d, Entity, Vec3d> offset; static { ANCHORS = (Map<String, EntityAnchor>)Util.make(Maps.newHashMap(), map -> {
/*    */             for (EntityAnchor entityAnchor : values()) {
/*    */               map.put(entityAnchor.id, entityAnchor);
/*    */             }
/*    */           }); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     EntityAnchor(String id, BiFunction<Vec3d, Entity, Vec3d> offset) {
/* 75 */       this.id = id;
/* 76 */       this.offset = offset;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public static EntityAnchor fromId(String id) {
/* 81 */       return ANCHORS.get(id);
/*    */     }
/*    */     
/*    */     public Vec3d positionAt(Entity entity) {
/* 85 */       return this.offset.apply(entity.getPos(), entity);
/*    */     }
/*    */     
/*    */     public Vec3d positionAt(ServerCommandSource source) {
/* 89 */       Entity entity = source.getEntity();
/* 90 */       return (entity == null) ? source.getPosition() : this.offset.apply(source.getPosition(), entity);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\EntityAnchorArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */