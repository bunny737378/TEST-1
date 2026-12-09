package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t8g {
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
    public final mx6 k;
    public final long l;
    public final long m;
    public final long n;
    public final boolean o;
    public final long p;
    public final long q;
    public final long r;
    public final long s;
    public final long t;

    public t8g(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, mx6 mx6Var, long j11, long j12, long j13, boolean z) {
        mx6Var.getClass();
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
        this.k = mx6Var;
        this.l = j11;
        this.m = j12;
        this.n = j13;
        this.o = z;
        this.p = rn3.u(wl2.c(0.3f, j5), j13);
        this.q = rn3.u(wl2.c(0.12f, j5), j13);
        this.r = z ? -50436204683853824L : -66866550535094272L;
        this.s = z ? -146810572111872L : -21057640536735744L;
        this.t = wl2.c(0.62f, -72057594037927936L);
    }

    public static t8g a(t8g t8gVar, long j, long j2, v2 v2Var, int i) {
        long j3 = t8gVar.a;
        long j4 = t8gVar.b;
        long j5 = t8gVar.c;
        long j6 = (i & 8) != 0 ? t8gVar.d : j;
        long j7 = t8gVar.e;
        long j8 = j6;
        long j9 = t8gVar.f;
        long j10 = t8gVar.g;
        long j11 = t8gVar.h;
        long j12 = t8gVar.i;
        long j13 = (i & 512) != 0 ? t8gVar.j : j2;
        mx6 mx6Var = (i & 1024) != 0 ? t8gVar.k : v2Var;
        long j14 = j13;
        long j15 = t8gVar.l;
        long j16 = t8gVar.m;
        long j17 = t8gVar.n;
        boolean z = t8gVar.o;
        t8gVar.getClass();
        mx6Var.getClass();
        return new t8g(j3, j4, j5, j8, j7, j9, j10, j11, j12, j14, mx6Var, j15, j16, j17, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t8g)) {
            return false;
        }
        t8g t8gVar = (t8g) obj;
        return ili.a(this.a, t8gVar.a) && ili.a(this.b, t8gVar.b) && ili.a(this.c, t8gVar.c) && ili.a(this.d, t8gVar.d) && ili.a(this.e, t8gVar.e) && ili.a(this.f, t8gVar.f) && ili.a(this.g, t8gVar.g) && ili.a(this.h, t8gVar.h) && ili.a(this.i, t8gVar.i) && ili.a(this.j, t8gVar.j) && e77.i(this.k, t8gVar.k) && ili.a(this.l, t8gVar.l) && ili.a(this.m, t8gVar.m) && ili.a(this.n, t8gVar.n) && this.o == t8gVar.o;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.o) + bjb.d(bjb.d(bjb.d(fk2.d(this.k, bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31), 31, this.l), 31, this.m), 31, this.n);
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
        String strI11 = wl2.i(this.l);
        String strI12 = wl2.i(this.m);
        String strI13 = wl2.i(this.n);
        StringBuilder sbT = tb2.t("StatsPalette(plate=", strI, ", plateHairline=", strI2, ", track=");
        tb2.A(sbT, strI3, ", heat0=", strI4, ", markNeutral=");
        tb2.A(sbT, strI5, ", markNeutralStrong=", strI6, ", tv=");
        tb2.A(sbT, strI7, ", movie=", strI8, ", emphasis=");
        tb2.A(sbT, strI9, ", markAccent=", strI10, ", heat=");
        sbT.append(this.k);
        sbT.append(", accentText=");
        sbT.append(strI11);
        sbT.append(", page=");
        tb2.A(sbT, strI12, ", card=", strI13, ", isDark=");
        return lra.r(sbT, this.o, ")");
    }
}
