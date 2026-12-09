package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mxj {
    public final int a;
    public final int b;
    public final long c;

    public mxj(int i, int i2, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mxj)) {
            return false;
        }
        mxj mxjVar = (mxj) obj;
        return this.a == mxjVar.a && this.b == mxjVar.b && this.c == mxjVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return cg5.q(cg5.s(this.a, this.b, "WetrakrQuotaSnapshot(remaining=", ", limit=", ", resetEpochSeconds="), this.c, ")");
    }
}
