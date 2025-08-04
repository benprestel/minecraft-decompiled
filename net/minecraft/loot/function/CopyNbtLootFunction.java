/*     */ package net.minecraft.loot.function;
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.command.argument.NbtPathArgumentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.provider.nbt.LootNbtProvider;
/*     */ import net.minecraft.loot.provider.nbt.LootNbtProviderTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ 
/*     */ public class CopyNbtLootFunction extends ConditionalLootFunction {
/*     */   public static final MapCodec<CopyNbtLootFunction> CODEC;
/*     */   private final LootNbtProvider source;
/*     */   private final List<Operation> operations;
/*     */   
/*     */   static {
/*  30 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)LootNbtProviderTypes.CODEC.fieldOf("source").forGetter(()), (App)Operation.CODEC.listOf().fieldOf("ops").forGetter(()))).apply((Applicative)instance, CopyNbtLootFunction::new));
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
/*     */   CopyNbtLootFunction(List<LootCondition> conditions, LootNbtProvider source, List<Operation> operations) {
/*  43 */     super(conditions);
/*  44 */     this.source = source;
/*  45 */     this.operations = List.copyOf(operations);
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<CopyNbtLootFunction> getType() {
/*  50 */     return LootFunctionTypes.COPY_CUSTOM_DATA;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  55 */     return this.source.getRequiredParameters();
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  60 */     NbtElement nbtElement = this.source.getNbt(context);
/*  61 */     if (nbtElement == null) {
/*  62 */       return stack;
/*     */     }
/*  64 */     MutableObject<NbtCompound> mutableObject = new MutableObject();
/*  65 */     Supplier<NbtElement> supplier = () -> {
/*     */         if (mutableObject.getValue() == null) {
/*     */           mutableObject.setValue(((NbtComponent)itemStack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt());
/*     */         }
/*     */         
/*     */         return (NbtElement)mutableObject.getValue();
/*     */       };
/*  72 */     this.operations.forEach(operation -> operation.execute(supplier, nbtElement));
/*  73 */     NbtCompound nbtCompound = (NbtCompound)mutableObject.getValue();
/*  74 */     if (nbtCompound != null) {
/*  75 */       NbtComponent.set(DataComponentTypes.CUSTOM_DATA, stack, nbtCompound);
/*     */     }
/*     */     
/*  78 */     return stack;
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static Builder builder(LootNbtProvider source) {
/*  84 */     return new Builder(source);
/*     */   }
/*     */   
/*     */   public static Builder builder(LootContext.EntityTarget target) {
/*  88 */     return new Builder(ContextLootNbtProvider.fromTarget(target));
/*     */   }
/*     */   
/*     */   public static class Builder extends ConditionalLootFunction.Builder<Builder> {
/*     */     private final LootNbtProvider source;
/*     */     private final List<CopyNbtLootFunction.Operation> operations;
/*     */     
/*     */     Builder(LootNbtProvider source) {
/*  96 */       this.operations = Lists.newArrayList(); this.source = source;
/*     */     }
/*     */     
/*     */     public Builder withOperation(String source, String target, CopyNbtLootFunction.Operator operator) {
/*     */       try {
/* 101 */         this.operations.add(new CopyNbtLootFunction.Operation(NbtPathArgumentType.NbtPath.parse(source), NbtPathArgumentType.NbtPath.parse(target), operator));
/*     */       }
/* 103 */       catch (CommandSyntaxException commandSyntaxException) {
/* 104 */         throw new IllegalArgumentException(commandSyntaxException);
/*     */       } 
/*     */       return this;
/*     */     }
/*     */     public Builder withOperation(String source, String target) {
/* 109 */       return withOperation(source, target, CopyNbtLootFunction.Operator.REPLACE);
/*     */     }
/*     */     
/*     */     protected Builder getThisBuilder() {
/* 113 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public LootFunction build() {
/* 118 */       return new CopyNbtLootFunction(getConditions(), this.source, this.operations);
/*     */     } }
/*     */   private static final class Operation extends Record { private final NbtPathArgumentType.NbtPath parsedSourcePath; private final NbtPathArgumentType.NbtPath parsedTargetPath;
/*     */     private final CopyNbtLootFunction.Operator operator;
/*     */     public static final Codec<Operation> CODEC;
/*     */     
/* 124 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NbtPathArgumentType.NbtPath.CODEC.fieldOf("source").forGetter(Operation::parsedSourcePath), (App)NbtPathArgumentType.NbtPath.CODEC.fieldOf("target").forGetter(Operation::parsedTargetPath), (App)CopyNbtLootFunction.Operator.CODEC.fieldOf("op").forGetter(Operation::operator)).apply((Applicative)instance, Operation::new)); }
/*     */     
/*     */     public CopyNbtLootFunction.Operator operator() {
/*     */       return this.operator;
/*     */     } public NbtPathArgumentType.NbtPath parsedTargetPath() {
/*     */       return this.parsedTargetPath;
/*     */     } public NbtPathArgumentType.NbtPath parsedSourcePath() {
/*     */       return this.parsedSourcePath;
/*     */     }
/*     */     public void execute(Supplier<NbtElement> itemNbtGetter, NbtElement sourceEntityNbt) { try {
/* 134 */         List<NbtElement> list = this.parsedSourcePath.get(sourceEntityNbt);
/* 135 */         if (!list.isEmpty()) {
/* 136 */           this.operator.merge(itemNbtGetter.get(), this.parsedTargetPath, list);
/*     */         }
/* 138 */       } catch (CommandSyntaxException commandSyntaxException) {} } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation; } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/CopyNbtLootFunction$Operation;
/*     */     } Operation(NbtPathArgumentType.NbtPath nbtPath, NbtPathArgumentType.NbtPath nbtPath2, CopyNbtLootFunction.Operator operator) {
/*     */       this.parsedSourcePath = nbtPath;
/*     */       this.parsedTargetPath = nbtPath2;
/*     */       this.operator = operator;
/*     */     } }
/*     */    public enum Operator implements StringIdentifiable {
/*     */     REPLACE("replace") { public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/* 147 */         targetPath.put(itemNbt, (NbtElement)Iterables.getLast(sourceNbts));
/*     */       } }
/*     */     ,
/*     */     APPEND("append")
/*     */     {
/*     */       public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/* 153 */         List<NbtElement> list = targetPath.getOrInit(itemNbt, NbtList::new);
/* 154 */         list.forEach(foundNbt -> {
/*     */               if (foundNbt instanceof NbtList) {
/*     */                 list.forEach(());
/*     */               }
/*     */             });
/*     */       }
/*     */     },
/*     */     MERGE("merge")
/*     */     {
/*     */       public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/* 164 */         List<NbtElement> list = targetPath.getOrInit(itemNbt, NbtCompound::new);
/* 165 */         list.forEach(foundNbt -> {
/*     */               if (foundNbt instanceof NbtCompound) {
/*     */                 list.forEach(());
/*     */               }
/*     */             });
/*     */       }
/*     */     };
/*     */ 
/*     */     
/*     */     public static final Codec<Operator> CODEC = (Codec<Operator>)StringIdentifiable.createCodec(Operator::values);
/*     */     
/*     */     private final String name;
/*     */ 
/*     */     
/*     */     public abstract void merge(NbtElement param1NbtElement, NbtPathArgumentType.NbtPath param1NbtPath, List<NbtElement> param1List) throws CommandSyntaxException;
/*     */ 
/*     */     
/*     */     Operator(String name) {
/* 183 */       this.name = name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 188 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/*     */       targetPath.put(itemNbt, (NbtElement)Iterables.getLast(sourceNbts));
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/*     */       List<NbtElement> list = targetPath.getOrInit(itemNbt, NbtList::new);
/*     */       list.forEach(foundNbt -> {
/*     */             if (foundNbt instanceof NbtList)
/*     */               list.forEach(()); 
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public void merge(NbtElement itemNbt, NbtPathArgumentType.NbtPath targetPath, List<NbtElement> sourceNbts) throws CommandSyntaxException {
/*     */       List<NbtElement> list = targetPath.getOrInit(itemNbt, NbtCompound::new);
/*     */       list.forEach(foundNbt -> {
/*     */             if (foundNbt instanceof NbtCompound)
/*     */               list.forEach(()); 
/*     */           });
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyNbtLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */