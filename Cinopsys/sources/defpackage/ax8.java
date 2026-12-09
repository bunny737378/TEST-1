package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ax8 {
    public final long a;
    public final long b;

    public ax8(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax8)) {
            return false;
        }
        ax8 ax8Var = (ax8) obj;
        return this.a == ax8Var.a && this.b == ax8Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "Ttls(active=", ", ended="), this.b, ")");
    }
}
