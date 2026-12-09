package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lqc implements nqc {
    public final long a;
    public final long b;

    public lqc(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lqc)) {
            return false;
        }
        lqc lqcVar = (lqc) obj;
        return this.a == lqcVar.a && this.b == lqcVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "Limited(totalSeconds=", ", remainingSeconds="), this.b, ")");
    }
}
