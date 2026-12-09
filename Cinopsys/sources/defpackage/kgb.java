package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kgb {
    public final v2 a;

    public kgb(v2 v2Var) {
        v2Var.getClass();
        this.a = v2Var;
    }

    public final v2 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kgb) && e77.i(this.a, ((kgb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PersonFilmography(items=" + this.a + ")";
    }

    public kgb() {
        this(dvf.t);
    }
}
