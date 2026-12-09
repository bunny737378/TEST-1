package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class om7 implements ab9 {
    public final km7 q;
    public final xdg t;
    public final lm7 u;
    public final a3a v;

    public om7(km7 km7Var, xdg xdgVar) {
        this.q = km7Var;
        this.t = xdgVar;
        this.u = (lm7) km7Var.b.b();
        q47.a();
        this.v = new a3a();
    }

    @Override // defpackage.ab9
    public final xa9 B(int i, int i2, xs xsVar, m0 m0Var, p0 p0Var) {
        return this.t.B(i, i2, xsVar, m0Var, p0Var);
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.t.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.t.N0(f);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.t.T0(j);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.t.W0(j);
    }

    @Override // defpackage.ab9
    public final xa9 X(int i, int i2, Map map, p60 p60Var, gt5 gt5Var) {
        return this.t.X(i, i2, map, p60Var, gt5Var);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.t.Z(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List a(int i) {
        a3a a3aVar = this.v;
        List list = (List) a3aVar.b(i);
        if (list != null) {
            return list;
        }
        lm7 lm7Var = this.u;
        Object objA = lm7Var.a(i);
        List listJ = this.t.J(this.q.a(i, objA, lm7Var.c(i)), objA);
        a3aVar.j(i, listJ);
        return listJ;
    }

    @Override // defpackage.ab9
    public final xa9 a0(int i, int i2, Map map, gt5 gt5Var) {
        return this.t.a0(i, i2, map, gt5Var);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.t.b();
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.t.b0(f);
    }

    @Override // defpackage.w67
    public final eh7 getLayoutDirection() {
        return this.t.getLayoutDirection();
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.t.h0(i);
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.t.k0(f);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.t.r0();
    }

    @Override // defpackage.w67
    public final boolean u0() {
        return this.t.u0();
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return this.t.y(f);
    }

    @Override // defpackage.w04
    public final float y0(float f) {
        return this.t.y0(f);
    }

    @Override // defpackage.w04
    public final long z(long j) {
        return this.t.z(j);
    }
}
