package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n6e {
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

    public n6e(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n6e)) {
            return false;
        }
        n6e n6eVar = (n6e) obj;
        return ili.a(this.a, n6eVar.a) && ili.a(this.b, n6eVar.b) && ili.a(this.c, n6eVar.c) && ili.a(this.d, n6eVar.d) && ili.a(this.e, n6eVar.e) && ili.a(this.f, n6eVar.f) && ili.a(this.g, n6eVar.g) && ili.a(this.h, n6eVar.h) && ili.a(this.i, n6eVar.i) && ili.a(this.j, n6eVar.j) && ili.a(this.k, n6eVar.k) && ili.a(this.l, n6eVar.l) && ili.a(this.m, n6eVar.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l);
    }
}
