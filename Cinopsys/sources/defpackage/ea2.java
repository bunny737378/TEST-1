package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ea2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public ea2(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ea2)) {
            return false;
        }
        ea2 ea2Var = (ea2) obj;
        return ili.a(this.a, ea2Var.a) && ili.a(this.b, ea2Var.b) && ili.a(this.c, ea2Var.c) && ili.a(this.d, ea2Var.d) && ili.a(this.e, ea2Var.e) && ili.a(this.f, ea2Var.f) && ili.a(this.g, ea2Var.g) && ili.a(this.h, ea2Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }
}
