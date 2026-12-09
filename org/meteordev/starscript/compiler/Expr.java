package org.meteordev.starscript.compiler;

import java.util.List;

public abstract class Expr {
   private static final Expr[] EMPTY_CHILDREN = new Expr[0];
   public final int start;
   public final int end;
   public Expr parent;
   public final Expr[] children;

   public Expr(int start, int end, Expr[] children) {
      this.start = start;
      this.end = end;
      this.children = children;

      for (Expr child : this.children) {
         child.parent = this;
      }
   }

   public Expr(int start, int end) {
      this(start, end, EMPTY_CHILDREN);
   }

   public abstract void accept(Expr.Visitor var1);

   public java.lang.String getSource(java.lang.String source) {
      return source.substring(this.start, this.end);
   }

   public void replaceChild(Expr toReplace, Expr replacement) {
      for (int i = 0; i < this.children.length; i++) {
         if (this.children[i] == toReplace) {
            this.children[i] = replacement;
            toReplace.parent = null;
            replacement.parent = this;
            break;
         }
      }
   }

   public void replace(Expr replacement) {
      this.parent.replaceChild(this, replacement);
   }

   public static Expr[] access$000() {
      return EMPTY_CHILDREN;
   }

   public static class Binary extends Expr {
      public final Token op;

      public Binary(int start, int end, Expr left, Token op, Expr right) {
         super(start, end, new Expr[]{left, right});
         this.op = op;
      }

      @Override
      public void accept(Expr.Visitor visitor) {
         visitor.visitBinary(this);
      }

      public Expr getLeft() {
         return this.children[0];
      }

      public Expr getRight() {
         return this.children[1];
      }
   }

   public static class Block extends Expr {
      public Block(int start, int end, Expr expr) {
         super(start, end, expr != null ? new Expr[]{expr} : Expr.access$000());
      }
    // removed duplicate method

      public Expr getExpr() {
         return this.children.length == 0 ? null : this.children[0];
      }
   }

   public static class Bool extends Expr {
      public final boolean bool;

      public Bool(int start, int end, boolean bool) {
         super(start, end);
         this.bool = bool;
      }
    // removed duplicate method
   }

   public static class Call extends Expr {
      public Call(int start, int end, Expr callee, List<Expr> args) {
         super(start, end, combine(callee, args));
      }
    // removed duplicate method

      public Expr getCallee() {
         return this.children[0];
      }

      public int getArgCount() {
         return this.children.length - 1;
      }

      public Expr getArg(int i) {
         return this.children[i + 1];
      }

      private static Expr[] combine(Expr callee, List<Expr> args) {
         Expr[] exprs = new Expr[args.size() + 1];
         exprs[0] = callee;

         for (int i = 0; i < args.size(); i++) {
            exprs[i + 1] = args.get(i);
         }

         return exprs;
      }
   }

   public static class Conditional extends Expr {
      public Conditional(int start, int end, Expr condition, Expr trueExpr, Expr falseExpr) {
         super(start, end, new Expr[]{condition, trueExpr, falseExpr});
      }
    // removed duplicate method

      public Expr getCondition() {
         return this.children[0];
      }

      public Expr getTrueExpr() {
         return this.children[1];
      }

      public Expr getFalseExpr() {
         return this.children[2];
      }
   }

   public static class Get extends Expr {
      public final java.lang.String name;

      public Get(int start, int end, Expr object, java.lang.String name) {
         super(start, end, new Expr[]{object});
         this.name = name;
      }
    // removed duplicate method

      public Expr getObject() {
         return this.children[0];
      }
   }

   public static class Group extends Expr {
      public Group(int start, int end, Expr expr) {
         super(start, end, new Expr[]{expr});
      }
    // removed duplicate method
    // removed duplicate method
   }

   public static class Logical extends Expr {
      public final Token op;

      public Logical(int start, int end, Expr left, Token op, Expr right) {
         super(start, end, new Expr[]{left, right});
         this.op = op;
      }
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method
   }

   public static class Null extends Expr {
      public Null(int start, int end) {
         super(start, end);
      }
    // removed duplicate method
   }

   public static class Number extends Expr {
      public final double number;

      public Number(int start, int end, double number) {
         super(start, end);
         this.number = number;
      }
    // removed duplicate method
   }

   public static class Section extends Expr {
      public final int index;

      public Section(int start, int end, int index, Expr expr) {
         super(start, end, new Expr[]{expr});
         this.index = index;
      }
    // removed duplicate method
    // removed duplicate method
   }

   public static class String extends Expr {
      public final java.lang.String string;

      public String(int start, int end, java.lang.String string) {
         super(start, end);
         this.string = string;
      }
    // removed duplicate method
   }

   public static class Unary extends Expr {
      public final Token op;

      public Unary(int start, int end, Token op, Expr right) {
         super(start, end, new Expr[]{right});
         this.op = op;
      }
    // removed duplicate method
    // removed duplicate method
   }

   public static class Variable extends Expr {
      public final java.lang.String name;

      public Variable(int start, int end, java.lang.String name) {
         super(start, end);
         this.name = name;
      }
    // removed duplicate method
   }

   public interface Visitor {
      void visitNull(Expr.Null var1);

      void visitString(Expr.String var1);

      void visitNumber(Expr.Number var1);

      void visitBool(Expr.Bool var1);

      void visitBlock(Expr.Block var1);

      void visitGroup(Expr.Group var1);

      void visitBinary(Expr.Binary var1);

      void visitUnary(Expr.Unary var1);

      void visitVariable(Expr.Variable var1);

      void visitGet(Expr.Get var1);

      void visitCall(Expr.Call var1);

      void visitLogical(Expr.Logical var1);

      void visitConditional(Expr.Conditional var1);

      void visitSection(Expr.Section var1);
   }
}
