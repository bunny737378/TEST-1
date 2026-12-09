package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ere {
    public static final zk4 a = new zk4(new s1e((byte) 19), (byte) 0);

    public static final void a(int i, uu5 uu5Var) {
        uu5Var.k0(1627688453);
        if (uu5Var.Y(i & 1, i != 0)) {
            tn1.a(0, uu5Var, g(uu5Var, b3.h(24.0f, 24.0f, 24.0f, 24.0f, ttf.h(ttf.t(pr9.q, 80.0f), 36.0f))));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 18);
        }
    }

    public static final void b(int i, final int i2, final int i3, uu5 uu5Var, sr9 sr9Var) {
        int i4;
        final int i5;
        final sr9 sr9Var2;
        uu5Var.k0(-1893197636);
        int i6 = i3 & 1;
        byte b = 4;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        }
        int i7 = i4 | 48;
        if (uu5Var.Y(i7 & 1, (i7 & 19) != 18)) {
            sr9 sr9Var3 = i6 != 0 ? pr9.q : sr9Var;
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new rne(b);
                uu5Var.t0(objT);
            }
            gk7.d(sr9Var3, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, (i7 & 14) | 12582912, 0, 878);
            sr9Var2 = sr9Var3;
            i5 = 4;
        } else {
            uu5Var.b0();
            i5 = i;
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(i5, i2, i3, sr9Var2) { // from class: dre
                public final /* synthetic */ sr9 q;
                public final /* synthetic */ byte t;
                public final /* synthetic */ byte u;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.q = sr9Var2;
                    this.u = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    ere.b(this.t, iK, this.u, (uu5) obj, this.q);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-835076550);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            ick.c(a.a(f(uu5Var)), cz2Var, uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i, (byte) 26);
        }
    }

    public static final void d(int i, uu5 uu5Var) {
        uu5Var.k0(-1775619988);
        if (uu5Var.Y(i & 1, i != 0)) {
            tn1.a(0, uu5Var, g(uu5Var, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(ttf.t(pr9.q, 140.0f), 48.0f))));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 17);
        }
    }

    public static final void e(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        int i3;
        uu5Var.k0(382024245);
        byte b = 4;
        int i4 = (uu5Var.g(sr9Var) ? 4 : 2) | i2 | 48;
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new rne((byte) 5);
                uu5Var.t0(objT);
            }
            gk7.d(sr9Var, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, (i4 & 14) | 12582912, 0, 878);
            i3 = 3;
        } else {
            uu5Var.b0();
            i3 = i;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o01(b, i3, i2, sr9Var);
        }
    }

    public static final m07 f(uu5 uu5Var) {
        return s06.f(s06.k0(0, uu5Var, "shimmer"), 0.0f, 1000.0f, ayc.I(ayc.o0(1200, 0, ol4.d, 2), i9d.q, 4), uu5Var, 29112, 0);
    }

    public static final sr9 g(uu5 uu5Var, sr9 sr9Var) {
        sr9Var.getClass();
        long j = ((pl8) uu5Var.k(sl8.a)).a.o;
        boolean zF = uu5Var.f(j);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (zF || objT == jy1Var) {
            objT = bn1.O(new wl2(wl2.c(0.08f, j)), new wl2(wl2.c(0.15f, j)), new wl2(wl2.c(0.08f, j)));
            uu5Var.t0(objT);
        }
        List list = (List) objT;
        Object objF = (d5g) uu5Var.k(a);
        if (objF == null) {
            uu5Var.i0(1630221715);
            objF = f(uu5Var);
        } else {
            uu5Var.i0(1630220816);
        }
        uu5Var.r(false);
        boolean zG = uu5Var.g(objF) | uu5Var.i(list);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == jy1Var) {
            objT2 = new hyd(objF, (Object) list, (byte) 6);
            uu5Var.t0(objT2);
        }
        return bv3.r(sr9Var, (gt5) objT2);
    }
}
