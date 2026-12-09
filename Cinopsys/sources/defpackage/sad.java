package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sad {
    public final long a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public sad(float f, float f2, float f3, float f4, long j) {
        this.a = j;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public final jz5 a(jy5 jy5Var) {
        long j = jy5Var.b;
        long j2 = jy5Var.c;
        long jI = rma.i(j, qt.w(j2));
        long jI2 = rma.i(rma.j(jy5Var.d, this.a), j);
        rma rmaVar = new rma(jI2);
        if (((((jI2 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0) {
            rmaVar = null;
        }
        if (rmaVar != null) {
            jI = rmaVar.a;
        }
        long j3 = jI;
        float fQ = s06.Q(ysf.b(j2) * this.b);
        return new jz5(fQ < 0.0f ? 0.0f : fQ, this.c, this.d, this.e, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sad)) {
            return false;
        }
        sad sadVar = (sad) obj;
        return rma.c(this.a, sadVar.a) && Float.compare(this.b, sadVar.b) == 0 && Float.compare(this.c, sadVar.c) == 0 && Float.compare(this.d, sadVar.d) == 0 && Float.compare(this.e, sadVar.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strK = rma.k(this.a);
        StringBuilder sb = new StringBuilder("ResolvedGlassInteraction(position=");
        sb.append(strK);
        sb.append(", radiusFraction=");
        sb.append(this.b);
        sb.append(", lightingIntensity=");
        tb2.z(sb, this.c, ", refractionMultiplier=", this.d, ", whitePointDelta=");
        return bvc.k(sb, this.e, ")");
    }
}
