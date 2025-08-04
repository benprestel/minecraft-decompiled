/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class ComponentFix
/*    */   extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   public ComponentFix(Schema outputSchema, String name, String componentId) {
/* 19 */     this(outputSchema, name, componentId, componentId);
/*    */   }
/*    */   private final String oldComponentId; private final String newComponentId;
/*    */   public ComponentFix(Schema outputSchema, String name, String oldComponentId, String newComponentId) {
/* 23 */     super(outputSchema, false);
/* 24 */     this.name = name;
/* 25 */     this.oldComponentId = oldComponentId;
/* 26 */     this.newComponentId = newComponentId;
/*    */   }
/*    */ 
/*    */   
/*    */   public final TypeRewriteRule makeRule() {
/* 31 */     Type<?> type = getInputSchema().getType(TypeReferences.DATA_COMPONENTS);
/* 32 */     return fixTypeEverywhereTyped(this.name, type, typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   protected abstract <T> Dynamic<T> fixComponent(Dynamic<T> paramDynamic);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ComponentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */