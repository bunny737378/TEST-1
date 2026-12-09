package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vu3 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;

    public vu3(int i, int i2, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu3)) {
            return false;
        }
        vu3 vu3Var = (vu3) obj;
        return e77.i(this.a, vu3Var.a) && e77.i(this.b, vu3Var.b) && e77.i(this.c, vu3Var.c) && this.d == vu3Var.d && this.e == vu3Var.e;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Integer.hashCode(this.e) + bjb.b(this.d, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("DayTitlePlays(dayKey=", this.a, ", titleKey=", this.b, ", posterUrl=");
        cg5.w(this.d, this.c, ", plays=", ", minutes=", sbT);
        return bjb.r(sbT, this.e, ")");
    }
}
