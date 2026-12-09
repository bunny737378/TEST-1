package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s22 {
    public final if9 a;
    public final c12 b;

    public s22(if9 if9Var, c12 c12Var) {
        if9Var.getClass();
        this.a = if9Var;
        this.b = c12Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s22)) {
            return false;
        }
        s22 s22Var = (s22) obj;
        return e77.i(this.a, s22Var.a) && this.b == s22Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CastRailEntry(person=" + this.a + ", credit=" + this.b + ")";
    }
}
