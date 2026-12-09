package org.meteordev.starscript.value;

public enum ValueType {
   Null,
   Boolean,
   Number,
   String,
   Function,
   Map,
   Object;

   private static ValueType[] $values() {
      return new ValueType[]{Null, Boolean, Number, String, Function, Map, Object};
   }
}
