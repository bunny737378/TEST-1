package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dg0 implements gg0 {
    public final dw6 a;
    public final String b;

    public dg0(dw6 dw6Var, String str) {
        this.a = dw6Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg0)) {
            return false;
        }
        dg0 dg0Var = (dg0) obj;
        return this.a == dg0Var.a && e77.i(this.b, dg0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ArtworkCleared(type=" + this.a + ", previousUrl=" + this.b + ")";
    }
}
