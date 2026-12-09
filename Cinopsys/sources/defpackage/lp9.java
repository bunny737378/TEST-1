package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lp9 {
    public final String a;
    public final int b;
    public final Double c;
    public final boolean d;

    public lp9(String str, int i, Double d, boolean z) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = d;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lp9)) {
            return false;
        }
        lp9 lp9Var = (lp9) obj;
        return e77.i(this.a, lp9Var.a) && this.b == lp9Var.b && e77.i(this.c, lp9Var.c) && this.d == lp9Var.d;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        Double d = this.c;
        return Boolean.hashCode(this.d) + ((iB + (d == null ? 0 : d.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("MirrorSeasonRow(showBackendId=", this.b, this.a, ", seasonNumber=", ", rating=");
        sbN.append(this.c);
        sbN.append(", ratingConfirmed=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
