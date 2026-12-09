package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zjg {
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
    public final long l;
    public final long m;
    public final long n;

    public zjg(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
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
        this.l = j12;
        this.m = j13;
        this.n = j14;
    }

    public final boolean equals(Object obj) {
        boolean zA = ili.a(0L, 0L);
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zjg)) {
            return false;
        }
        zjg zjgVar = (zjg) obj;
        return ili.a(this.a, zjgVar.a) && ili.a(this.b, zjgVar.b) && zA && ili.a(this.c, zjgVar.c) && ili.a(this.d, zjgVar.d) && ili.a(this.e, zjgVar.e) && ili.a(this.f, zjgVar.f) && ili.a(this.g, zjgVar.g) && ili.a(this.h, zjgVar.h) && ili.a(this.i, zjgVar.i) && zA && ili.a(this.j, zjgVar.j) && ili.a(this.k, zjgVar.k) && ili.a(this.l, zjgVar.l) && ili.a(this.m, zjgVar.m) && ili.a(this.n, zjgVar.n);
    }

    public final int hashCode() {
        return Long.hashCode(this.n) + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 961, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 961, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
    }
}
