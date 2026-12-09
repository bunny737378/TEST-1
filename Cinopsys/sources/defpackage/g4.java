package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g4 {
    public final long a;
    public final long b;

    public g4(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) obj;
        return ili.a(this.a, g4Var.a) && ili.a(this.b, g4Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return bjb.q("AccentSpec(primary=", wl2.i(this.a), ", onPrimary=", wl2.i(this.b), ")");
    }
}
