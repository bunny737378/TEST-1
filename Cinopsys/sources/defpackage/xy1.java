package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xy1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public xy1(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xy1)) {
            return false;
        }
        xy1 xy1Var = (xy1) obj;
        return ili.a(this.a, xy1Var.a) && ili.a(this.b, xy1Var.b) && ili.a(this.c, xy1Var.c) && ili.a(this.d, xy1Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
