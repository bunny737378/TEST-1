package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g7d {
    public final mx6 a;
    public final mx6 b;
    public final deb c;

    public g7d(mx6 mx6Var, mx6 mx6Var2, deb debVar) {
        mx6Var.getClass();
        mx6Var2.getClass();
        debVar.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = debVar;
    }

    public static g7d a(mx6 mx6Var, mx6 mx6Var2, deb debVar) {
        mx6Var.getClass();
        mx6Var2.getClass();
        debVar.getClass();
        return new g7d(mx6Var, mx6Var2, debVar);
    }

    public static /* synthetic */ g7d b(g7d g7dVar, mx6 mx6Var, mx6 mx6Var2, deb debVar, int i) {
        if ((i & 1) != 0) {
            mx6Var = g7dVar.a;
        }
        if ((i & 2) != 0) {
            mx6Var2 = g7dVar.b;
        }
        if ((i & 4) != 0) {
            debVar = g7dVar.c;
        }
        g7dVar.getClass();
        return a(mx6Var, mx6Var2, debVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7d)) {
            return false;
        }
        g7d g7dVar = (g7d) obj;
        return e77.i(this.a, g7dVar.a) && e77.i(this.b, g7dVar.b) && e77.i(this.c, g7dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fk2.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ReorderProfileSectionsUiState(order=" + this.a + ", visibleOrder=" + this.b + ", disabled=" + this.c + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g7d() {
        dvf dvfVar = dvf.t;
        this(dvfVar, dvfVar, deb.v);
    }
}
