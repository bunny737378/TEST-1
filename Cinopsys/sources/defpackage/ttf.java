package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ttf {
    public static final ac5 a;
    public static final ac5 b;
    public static final ac5 c;
    public static final nfk d;
    public static final nfk e;
    public static final nfk f;
    public static final nfk g;
    public static final nfk h;
    public static final nfk i;

    static {
        b84 b84Var = b84.t;
        a = new ac5(b84Var, 1.0f);
        b84 b84Var2 = b84.q;
        b = new ac5(b84Var2, 1.0f);
        b84 b84Var3 = b84.u;
        c = new ac5(b84Var3, 1.0f);
        pg1 pg1Var = xe8.H;
        byte b2 = 16;
        d = new nfk(b84Var, false, new m0(pg1Var, b2), pg1Var);
        pg1 pg1Var2 = xe8.G;
        e = new nfk(b84Var, false, new m0(pg1Var2, b2), pg1Var2);
        qg1 qg1Var = xe8.E;
        byte b3 = 17;
        f = new nfk(b84Var2, false, new m0(qg1Var, b3), qg1Var);
        qg1 qg1Var2 = xe8.D;
        g = new nfk(b84Var2, false, new m0(qg1Var2, b3), qg1Var2);
        rg1 rg1Var = xe8.y;
        byte b4 = 18;
        h = new nfk(b84Var3, false, new m0(rg1Var, b4), rg1Var);
        rg1 rg1Var2 = xe8.u;
        i = new nfk(b84Var3, false, new m0(rg1Var2, b4), rg1Var2);
    }

    public static sr9 A(sr9 sr9Var, int i2) {
        nfk nfkVar;
        Object obj = xe8.G;
        pg1 pg1Var = xe8.H;
        pg1 pg1Var2 = (i2 & 1) != 0 ? pg1Var : obj;
        if (pg1Var2.equals(pg1Var)) {
            nfkVar = d;
        } else if (pg1Var2.equals(obj)) {
            nfkVar = e;
        } else {
            nfkVar = new nfk(b84.t, false, new m0(pg1Var2, (byte) 16), pg1Var2);
        }
        return sr9Var.K(nfkVar);
    }

    public static final sr9 a(sr9 sr9Var, float f2, float f3) {
        return sr9Var.K(new jqi(f2, f3));
    }

    public static /* synthetic */ sr9 b(sr9 sr9Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return a(sr9Var, f2, f3);
    }

    public static final sr9 c(sr9 sr9Var, float f2) {
        return sr9Var.K(f2 == 1.0f ? b : new ac5(b84.q, f2));
    }

    public static final sr9 d(sr9 sr9Var, float f2) {
        return sr9Var.K(f2 == 1.0f ? c : new ac5(b84.u, f2));
    }

    public static /* synthetic */ sr9 e(sr9 sr9Var) {
        return d(sr9Var, 1.0f);
    }

    public static final sr9 f(sr9 sr9Var, float f2) {
        return sr9Var.K(f2 == 1.0f ? a : new ac5(b84.t, f2));
    }

    public static /* synthetic */ sr9 g(sr9 sr9Var) {
        return f(sr9Var, 1.0f);
    }

    public static final sr9 h(sr9 sr9Var, float f2) {
        return sr9Var.K(new stf(0.0f, f2, 0.0f, f2, true, 5));
    }

    public static final sr9 i(sr9 sr9Var, float f2, float f3) {
        return sr9Var.K(new stf(0.0f, f2, 0.0f, f3, true, 5));
    }

    public static /* synthetic */ sr9 j(sr9 sr9Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return i(sr9Var, f2, f3);
    }

    public static final sr9 k(sr9 sr9Var, float f2) {
        return sr9Var.K(new stf(0.0f, f2, 0.0f, f2, false, 5));
    }

    public static final sr9 l(sr9 sr9Var, float f2) {
        return sr9Var.K(new stf(f2, f2, f2, f2, false));
    }

    public static final sr9 m(sr9 sr9Var, float f2, float f3) {
        return sr9Var.K(new stf(f2, f3, f2, f3, false));
    }

    public static sr9 n(sr9 sr9Var, float f2, float f3, float f4, float f5, int i2) {
        return sr9Var.K(new stf(f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final sr9 o(sr9 sr9Var, float f2) {
        return sr9Var.K(new stf(f2, 0.0f, f2, 0.0f, false, 10));
    }

    public static final sr9 p(sr9 sr9Var, float f2) {
        return sr9Var.K(new stf(f2, f2, f2, f2, true));
    }

    public static final sr9 q(sr9 sr9Var, float f2, float f3) {
        return sr9Var.K(new stf(f2, f3, f2, f3, true));
    }

    public static final sr9 r(float f2, float f3, float f4, float f5, sr9 sr9Var) {
        return sr9Var.K(new stf(f2, f3, f4, f5, true));
    }

    public static /* synthetic */ sr9 s(sr9 sr9Var, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        if ((i2 & 4) != 0) {
            f4 = Float.NaN;
        }
        if ((i2 & 8) != 0) {
            f5 = Float.NaN;
        }
        return r(f2, f3, f4, f5, sr9Var);
    }

    public static final sr9 t(sr9 sr9Var, float f2) {
        return sr9Var.K(new stf(f2, 0.0f, f2, 0.0f, true, 10));
    }

    public static final sr9 u(sr9 sr9Var, float f2, float f3) {
        return sr9Var.K(new stf(f2, 0.0f, f3, 0.0f, true, 10));
    }

    public static /* synthetic */ sr9 v(sr9 sr9Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return u(sr9Var, f2, f3);
    }

    public static final sr9 w(sr9 sr9Var, qg1 qg1Var, boolean z) {
        nfk nfkVar;
        if (qg1Var.equals(xe8.E) && !z) {
            nfkVar = f;
        } else if (!qg1Var.equals(xe8.D) || z) {
            nfkVar = new nfk(b84.q, z, new m0(qg1Var, (byte) 17), qg1Var);
        } else {
            nfkVar = g;
        }
        return sr9Var.K(nfkVar);
    }

    public static sr9 x(sr9 sr9Var, int i2) {
        return w(sr9Var, xe8.E, false);
    }

    public static final sr9 y(sr9 sr9Var, um umVar, boolean z) {
        nfk nfkVar;
        if (umVar.equals(xe8.y) && !z) {
            nfkVar = h;
        } else if (!umVar.equals(xe8.u) || z) {
            nfkVar = new nfk(b84.u, z, new m0(umVar, (byte) 18), umVar);
        } else {
            nfkVar = i;
        }
        return sr9Var.K(nfkVar);
    }

    public static sr9 z(sr9 sr9Var, int i2) {
        return y(sr9Var, xe8.y, false);
    }
}
