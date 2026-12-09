package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d17 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public d17(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d17)) {
            return false;
        }
        d17 d17Var = (d17) obj;
        return ili.a(this.a, d17Var.a) && ili.a(this.b, d17Var.b) && ili.a(this.c, d17Var.c) && ili.a(this.d, d17Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strI = wl2.i(this.a);
        String strI2 = wl2.i(this.b);
        return cg5.r(tb2.t("Ink(text=", strI, ", secondary=", strI2, ", star="), wl2.i(this.c), ", emptyStar=", wl2.i(this.d), ")");
    }
}
