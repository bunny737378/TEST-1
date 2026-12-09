package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f4 {
    public final long a;
    public final long b;

    public f4(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) obj;
        return this.a == f4Var.a && this.b == f4Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "AccentArgb(primary=", ", onPrimary="), this.b, ")");
    }
}
