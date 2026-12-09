package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gq1 implements x30 {
    public static final long e = qt.M(1.0f, 8589934592L);
    public static final gq1 f;
    public final long b;
    public final long c;
    public final long d;

    static {
        long jZ = qt.z(0.25d);
        f = new gq1(jZ, jZ, qt.z(0.25d));
    }

    public gq1(long j, long j2, long j3) {
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.d;
    }

    public final long c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return zb5.a.hashCode() + ((((Long.hashCode(this.d) + bjb.d(bjb.d(dg2.b.hashCode() * 31, 31, this.b), 31, this.c)) * 961) + 2143289344) * 31);
    }

    public final String toString() {
        dg2 dg2Var = dg2.b;
        String strE = e6h.e(this.b);
        String strE2 = e6h.e(this.c);
        String strE3 = e6h.e(this.d);
        StringBuilder sb = new StringBuilder("Bullet(shape=");
        sb.append(dg2Var);
        sb.append(", size=(");
        sb.append(strE);
        sb.append(", ");
        tb2.A(sb, strE2, "), padding=", strE3, ", brush=null, alpha=NaN, drawStyle=");
        sb.append(zb5.a);
        sb.append(")");
        return sb.toString();
    }
}
