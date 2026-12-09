package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hc2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;

    public hc2(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = z;
        this.m = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hc2)) {
            return false;
        }
        hc2 hc2Var = (hc2) obj;
        return ili.a(this.a, hc2Var.a) && ili.a(this.b, hc2Var.b) && ili.a(this.c, hc2Var.c) && ili.a(this.d, hc2Var.d) && ili.a(this.e, hc2Var.e) && ili.a(this.f, hc2Var.f) && ili.a(this.g, hc2Var.g) && ili.a(this.h, hc2Var.h) && ili.a(this.i, hc2Var.i) && ili.a(this.j, hc2Var.j) && ili.a(this.k, hc2Var.k) && this.l == hc2Var.l && this.m == hc2Var.m;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.m) + tb2.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l);
    }

    public final String toString() {
        String strI = wl2.i(this.a);
        String strI2 = wl2.i(this.b);
        String strI3 = wl2.i(this.c);
        String strI4 = wl2.i(this.d);
        String strI5 = wl2.i(this.e);
        String strI6 = wl2.i(this.f);
        String strI7 = wl2.i(this.g);
        String strI8 = wl2.i(this.h);
        String strI9 = wl2.i(this.i);
        String strI10 = wl2.i(this.j);
        String strI11 = wl2.i(this.k);
        StringBuilder sbT = tb2.t("CinopsysColors(tabSelected=", strI, ", tabUnselected=", strI2, ", pillBackground=");
        tb2.A(sbT, strI3, ", pillSelectedBackground=", strI4, ", pillSelectedText=");
        tb2.A(sbT, strI5, ", textPrimary=", strI6, ", textSecondary=");
        tb2.A(sbT, strI7, ", textMuted=", strI8, ", accentOnSurface=");
        tb2.A(sbT, strI9, ", stateContainer=", strI10, ", onStateContainer=");
        bvc.x(strI11, ", isDark=", ", isAmoled=", sbT, this.l);
        return lra.r(sbT, this.m, ")");
    }

    public /* synthetic */ hc2(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z) {
        this(j, j2, j3, j4, j5, j6, j7, j8, -219507188563968L, j9, j10, z, false);
    }
}
