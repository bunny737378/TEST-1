package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a76 {
    public final long a;
    public final long b;

    public a76(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a76)) {
            return false;
        }
        a76 a76Var = (a76) obj;
        return this.a == a76Var.a && this.b == a76Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "RateLimitInfo(retryAfterSeconds=", ", retryAfterMs="), this.b, ")");
    }
}
