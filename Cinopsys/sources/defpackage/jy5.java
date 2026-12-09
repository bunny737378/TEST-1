package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jy5 {
    public final long a;
    public final long b;
    public final long c;
    public final float d;

    public jy5(float f, long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = f;
    }

    public static jy5 a(jy5 jy5Var, long j, long j2, int i) {
        if ((i & 2) != 0) {
            j2 = jy5Var.b;
        }
        long j3 = jy5Var.c;
        return new jy5(jy5Var.d, j, j2, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jy5)) {
            return false;
        }
        jy5 jy5Var = (jy5) obj;
        return ysf.a(this.a, jy5Var.a) && rma.c(this.b, jy5Var.b) && ysf.a(this.c, jy5Var.c) && Float.compare(this.d, jy5Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strE = ysf.e(this.a);
        String strK = rma.k(this.b);
        String strE2 = ysf.e(this.c);
        StringBuilder sbT = tb2.t("GlassCoordinates(sampleSize=", strE, ", materialOrigin=", strK, ", materialSize=");
        sbT.append(strE2);
        sbT.append(", scaleFactor=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
