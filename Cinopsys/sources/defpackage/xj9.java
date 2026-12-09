package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xj9 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public xj9(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        boolean zA = ili.a(0L, 0L);
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xj9)) {
            return false;
        }
        xj9 xj9Var = (xj9) obj;
        return ili.a(this.a, xj9Var.a) && zA && ili.a(this.b, xj9Var.b) && ili.a(this.c, xj9Var.c) && ili.a(this.d, xj9Var.d) && ili.a(this.e, xj9Var.e) && ili.a(this.f, xj9Var.f) && zA;
    }

    public final int hashCode() {
        return bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 961, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }
}
