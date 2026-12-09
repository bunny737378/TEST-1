package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f0d {
    public g0d a;
    public int b;
    public nu5 c;
    public ut5 d;
    public int e;
    public l3a f;
    public y3a g;

    public f0d(g0d g0dVar) {
        this.a = g0dVar;
    }

    public final boolean a() {
        if (this.a != null) {
            nu5 nu5Var = this.c;
            if (nu5Var != null ? nu5Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        g0d g0dVar = this.a;
        if (g0dVar != null) {
            g0dVar.d(this, null);
        }
    }

    public final u87 c(Object obj) {
        u87 u87VarD;
        g0d g0dVar = this.a;
        return (g0dVar == null || (u87VarD = g0dVar.d(this, obj)) == null) ? u87.q : u87VarD;
    }

    public final void d() {
        g0d g0dVar = this.a;
        if (g0dVar != null) {
            g0dVar.b();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void e(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void f() {
        this.b |= 1;
    }

    public final void g(ut5 ut5Var) {
        this.d = ut5Var;
    }
}
