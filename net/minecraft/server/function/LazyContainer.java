/*    */ package net.minecraft.server.function;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LazyContainer
/*    */ {
/*    */   public static final Codec<LazyContainer> CODEC = Identifier.CODEC.xmap(LazyContainer::new, LazyContainer::getId);
/*    */   private final Identifier id;
/*    */   private boolean initialized;
/*    */   private Optional<CommandFunction<ServerCommandSource>> function;
/*    */   
/*    */   public LazyContainer(Identifier id) {
/* 21 */     this.function = Optional.empty(); this.id = id;
/*    */   }
/*    */   
/*    */   public Optional<CommandFunction<ServerCommandSource>> get(CommandFunctionManager commandFunctionManager) {
/* 25 */     if (!this.initialized) {
/* 26 */       this.function = commandFunctionManager.getFunction(this.id);
/* 27 */       this.initialized = true;
/*    */     } 
/*    */     
/* 30 */     return this.function;
/*    */   }
/*    */   
/*    */   public Identifier getId() {
/* 34 */     return this.id;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 38 */     if (o == this) return true;  if (o instanceof LazyContainer) { LazyContainer lazyContainer = (LazyContainer)o; if (getId().equals(lazyContainer.getId())); }  return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\LazyContainer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */