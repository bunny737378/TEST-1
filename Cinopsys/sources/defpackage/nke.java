package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nke {
    public final mz1 a;
    public final String b;

    public nke(mz1 mz1Var, String str) {
        mz1Var.getClass();
        str.getClass();
        this.a = mz1Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nke)) {
            return false;
        }
        nke nkeVar = (nke) obj;
        return this.a == nkeVar.a && e77.i(this.b, nkeVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RatingBadge(source=" + this.a + ", value=" + this.b + ")";
    }
}
