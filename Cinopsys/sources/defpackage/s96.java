package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s96 {
    public final ml4 a;
    public final long b;
    public final long c;

    public s96(ml4 ml4Var, long j, long j2) {
        this.a = ml4Var;
        this.b = j;
        this.c = j2;
        dr4.T(0.0f, "startIntensity");
        dr4.T(1.0f, "endIntensity");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s96)) {
            return false;
        }
        s96 s96Var = (s96) obj;
        return this.a.equals(s96Var.a) && rma.c(this.b, s96Var.b) && rma.c(this.c, s96Var.c);
    }

    public final int hashCode() {
        return ((Long.hashCode(this.c) + bjb.d(this.a.hashCode() * 31, 961, this.b)) * 31) + 1065353216;
    }

    public final String toString() {
        String strK = rma.k(this.b);
        String strK2 = rma.k(this.c);
        StringBuilder sb = new StringBuilder("LinearGradient(easing=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(strK);
        sb.append(", startIntensity=0.0, end=");
        return tb2.q(sb, strK2, ", endIntensity=1.0)");
    }
}
