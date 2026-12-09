package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ry4 extends cs4 {
    public final long D;

    public ry4(long j) {
        this.D = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ry4) && this.D == ((ry4) obj).D;
    }

    public final int hashCode() {
        return Long.hashCode(this.D);
    }

    public final long o0() {
        return this.D;
    }

    public final String toString() {
        return bjb.k(this.D, "RateLimited(retryAfterSeconds=", ")");
    }
}
