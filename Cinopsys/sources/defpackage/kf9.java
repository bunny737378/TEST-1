package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kf9 {
    public final double a;
    public final int b;
    public final tdb c;
    public final s25 d;

    public kf9(double d, int i, tdb tdbVar, s25 s25Var) {
        this.a = d;
        this.b = i;
        this.c = tdbVar;
        this.d = s25Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf9)) {
            return false;
        }
        kf9 kf9Var = (kf9) obj;
        return Double.compare(this.a, kf9Var.a) == 0 && this.b == kf9Var.b && e77.i(this.c, kf9Var.c) && e77.i(this.d, kf9Var.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Double.hashCode(this.a) * 31, 31);
        tdb tdbVar = this.c;
        int iHashCode = (iB + (tdbVar == null ? 0 : tdbVar.hashCode())) * 31;
        s25 s25Var = this.d;
        return iHashCode + (s25Var != null ? s25Var.hashCode() : 0);
    }

    public final String toString() {
        return "MediaRatings(rating=" + this.a + ", votes=" + this.b + ", distribution=" + this.c + ", external=" + this.d + ")";
    }

    public /* synthetic */ kf9(double d, int i) {
        this(d, i, null, null);
    }
}
