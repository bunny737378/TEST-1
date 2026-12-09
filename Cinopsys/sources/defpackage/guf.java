package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class guf {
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

    public guf(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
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
    }

    public final long a(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.b : this.d;
        }
        return z2 ? this.g : this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof guf)) {
            return false;
        }
        guf gufVar = (guf) obj;
        return ili.a(this.a, gufVar.a) && ili.a(this.b, gufVar.b) && ili.a(this.c, gufVar.c) && ili.a(this.d, gufVar.d) && ili.a(this.e, gufVar.e) && ili.a(this.f, gufVar.f) && ili.a(this.g, gufVar.g) && ili.a(this.h, gufVar.h) && ili.a(this.i, gufVar.i) && ili.a(this.j, gufVar.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }
}
