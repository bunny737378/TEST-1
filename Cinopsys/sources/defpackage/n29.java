package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n29 {
    public final int a;
    public final int b;
    public final long c;

    public n29(int i, int i2, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public static n29 a(n29 n29Var, int i, long j, int i2) {
        int i3 = n29Var.b;
        if ((i2 & 4) != 0) {
            j = n29Var.c;
        }
        n29Var.getClass();
        return new n29(i, i3, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n29)) {
            return false;
        }
        n29 n29Var = (n29) obj;
        return this.a == n29Var.a && this.b == n29Var.b && this.c == n29Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return cg5.q(cg5.s(this.a, this.b, "MdblistQuotaSnapshot(remaining=", ", dailyLimit=", ", resetEpochSeconds="), this.c, ")");
    }
}
