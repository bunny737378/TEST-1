package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class utc {
    public final int a;
    public final ti2 b;

    public utc(int i, ti2 ti2Var) {
        this.a = i;
        this.b = ti2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof utc)) {
            return false;
        }
        utc utcVar = (utc) obj;
        return this.a == utcVar.a && e77.i(this.b, utcVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        ti2 ti2Var = this.b;
        return iHashCode + (ti2Var == null ? 0 : ti2Var.hashCode());
    }

    public final String toString() {
        return "RatingPreset(labelRes=" + this.a + ", range=" + this.b + ")";
    }
}
