package net.minecraft.nbt.visitor;

import net.minecraft.nbt.NbtByte;
import net.minecraft.nbt.NbtByteArray;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtDouble;
import net.minecraft.nbt.NbtEnd;
import net.minecraft.nbt.NbtFloat;
import net.minecraft.nbt.NbtInt;
import net.minecraft.nbt.NbtIntArray;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtLong;
import net.minecraft.nbt.NbtLongArray;
import net.minecraft.nbt.NbtShort;
import net.minecraft.nbt.NbtString;

public interface NbtElementVisitor {
  void visitString(NbtString paramNbtString);
  
  void visitByte(NbtByte paramNbtByte);
  
  void visitShort(NbtShort paramNbtShort);
  
  void visitInt(NbtInt paramNbtInt);
  
  void visitLong(NbtLong paramNbtLong);
  
  void visitFloat(NbtFloat paramNbtFloat);
  
  void visitDouble(NbtDouble paramNbtDouble);
  
  void visitByteArray(NbtByteArray paramNbtByteArray);
  
  void visitIntArray(NbtIntArray paramNbtIntArray);
  
  void visitLongArray(NbtLongArray paramNbtLongArray);
  
  void visitList(NbtList paramNbtList);
  
  void visitCompound(NbtCompound paramNbtCompound);
  
  void visitEnd(NbtEnd paramNbtEnd);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\visitor\NbtElementVisitor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */