package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qr1 {
    public static final s1b a = new s1b(24.0f, 8.0f, 24.0f, 8.0f);
    public static final s1b b = new s1b(16.0f, 8.0f, 24.0f, 8.0f);
    public static final s1b c = new s1b(12.0f, 8.0f, 12.0f, 8.0f);
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;

    static {
        if (!((12.0f >= 0.0f) & (8.0f >= 0.0f) & (16.0f >= 0.0f) & (8.0f >= 0.0f))) {
            h17.a("Padding must be non-negative");
        }
        d = 58.0f;
        e = 56.0f;
        f = 96.0f;
        g = 136.0f;
        h = 18.0f;
        i = 20.0f;
        j = 20.0f;
        k = 24.0f;
        l = 32.0f;
        m = 40.0f;
        n = 8.0f;
        o = 4.0f;
        p = 8.0f;
        q = 12.0f;
        r = 16.0f;
    }

    public static jq1 a(uu5 uu5Var) {
        return e(((pl8) uu5Var.k(sl8.a)).a);
    }

    public static jq1 b(long j2, long j3, long j4, long j5, uu5 uu5Var, int i2) {
        return e(((pl8) uu5Var.k(sl8.a)).a).a(j2, (i2 & 2) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j3, (i2 & 4) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j4, (i2 & 8) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j5);
    }

    public static ur1 c(int i2) {
        return new ur1(0.0f);
    }

    public static s1b d() {
        return b;
    }

    public static jq1 e(cn2 cn2Var) {
        jq1 jq1Var = cn2Var.W;
        if (jq1Var != null) {
            return jq1Var;
        }
        jq1 jq1Var2 = new jq1(dn2.d(cn2Var, 25), dn2.d(cn2Var, 9), wl2.c(0.1f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 18)));
        cn2Var.W = jq1Var2;
        return jq1Var2;
    }

    public static jq1 f(cn2 cn2Var) {
        jq1 jq1Var = cn2Var.X;
        if (jq1Var != null) {
            return jq1Var;
        }
        jq1 jq1Var2 = new jq1(dn2.d(cn2Var, 31), dn2.d(cn2Var, 14), wl2.c(0.12f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
        cn2Var.X = jq1Var2;
        return jq1Var2;
    }

    public static jq1 g(cn2 cn2Var) {
        jq1 jq1Var = cn2Var.Y;
        if (jq1Var != null) {
            return jq1Var;
        }
        jq1 jq1Var2 = new jq1(0L, dn2.d(cn2Var, 18), 0L, wl2.c(0.38f, dn2.d(cn2Var, 18)));
        cn2Var.Y = jq1Var2;
        return jq1Var2;
    }

    public static jq1 h(cn2 cn2Var) {
        jq1 jq1Var = cn2Var.Z;
        if (jq1Var != null) {
            return jq1Var;
        }
        jq1 jq1Var2 = new jq1(0L, dn2.d(cn2Var, 25), 0L, wl2.c(0.38f, dn2.d(cn2Var, 18)));
        cn2Var.Z = jq1Var2;
        return jq1Var2;
    }

    public static float i() {
        return ((Boolean) cpb.a.getValue()).booleanValue() ? 36.0f : 40.0f;
    }

    public static jq1 j(long j2, long j3, long j4, long j5, uu5 uu5Var, int i2) {
        if ((i2 & 1) != 0) {
            j2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        }
        return g(((pl8) uu5Var.k(sl8.a)).a).a(j2, j3, (i2 & 4) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j4, (i2 & 8) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j5);
    }

    public static jq1 k(long j2, long j3, uu5 uu5Var, int i2) {
        ned nedVar = in2.u;
        long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        if ((i2 & 2) != 0) {
            j2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        }
        long j4 = j2;
        long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        if ((i2 & 8) != 0) {
            j3 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        }
        return h(((pl8) uu5Var.k(sl8.a)).a).a(jE, j4, jE2, j3);
    }
}
