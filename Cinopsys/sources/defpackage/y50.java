package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y50 {
    public final int a;
    public final int b;
    public final boolean c;
    public final long d;

    public y50(int i, int i2, long j, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y50)) {
            return false;
        }
        y50 y50Var = (y50) obj;
        return this.a == y50Var.a && this.b == y50Var.b && this.c == y50Var.c && this.d == y50Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + tb2.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ApiBatchResult(synced=", ", failed=", ", rateLimited=");
        sbS.append(this.c);
        sbS.append(", retryAfterMs=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ y50(int i, int i2) {
        this(i, i2, 0L, false);
    }
}
