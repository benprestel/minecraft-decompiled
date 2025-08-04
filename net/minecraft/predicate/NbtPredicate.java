/*    */ package net.minecraft.predicate;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.NbtComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ import net.minecraft.nbt.StringNbtReader;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.storage.NbtWriteView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public final class NbtPredicate extends Record {
/*    */   private final NbtCompound nbt;
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   public static final Codec<NbtPredicate> CODEC = StringNbtReader.NBT_COMPOUND_CODEC.xmap(NbtPredicate::new, NbtPredicate::nbt);
/*    */   
/*    */   public boolean test(ComponentsAccess components) {
/* 30 */     NbtComponent nbtComponent = (NbtComponent)components.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
/* 31 */     return nbtComponent.matches(this.nbt);
/*    */   } public static final PacketCodec<ByteBuf, NbtPredicate> PACKET_CODEC = PacketCodecs.NBT_COMPOUND.xmap(NbtPredicate::new, NbtPredicate::nbt); public static final String SELECTED_ITEM_KEY = "SelectedItem"; public NbtPredicate(NbtCompound nbt) {
/*    */     this.nbt = nbt;
/*    */   } public boolean test(Entity entity) {
/* 35 */     return test((NbtElement)entityToNbt(entity));
/*    */   }
/*    */   
/*    */   public boolean test(@Nullable NbtElement element) {
/* 39 */     return (element != null && NbtHelper.matches((NbtElement)this.nbt, element, true));
/*    */   }
/*    */ 
/*    */   
/*    */   public static NbtCompound entityToNbt(Entity entity) {
/* 44 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(entity.getErrorReporterContext(), LOGGER); try {
/* 45 */       NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)entity.getRegistryManager());
/* 46 */       entity.writeData((WriteView)nbtWriteView);
/* 47 */       if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 48 */         ItemStack itemStack = playerEntity.getInventory().getSelectedStack();
/* 49 */         if (!itemStack.isEmpty()) {
/* 50 */           nbtWriteView.put("SelectedItem", ItemStack.CODEC, itemStack);
/*    */         } }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 57 */       NbtCompound nbtCompound = nbtWriteView.getNbt(); logging.close(); return nbtCompound;
/*    */     } catch (Throwable throwable) {
/*    */       try {
/*    */         logging.close();
/*    */       } catch (Throwable throwable1) {
/*    */         throwable.addSuppressed(throwable1);
/*    */       } 
/*    */       throw throwable;
/*    */     } 
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/NbtPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/NbtPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/NbtPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/NbtPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/NbtPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/NbtPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public NbtCompound nbt() {
/*    */     return this.nbt;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\NbtPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */