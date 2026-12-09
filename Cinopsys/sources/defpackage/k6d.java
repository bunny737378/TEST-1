package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k6d {
    public final mx6 a;
    public final deb b;
    public final deb c;
    public final wv0 d;

    public k6d(mx6 mx6Var, deb debVar, deb debVar2, wv0 wv0Var) {
        mx6Var.getClass();
        debVar.getClass();
        debVar2.getClass();
        wv0Var.getClass();
        this.a = mx6Var;
        this.b = debVar;
        this.c = debVar2;
        this.d = wv0Var;
    }

    public static k6d a(k6d k6dVar, mx6 mx6Var, deb debVar, deb debVar2, wv0 wv0Var, int i) {
        if ((i & 1) != 0) {
            mx6Var = k6dVar.a;
        }
        if ((i & 2) != 0) {
            debVar = k6dVar.b;
        }
        if ((i & 4) != 0) {
            debVar2 = k6dVar.c;
        }
        if ((i & 8) != 0) {
            wv0Var = k6dVar.d;
        }
        k6dVar.getClass();
        mx6Var.getClass();
        debVar.getClass();
        debVar2.getClass();
        wv0Var.getClass();
        return new k6d(mx6Var, debVar, debVar2, wv0Var);
    }

    public final deb b() {
        return this.b;
    }

    public final mx6 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k6d)) {
            return false;
        }
        k6d k6dVar = (k6d) obj;
        return e77.i(this.a, k6dVar.a) && e77.i(this.b, k6dVar.b) && e77.i(this.c, k6dVar.c) && this.d == k6dVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ee6.f(this.c, ee6.f(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ReorderActionsUiState(order=" + this.a + ", disabled=" + this.b + ", unsupportedActions=" + this.c + ", activeBackend=" + this.d + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k6d() {
        deb debVar = deb.v;
        wv0.Companion.getClass();
        this(dvf.t, debVar, debVar, wv0.q);
    }
}
