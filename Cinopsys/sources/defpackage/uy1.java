package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uy1 {
    public final long a;
    public final long b;
    public final boolean c;

    public uy1(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uy1)) {
            return false;
        }
        uy1 uy1Var = (uy1) obj;
        return this.a == uy1Var.a && this.b == uy1Var.b && this.c == uy1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbU = bjb.u(this.a, "CardAccent(light=", ", dark=");
        sbU.append(this.b);
        sbU.append(", picked=");
        sbU.append(this.c);
        sbU.append(")");
        return sbU.toString();
    }
}
