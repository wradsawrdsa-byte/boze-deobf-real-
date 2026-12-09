package org.meteordev.starscript.value;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import org.meteordev.starscript.compiler.Parser;
import org.meteordev.starscript.utils.SFunction;
import org.meteordev.starscript.utils.StarscriptError;

public class ValueMap {
   private final Map<String, Supplier<Value>> values = new ConcurrentHashMap<>();

   public ValueMap set(String name, Supplier<Value> supplier) {
      int dotI = name.indexOf(46);
      if (dotI >= 0) {
         String name1 = name.substring(0, dotI);
         String name2 = name.substring(dotI + 1);
         Supplier<Value> valueSupplier = this.getRaw(name1);
         ValueMap map;
         if (valueSupplier == null) {
            map = new ValueMap();
            ValueMap var9 = map;
            this.setRaw(name1, () -> Value.map(var9));
         } else {
            Value value = valueSupplier.get();
            if (value.isMap()) {
               map = value.getMap();
            } else {
               map = new ValueMap();
               ValueMap var10 = map;
               this.setRaw(name1, () -> Value.map(var10));
            }
         }

         map.set(name2, supplier);
      } else {
         this.setRaw(name, supplier);
      }

      return this;
   }

   public ValueMap set(String name, Value value) {
      this.set(name, ValueMap::lambda$set$2);
      return this;
   }

   public ValueMap set(String name, boolean bool) {
      return this.set(name, Value.bool(bool));
   }

   public ValueMap set(String name, double number) {
      return this.set(name, Value.number(number));
   }

   public ValueMap set(String name, String string) {
      return this.set(name, Value.string(string));
   }

   public ValueMap set(String name, SFunction function) {
      return this.set(name, Value.function(function));
   }

   public ValueMap set(String name, ValueMap map) {
      return this.set(name, Value.map(map));
   }

   public ValueMap set(String name, Object object) {
      return this.set(name, Value.object(object));
   }

   public Supplier<Value> get(String name) {
      int dotI = name.indexOf(46);
      if (dotI >= 0) {
         String name1 = name.substring(0, dotI);
         String name2 = name.substring(dotI + 1);
         Supplier<Value> valueSupplier = this.getRaw(name1);
         if (valueSupplier == null) {
            return null;
         }

         Value value = valueSupplier.get();
         return !value.isMap() ? null : value.getMap().get(name2);
      } else {
         return this.getRaw(name);
      }
   }

   public Supplier<Value> getRaw(String name) {
      return this.values.get(name);
   }

   public Supplier<Value> setRaw(String name, Supplier<Value> supplier) {
      if (Parser.KEYWORDS.contains(name)) {
         throw new StarscriptError("Variable name cannot be a keyword.");
      } else {
         return this.values.put(name, supplier);
      }
   }

   public Supplier<Value> removeRaw(String name) {
      return this.values.remove(name);
   }

   public Set<String> keys() {
      return this.values.keySet();
   }

   public void clear() {
      this.values.clear();
   }

   public Supplier<Value> remove(String name) {
      int dotI = name.indexOf(46);
      if (dotI >= 0) {
         String name1 = name.substring(0, dotI);
         String name2 = name.substring(dotI + 1);
         Supplier<Value> valueSupplier = this.getRaw(name1);
         if (valueSupplier == null) {
            return null;
         }

         Value value = valueSupplier.get();
         return !value.isMap() ? this.removeRaw(name1) : value.getMap().remove(name2);
      } else {
         return this.removeRaw(name);
      }
   }
}
