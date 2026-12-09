package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dg5 {
    public final float a;
    public final float b;
    public final long c;

    public dg5(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final float a(long j) {
        long j2 = this.c;
        return Math.signum(this.a) * this.b * av.b(j2 > 0 ? j / j2 : 1.0f).a;
    }

    public final float b(long j) {
        long j2 = this.c;
        return (((Math.signum(this.a) * av.b(j2 > 0 ? j / j2 : 1.0f).b) * this.b) / j2) * 1000.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg5)) {
            return false;
        }
        dg5 dg5Var = (dg5) obj;
        return Float.compare(this.a, dg5Var.a) == 0 && Float.compare(this.b, dg5Var.b) == 0 && this.c == dg5Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return cg5.q(cg5.t("FlingInfo(initialVelocity=", this.a, ", distance=", this.b, ", duration="), this.c, ")");
    }
}
