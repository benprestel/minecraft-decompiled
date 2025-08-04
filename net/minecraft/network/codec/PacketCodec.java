/*     */ package net.minecraft.network.codec;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.mojang.datafixers.util.Function11;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.datafixers.util.Function8;
/*     */ import com.mojang.datafixers.util.Function9;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.function.UnaryOperator;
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
/*     */ public interface PacketCodec<B, V>
/*     */   extends PacketDecoder<B, V>, PacketEncoder<B, V>
/*     */ {
/*     */   static <B, V> PacketCodec<B, V> ofStatic(PacketEncoder<B, V> encoder, PacketDecoder<B, V> decoder) {
/*  61 */     return new PacketCodec<B, V>(decoder, encoder)
/*     */       {
/*     */         public V decode(B object) {
/*  64 */           return this.field_48582.decode(object);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, V object2) {
/*  69 */           this.field_48583.encode(object, object2);
/*     */         }
/*     */       };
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
/*     */   static <B, V> PacketCodec<B, V> of(ValueFirstEncoder<B, V> encoder, PacketDecoder<B, V> decoder) {
/*  83 */     return new PacketCodec<B, V>(decoder, encoder)
/*     */       {
/*     */         public V decode(B object) {
/*  86 */           return this.field_48584.decode(object);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, V object2) {
/*  91 */           this.field_48585.encode(object2, object);
/*     */         }
/*     */       };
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
/*     */   static <B, V> PacketCodec<B, V> unit(V value) {
/* 105 */     return new PacketCodec<B, V>(value)
/*     */       {
/*     */         public V decode(B object) {
/* 108 */           return (V)this.field_48586;
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, V object2) {
/* 113 */           if (!object2.equals(this.field_48586)) {
/* 114 */             throw new IllegalStateException("Can't encode '" + String.valueOf(object2) + "', expected '" + String.valueOf(this.field_48586) + "'");
/*     */           }
/*     */         }
/*     */       };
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
/*     */   default <O> PacketCodec<B, O> collect(ResultFunction<B, V, O> function) {
/* 133 */     return function.apply(this);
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
/*     */   default <O> PacketCodec<B, O> xmap(Function<? super V, ? extends O> to, Function<? super O, ? extends V> from) {
/* 148 */     return new PacketCodec<B, O>(this, to, from)
/*     */       {
/*     */         public O decode(B object) {
/* 151 */           return (O)this.field_48587.apply(this.field_48589.decode(object));
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, O object2) {
/* 156 */           this.field_48589.encode(object, this.field_48588.apply(object2));
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   default <O extends io.netty.buffer.ByteBuf> PacketCodec<O, V> mapBuf(Function<O, ? extends B> function) {
/* 162 */     return new PacketCodec<O, V>(this, function) {
/*     */         public V decode(O byteBuf) {
/* 164 */           B object = this.field_48590.apply(byteBuf);
/* 165 */           return this.field_48591.decode(object);
/*     */         }
/*     */         
/*     */         public void encode(O byteBuf, V object) {
/* 169 */           B object2 = this.field_48590.apply(byteBuf);
/* 170 */           this.field_48591.encode(object2, object);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface ResultFunction<B, S, T>
/*     */   {
/*     */     PacketCodec<B, T> apply(PacketCodec<B, S> param1PacketCodec);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <U> PacketCodec<B, U> dispatch(Function<? super U, ? extends V> type, Function<? super V, ? extends PacketCodec<? super B, ? extends U>> codec) {
/* 191 */     return new PacketCodec<B, U>(this, codec, type)
/*     */       {
/*     */         public U decode(B object) {
/* 194 */           V object2 = this.field_48594.decode(object);
/* 195 */           PacketCodec<? super B, ? extends U> packetCodec = this.field_48592.apply(object2);
/* 196 */           return packetCodec.decode(object);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, U object2) {
/* 201 */           V object3 = this.field_48593.apply(object2);
/* 202 */           PacketCodec<B, U> packetCodec = this.field_48592.apply(object3);
/* 203 */           this.field_48594.encode(object, object3);
/* 204 */           packetCodec.encode(object, object2);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <B, C, T1> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec, Function<C, T1> from, Function<T1, C> to) {
/* 213 */     return new PacketCodec<B, C>(codec, to, from)
/*     */       {
/*     */         public C decode(B object) {
/* 216 */           T1 object2 = this.field_48595.decode(object);
/* 217 */           return this.field_48596.apply(object2);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 222 */           this.field_48595.encode(object, this.field_48597.apply(object2));
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <B, C, T1, T2> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, BiFunction<T1, T2, C> to) {
/* 233 */     return new PacketCodec<B, C>(codec1, codec2, to, from1, from2)
/*     */       {
/*     */         public C decode(B object) {
/* 236 */           T1 object2 = this.field_48598.decode(object);
/* 237 */           T2 object3 = this.field_48599.decode(object);
/* 238 */           return this.field_48600.apply(object2, object3);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 243 */           this.field_48598.encode(object, this.field_48601.apply(object2));
/* 244 */           this.field_48599.encode(object, this.field_48602.apply(object2));
/*     */         }
/*     */       };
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
/*     */   static <B, C, T1, T2, T3> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, Function3<T1, T2, T3, C> to) {
/* 261 */     return new PacketCodec<B, C>(codec1, codec2, codec3, to, from1, from2, from3)
/*     */       {
/*     */         public C decode(B object) {
/* 264 */           T1 object2 = this.field_48603.decode(object);
/* 265 */           T2 object3 = this.field_48604.decode(object);
/* 266 */           T3 object4 = this.field_48605.decode(object);
/* 267 */           return (C)this.field_48606.apply(object2, object3, object4);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 272 */           this.field_48603.encode(object, this.field_48607.apply(object2));
/* 273 */           this.field_48604.encode(object, this.field_48608.apply(object2));
/* 274 */           this.field_48605.encode(object, this.field_48609.apply(object2));
/*     */         }
/*     */       };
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
/*     */   static <B, C, T1, T2, T3, T4> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, PacketCodec<? super B, T4> codec4, Function<C, T4> from4, Function4<T1, T2, T3, T4, C> to) {
/* 293 */     return new PacketCodec<B, C>(codec1, codec2, codec3, codec4, to, from1, from2, from3, from4)
/*     */       {
/*     */         public C decode(B object) {
/* 296 */           T1 object2 = this.field_48991.decode(object);
/* 297 */           T2 object3 = this.field_48992.decode(object);
/* 298 */           T3 object4 = this.field_48993.decode(object);
/* 299 */           T4 object5 = this.field_48994.decode(object);
/* 300 */           return (C)this.field_48995.apply(object2, object3, object4, object5);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 305 */           this.field_48991.encode(object, this.field_48996.apply(object2));
/* 306 */           this.field_48992.encode(object, this.field_48997.apply(object2));
/* 307 */           this.field_48993.encode(object, this.field_48998.apply(object2));
/* 308 */           this.field_48994.encode(object, this.field_48999.apply(object2));
/*     */         }
/*     */       };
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
/*     */   
/*     */   static <B, C, T1, T2, T3, T4, T5> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, PacketCodec<? super B, T4> codec4, Function<C, T4> from4, PacketCodec<? super B, T5> codec5, Function<C, T5> from5, Function5<T1, T2, T3, T4, T5, C> to) {
/* 329 */     return new PacketCodec<B, C>(codec1, codec2, codec3, codec4, codec5, to, from1, from2, from3, from4, from5)
/*     */       {
/*     */         public C decode(B object) {
/* 332 */           T1 object2 = this.field_49000.decode(object);
/* 333 */           T2 object3 = this.field_49001.decode(object);
/* 334 */           T3 object4 = this.field_49002.decode(object);
/* 335 */           T4 object5 = this.field_49003.decode(object);
/* 336 */           T5 object6 = this.field_49004.decode(object);
/* 337 */           return (C)this.field_49005.apply(object2, object3, object4, object5, object6);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 342 */           this.field_49000.encode(object, this.field_49006.apply(object2));
/* 343 */           this.field_49001.encode(object, this.field_49007.apply(object2));
/* 344 */           this.field_49002.encode(object, this.field_49008.apply(object2));
/* 345 */           this.field_49003.encode(object, this.field_49009.apply(object2));
/* 346 */           this.field_49004.encode(object, this.field_49010.apply(object2));
/*     */         }
/*     */       };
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
/*     */ 
/*     */ 
/*     */   
/*     */   static <B, C, T1, T2, T3, T4, T5, T6> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, PacketCodec<? super B, T4> codec4, Function<C, T4> from4, PacketCodec<? super B, T5> codec5, Function<C, T5> from5, PacketCodec<? super B, T6> codec6, Function<C, T6> from6, Function6<T1, T2, T3, T4, T5, T6, C> to) {
/* 369 */     return new PacketCodec<B, C>(codec1, codec2, codec3, codec4, codec5, codec6, to, from1, from2, from3, from4, from5, from6)
/*     */       {
/*     */         public C decode(B object) {
/* 372 */           T1 object2 = this.field_49698.decode(object);
/* 373 */           T2 object3 = this.field_49699.decode(object);
/* 374 */           T3 object4 = this.field_49700.decode(object);
/* 375 */           T4 object5 = this.field_49701.decode(object);
/* 376 */           T5 object6 = this.field_49702.decode(object);
/* 377 */           T6 object7 = this.field_49703.decode(object);
/* 378 */           return (C)this.field_49704.apply(object2, object3, object4, object5, object6, object7);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 383 */           this.field_49698.encode(object, this.field_49705.apply(object2));
/* 384 */           this.field_49699.encode(object, this.field_49706.apply(object2));
/* 385 */           this.field_49700.encode(object, this.field_49707.apply(object2));
/* 386 */           this.field_49701.encode(object, this.field_49708.apply(object2));
/* 387 */           this.field_49702.encode(object, this.field_49709.apply(object2));
/* 388 */           this.field_49703.encode(object, this.field_49710.apply(object2));
/*     */         }
/*     */       };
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <B, C, T1, T2, T3, T4, T5, T6, T7> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, PacketCodec<? super B, T4> codec4, Function<C, T4> from4, PacketCodec<? super B, T5> codec5, Function<C, T5> from5, PacketCodec<? super B, T6> codec6, Function<C, T6> from6, PacketCodec<? super B, T7> codec7, Function<C, T7> from7, Function7<T1, T2, T3, T4, T5, T6, T7, C> to) {
/* 413 */     return new PacketCodec<B, C>(codec1, codec2, codec3, codec4, codec5, codec6, codec7, to, from1, from2, from3, from4, from5, from6, from7)
/*     */       {
/*     */         public C decode(B object) {
/* 416 */           T1 object2 = this.field_54276.decode(object);
/* 417 */           T2 object3 = this.field_54277.decode(object);
/* 418 */           T3 object4 = this.field_54278.decode(object);
/* 419 */           T4 object5 = this.field_54279.decode(object);
/* 420 */           T5 object6 = this.field_54280.decode(object);
/* 421 */           T6 object7 = this.field_54281.decode(object);
/* 422 */           T7 object8 = this.field_54282.decode(object);
/* 423 */           return (C)this.field_54283.apply(object2, object3, object4, object5, object6, object7, object8);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 428 */           this.field_54276.encode(object, this.field_54284.apply(object2));
/* 429 */           this.field_54277.encode(object, this.field_54285.apply(object2));
/* 430 */           this.field_54278.encode(object, this.field_54286.apply(object2));
/* 431 */           this.field_54279.encode(object, this.field_54287.apply(object2));
/* 432 */           this.field_54280.encode(object, this.field_54288.apply(object2));
/* 433 */           this.field_54281.encode(object, this.field_54289.apply(object2));
/* 434 */           this.field_54282.encode(object, this.field_54290.apply(object2));
/*     */         }
/*     */       };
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <B, C, T1, T2, T3, T4, T5, T6, T7, T8> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, PacketCodec<? super B, T4> codec4, Function<C, T4> from4, PacketCodec<? super B, T5> codec5, Function<C, T5> from5, PacketCodec<? super B, T6> codec6, Function<C, T6> from6, PacketCodec<? super B, T7> codec7, Function<C, T7> from7, PacketCodec<? super B, T8> codec8, Function<C, T8> from8, Function8<T1, T2, T3, T4, T5, T6, T7, T8, C> to) {
/* 461 */     return new PacketCodec<B, C>(codec1, codec2, codec3, codec4, codec5, codec6, codec7, codec8, to, from1, from2, from3, from4, from5, from6, from7, from8)
/*     */       {
/*     */         public C decode(B object) {
/* 464 */           T1 object2 = this.field_54929.decode(object);
/* 465 */           T2 object3 = this.field_54930.decode(object);
/* 466 */           T3 object4 = this.field_54931.decode(object);
/* 467 */           T4 object5 = this.field_54932.decode(object);
/* 468 */           T5 object6 = this.field_54933.decode(object);
/* 469 */           T6 object7 = this.field_54934.decode(object);
/* 470 */           T7 object8 = this.field_54935.decode(object);
/* 471 */           T8 object9 = this.field_54936.decode(object);
/* 472 */           return (C)this.field_54937.apply(object2, object3, object4, object5, object6, object7, object8, object9);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 477 */           this.field_54929.encode(object, this.field_54938.apply(object2));
/* 478 */           this.field_54930.encode(object, this.field_54939.apply(object2));
/* 479 */           this.field_54931.encode(object, this.field_54940.apply(object2));
/* 480 */           this.field_54932.encode(object, this.field_54941.apply(object2));
/* 481 */           this.field_54933.encode(object, this.field_54942.apply(object2));
/* 482 */           this.field_54934.encode(object, this.field_54943.apply(object2));
/* 483 */           this.field_54935.encode(object, this.field_54944.apply(object2));
/* 484 */           this.field_54936.encode(object, this.field_54945.apply(object2));
/*     */         }
/*     */       };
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <B, C, T1, T2, T3, T4, T5, T6, T7, T8, T9> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, PacketCodec<? super B, T4> codec4, Function<C, T4> from4, PacketCodec<? super B, T5> codec5, Function<C, T5> from5, PacketCodec<? super B, T6> codec6, Function<C, T6> from6, PacketCodec<? super B, T7> codec7, Function<C, T7> from7, PacketCodec<? super B, T8> codec8, Function<C, T8> from8, PacketCodec<? super B, T9> codec9, Function<C, T9> from9, Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, C> to) {
/* 513 */     return new PacketCodec<B, C>(codec1, codec2, codec3, codec4, codec5, codec6, codec7, codec8, codec9, to, from1, from2, from3, from4, from5, from6, from7, from8, from9)
/*     */       {
/*     */         public C decode(B object) {
/* 516 */           T1 object2 = this.field_56222.decode(object);
/* 517 */           T2 object3 = this.field_56223.decode(object);
/* 518 */           T3 object4 = this.field_56224.decode(object);
/* 519 */           T4 object5 = this.field_56225.decode(object);
/* 520 */           T5 object6 = this.field_56226.decode(object);
/* 521 */           T6 object7 = this.field_56227.decode(object);
/* 522 */           T7 object8 = this.field_56228.decode(object);
/* 523 */           T8 object9 = this.field_56229.decode(object);
/* 524 */           T9 object10 = this.field_56230.decode(object);
/* 525 */           return (C)this.field_56231.apply(object2, object3, object4, object5, object6, object7, object8, object9, object10);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 530 */           this.field_56222.encode(object, this.field_56232.apply(object2));
/* 531 */           this.field_56223.encode(object, this.field_56233.apply(object2));
/* 532 */           this.field_56224.encode(object, this.field_56234.apply(object2));
/* 533 */           this.field_56225.encode(object, this.field_56235.apply(object2));
/* 534 */           this.field_56226.encode(object, this.field_56236.apply(object2));
/* 535 */           this.field_56227.encode(object, this.field_56237.apply(object2));
/* 536 */           this.field_56228.encode(object, this.field_56238.apply(object2));
/* 537 */           this.field_56229.encode(object, this.field_56239.apply(object2));
/* 538 */           this.field_56230.encode(object, this.field_56240.apply(object2));
/*     */         }
/*     */       };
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
/*     */   static <B, C, T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11> PacketCodec<B, C> tuple(PacketCodec<? super B, T1> codec1, Function<C, T1> from1, PacketCodec<? super B, T2> codec2, Function<C, T2> from2, PacketCodec<? super B, T3> codec3, Function<C, T3> from3, PacketCodec<? super B, T4> codec4, Function<C, T4> from4, PacketCodec<? super B, T5> codec5, Function<C, T5> from5, PacketCodec<? super B, T6> codec6, Function<C, T6> from6, PacketCodec<? super B, T7> codec7, Function<C, T7> from7, PacketCodec<? super B, T8> codec8, Function<C, T8> from8, PacketCodec<? super B, T9> codec9, Function<C, T9> from9, PacketCodec<? super B, T10> codec10, Function<C, T10> from10, PacketCodec<? super B, T11> codec11, Function<C, T11> from11, Function11<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, C> to) {
/* 571 */     return new PacketCodec<B, C>(codec1, codec2, codec3, codec4, codec5, codec6, codec7, codec8, codec9, codec10, codec11, to, from1, from2, from3, from4, from5, from6, from7, from8, from9, from10, from11)
/*     */       {
/*     */         public C decode(B object) {
/* 574 */           T1 object2 = this.field_60826.decode(object);
/* 575 */           T2 object3 = this.field_60827.decode(object);
/* 576 */           T3 object4 = this.field_60828.decode(object);
/* 577 */           T4 object5 = this.field_60829.decode(object);
/* 578 */           T5 object6 = this.field_60830.decode(object);
/* 579 */           T6 object7 = this.field_60831.decode(object);
/* 580 */           T7 object8 = this.field_60832.decode(object);
/* 581 */           T8 object9 = this.field_60833.decode(object);
/* 582 */           T9 object10 = this.field_60834.decode(object);
/* 583 */           T10 object11 = this.field_60835.decode(object);
/* 584 */           T11 object12 = this.field_60836.decode(object);
/* 585 */           return (C)this.field_60837.apply(object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, C object2) {
/* 590 */           this.field_60826.encode(object, this.field_60838.apply(object2));
/* 591 */           this.field_60827.encode(object, this.field_60839.apply(object2));
/* 592 */           this.field_60828.encode(object, this.field_60840.apply(object2));
/* 593 */           this.field_60829.encode(object, this.field_60841.apply(object2));
/* 594 */           this.field_60830.encode(object, this.field_60842.apply(object2));
/* 595 */           this.field_60831.encode(object, this.field_60843.apply(object2));
/* 596 */           this.field_60832.encode(object, this.field_60844.apply(object2));
/* 597 */           this.field_60833.encode(object, this.field_60845.apply(object2));
/* 598 */           this.field_60834.encode(object, this.field_60846.apply(object2));
/* 599 */           this.field_60835.encode(object, this.field_60847.apply(object2));
/* 600 */           this.field_60836.encode(object, this.field_60848.apply(object2));
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <B, T> PacketCodec<B, T> recursive(UnaryOperator<PacketCodec<B, T>> codecGetter) {
/* 606 */     return new PacketCodec<B, T>(codecGetter)
/*     */       {
/*     */         private final Supplier<PacketCodec<B, T>> codecSupplier;
/*     */         
/*     */         public T decode(B object) {
/* 611 */           return ((PacketCodec<B, T>)this.codecSupplier.get()).decode(object);
/*     */         }
/*     */ 
/*     */         
/*     */         public void encode(B object, T object2) {
/* 616 */           ((PacketCodec<B, T>)this.codecSupplier.get()).encode(object, object2);
/*     */         }
/*     */       };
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
/*     */   default <S extends B> PacketCodec<S, V> cast() {
/* 631 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\codec\PacketCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */