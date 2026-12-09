package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l93 {
    public final mx6 a;
    public final deb b;

    public l93(mx6 mx6Var, deb debVar) {
        mx6Var.getClass();
        debVar.getClass();
        this.a = mx6Var;
        this.b = debVar;
    }

    public static l93 a(l93 l93Var, mx6 mx6Var) {
        deb debVar = l93Var.b;
        l93Var.getClass();
        mx6Var.getClass();
        debVar.getClass();
        return new l93(mx6Var, debVar);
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
        if (!(obj instanceof l93)) {
            return false;
        }
        l93 l93Var = (l93) obj;
        return e77.i(this.a, l93Var.a) && e77.i(this.b, l93Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ContentTypesUiState(orderedTypes=" + this.a + ", enabledTypes=" + this.b + ")";
    }

    public l93() {
        this(dvf.t, deb.v);
    }
}
