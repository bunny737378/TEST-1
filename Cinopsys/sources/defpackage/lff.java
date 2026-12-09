package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lff {
    public final long a;
    public final long b;

    public lff(long j, long j2) {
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
        if (!(obj instanceof lff)) {
            return false;
        }
        lff lffVar = (lff) obj;
        return this.a == lffVar.a && this.b == lffVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "Ttls(active=", ", ended="), this.b, ")");
    }
}
