/*    */ package net.minecraft.command;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.context.ContextChain;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ 
/*    */ public interface Forkable<T> {
/*    */   void execute(T paramT, List<T> paramList, ContextChain<T> paramContextChain, ExecutionFlags paramExecutionFlags, ExecutionControl<T> paramExecutionControl);
/*    */   
/*    */   public static interface RedirectModifier<T>
/*    */     extends com.mojang.brigadier.RedirectModifier<T>, Forkable<T> {
/*    */     default Collection<T> apply(CommandContext<T> context) throws CommandSyntaxException {
/* 15 */       throw new UnsupportedOperationException("This function should not run");
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\Forkable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */