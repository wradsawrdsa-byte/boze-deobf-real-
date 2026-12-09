package org.meteordev.starscript.utils;

public class SemanticToken {
   public final SemanticTokenType type;
   public final int start;
   public final int end;

   public SemanticToken(SemanticTokenType type, int start, int end) {
      this.type = type;
      this.start = start;
      this.end = end;
   }
}
