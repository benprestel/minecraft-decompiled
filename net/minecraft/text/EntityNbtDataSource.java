/*    */ package net.minecraft.text;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.command.EntitySelector;
/*    */ import net.minecraft.command.EntitySelectorReader;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.predicate.NbtPredicate;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class EntityNbtDataSource extends Record implements NbtDataSource {
/*    */   private final String rawSelector;
/* 20 */   public static final NbtDataSource.Type<EntityNbtDataSource> TYPE = new NbtDataSource.Type<>(CODEC, "entity"); @Nullable private final EntitySelector selector; public static final MapCodec<EntityNbtDataSource> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("entity").forGetter(EntityNbtDataSource::rawSelector)).apply((Applicative)instance, EntityNbtDataSource::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public EntityNbtDataSource(String rawPath) {
/* 25 */     this(rawPath, parseSelector(rawPath));
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static EntitySelector parseSelector(String rawSelector) {
/*    */     try {
/* 31 */       EntitySelectorReader entitySelectorReader = new EntitySelectorReader(new StringReader(rawSelector), true);
/* 32 */       return entitySelectorReader.read();
/* 33 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 34 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<NbtCompound> get(ServerCommandSource source) throws CommandSyntaxException {
/* 40 */     if (this.selector != null) {
/* 41 */       List<? extends Entity> list = this.selector.getEntities(source);
/* 42 */       return list.stream().map(NbtPredicate::entityToNbt);
/*    */     } 
/* 44 */     return Stream.empty();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public NbtDataSource.Type<?> getType() {
/* 50 */     return TYPE;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 54 */     return "entity=" + this.rawSelector;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 58 */     if (this == o) return true;  if (o instanceof EntityNbtDataSource) { EntityNbtDataSource entityNbtDataSource = (EntityNbtDataSource)o; if (this.rawSelector.equals(entityNbtDataSource.rawSelector)); }  return false;
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 62 */     return this.rawSelector.hashCode();
/*    */   }
/*    */   
/*    */   public EntityNbtDataSource(String rawPath, @Nullable EntitySelector entitySelector) {
/*    */     this.rawSelector = rawPath;
/*    */     this.selector = entitySelector;
/*    */   }
/*    */   
/*    */   public String rawSelector() {
/*    */     return this.rawSelector;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public EntitySelector selector() {
/*    */     return this.selector;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\EntityNbtDataSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */