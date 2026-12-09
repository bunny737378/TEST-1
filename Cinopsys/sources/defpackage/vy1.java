package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vy1 {
    public final long a;
    public final long b;

    public vy1(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy1)) {
            return false;
        }
        vy1 vy1Var = (vy1) obj;
        return this.a == vy1Var.a && this.b == vy1Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "CardBackgrounds(light=", ", dark="), this.b, ")");
    }
}
