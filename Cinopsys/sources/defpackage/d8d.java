package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d8d {
    public final mx6 a;
    public final mx6 b;
    public final deb c;
    public final wv0 d;

    public d8d(mx6 mx6Var, mx6 mx6Var2, deb debVar, wv0 wv0Var) {
        mx6Var.getClass();
        mx6Var2.getClass();
        wv0Var.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = debVar;
        this.d = wv0Var;
    }

    public static d8d a(d8d d8dVar, mx6 mx6Var, mx6 mx6Var2, deb debVar, int i) {
        if ((i & 1) != 0) {
            mx6Var = d8dVar.a;
        }
        if ((i & 2) != 0) {
            mx6Var2 = d8dVar.b;
        }
        if ((i & 4) != 0) {
            debVar = d8dVar.c;
        }
        wv0 wv0Var = d8dVar.d;
        d8dVar.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        debVar.getClass();
        wv0Var.getClass();
        return new d8d(mx6Var, mx6Var2, debVar, wv0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8d)) {
            return false;
        }
        d8d d8dVar = (d8d) obj;
        return e77.i(this.a, d8dVar.a) && e77.i(this.b, d8dVar.b) && this.c.equals(d8dVar.c) && this.d == d8dVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ee6.f(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ReorderRatingSourcesUiState(order=" + this.a + ", visibleOrder=" + this.b + ", disabled=" + this.c + ", activeBackend=" + this.d + ")";
    }
}
