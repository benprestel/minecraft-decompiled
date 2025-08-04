/*    */ package net.minecraft.dialog.action;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtString;
/*    */ 
/*    */ public interface DialogAction {
/*    */   public static final Codec<DialogAction> CODEC;
/*    */   
/*    */   MapCodec<? extends DialogAction> getCodec();
/*    */   
/*    */   Optional<ClickEvent> createClickEvent(Map<String, ValueGetter> paramMap);
/*    */   
/*    */   static {
/* 15 */     CODEC = Registries.DIALOG_ACTION_TYPE.getCodec().dispatch(DialogAction::getCodec, codec -> codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public static interface ValueGetter
/*    */   {
/*    */     String get();
/*    */ 
/*    */     
/*    */     NbtElement getAsNbt();
/*    */     
/*    */     static Map<String, String> resolveAll(Map<String, ValueGetter> valueGetters) {
/* 27 */       return Maps.transformValues(valueGetters, ValueGetter::get);
/*    */     }
/*    */     
/*    */     static ValueGetter of(String value) {
/* 31 */       return new ValueGetter(value)
/*    */         {
/*    */           public String get() {
/* 34 */             return this.field_60974;
/*    */           }
/*    */ 
/*    */           
/*    */           public NbtElement getAsNbt() {
/* 39 */             return (NbtElement)NbtString.of(this.field_60974);
/*    */           }
/*    */         };
/*    */     }
/*    */     
/*    */     static ValueGetter of(Supplier<String> valueSupplier) {
/* 45 */       return new ValueGetter(valueSupplier)
/*    */         {
/*    */           public String get() {
/* 48 */             return this.field_60975.get();
/*    */           }
/*    */           
/*    */           public NbtElement getAsNbt()
/*    */           {
/* 53 */             return (NbtElement)NbtString.of(this.field_60975.get()); } }; } } class null implements ValueGetter { null(String string) {} public String get() { return this.field_60974; } public NbtElement getAsNbt() { return (NbtElement)NbtString.of(this.field_60974); } } class null implements ValueGetter { public NbtElement getAsNbt() { return (NbtElement)NbtString.of(this.field_60975.get()); }
/*    */ 
/*    */     
/*    */     null(Supplier supplier) {}
/*    */     
/*    */     public String get() {
/*    */       return this.field_60975.get();
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\action\DialogAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */