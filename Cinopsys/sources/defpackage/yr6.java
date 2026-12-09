package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yr6 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public yr6(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final yr6 a(long j, long j2, long j3, long j4) {
        return new yr6(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof yr6)) {
            return false;
        }
        yr6 yr6Var = (yr6) obj;
        return ili.a(this.a, yr6Var.a) && ili.a(this.b, yr6Var.b) && ili.a(this.c, yr6Var.c) && ili.a(this.d, yr6Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
