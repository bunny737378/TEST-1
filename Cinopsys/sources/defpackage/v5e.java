package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v5e {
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

    public v5e(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v5e.class != obj.getClass()) {
            return false;
        }
        v5e v5eVar = (v5e) obj;
        return ili.a(this.c, v5eVar.c) && ili.a(this.b, v5eVar.b) && ili.a(this.a, v5eVar.a) && ili.a(this.f, v5eVar.f) && ili.a(this.e, v5eVar.e) && ili.a(this.d, v5eVar.d) && ili.a(this.i, v5eVar.i) && ili.a(this.h, v5eVar.h) && ili.a(this.g, v5eVar.g) && ili.a(this.l, v5eVar.l) && ili.a(this.k, v5eVar.k) && ili.a(this.j, v5eVar.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.c) * 31, 31, this.b), 31, this.a), 31, this.f), 31, this.e), 31, this.d), 31, this.i), 31, this.h), 31, this.g), 31, this.l), 31, this.k);
    }
}
