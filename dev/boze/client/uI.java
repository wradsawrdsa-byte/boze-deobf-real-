package dev.boze.client;

import java.util.Optional;
import java.util.Set;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jetbrains.annotations.Nullable;

public class uI implements PackResources {
   private static final long a = 97786075511182L;

   @Nullable
   @Override
   public IoSupplier getRootResource(String[] var1) {
      return null;
   }

   @Nullable
   @Override
   public IoSupplier getResource(PackType var1, Identifier var2) {
      return null;
   }

   @Override
   public void listResources(PackType var1, String var2, String var3, ResourceOutput var4) {
   }

   @Override
   public Set getNamespaces(PackType var1) {
      return null;
   }

   @Nullable
   @Override
   public Object getMetadataSection(MetadataSectionType var1) {
      return null;
   }

   @Override
   public PackLocationInfo location() {
      return null;
   }

   @Override
   public String packId() {
      return "Boze";
   }

   @Override
   public Optional knownPackInfo() {
      return PackResources.super.knownPackInfo();
   }

   @Override
   public void close() {
   }

   static {
      long var3 = a ^ 83690356205829L;
      long var10000 = -7677000539694418067L;
      if (b() != null) {
         Module[] var5 = new Module[1];
         long var10001 = -7502541891206172943L;
         b(var5);
      }
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
