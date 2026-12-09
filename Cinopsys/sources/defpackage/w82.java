package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w82 {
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

    public w82(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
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

    public final boolean equals(Object obj) {
        boolean zA = ili.a(0L, 0L);
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w82)) {
            return false;
        }
        w82 w82Var = (w82) obj;
        return ili.a(this.a, w82Var.a) && zA && ili.a(this.j, w82Var.j) && ili.a(this.b, w82Var.b) && zA && ili.a(this.c, w82Var.c) && zA && ili.a(this.d, w82Var.d) && ili.a(this.e, w82Var.e) && ili.a(this.f, w82Var.f) && ili.a(this.g, w82Var.g) && ili.a(this.h, w82Var.h) && ili.a(this.i, w82Var.i);
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 961, 31, this.j), 961, this.b), 961, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }
}
