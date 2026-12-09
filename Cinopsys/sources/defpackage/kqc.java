package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kqc {
    public final long a;
    public final long b;

    public kqc(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kqc)) {
            return false;
        }
        kqc kqcVar = (kqc) obj;
        return this.a == kqcVar.a && this.b == kqcVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "RateLimitInfo(totalSeconds=", ", remainingSeconds="), this.b, ")");
    }
}
