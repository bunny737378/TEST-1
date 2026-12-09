package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ej0 implements hj0 {
    public final h3b a;
    public final by4 b;

    public ej0(h3b h3bVar, by4 by4Var) {
        this.a = h3bVar;
        this.b = by4Var;
    }

    @Override // defpackage.hj0
    public final h3b a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej0)) {
            return false;
        }
        ej0 ej0Var = (ej0) obj;
        return e77.i(this.a, ej0Var.a) && this.b.equals(ej0Var.b);
    }

    public final int hashCode() {
        h3b h3bVar = this.a;
        return this.b.hashCode() + ((h3bVar == null ? 0 : h3bVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ")";
    }
}
