package defpackage;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes.dex */
public abstract class v8k {
    public static final zk4 a = new zk4(new wwh((byte) 26), (byte) 0);
    public static final float b = 560.0f;
    public static final float c = 840.0f;
    public static final ih d = new ih(560.0f, false, false);
    public static final zk4 e = new zk4(new wwh((byte) 27), (byte) 1);

    public static final void a(j7a j7aVar, cz2 cz2Var, uu5 uu5Var, int i) {
        j7aVar.getClass();
        uu5Var.k0(1163291215);
        int i2 = (uu5Var.e(j7aVar.ordinal()) ? 4 : 2) | i | (uu5Var.i(cz2Var) ? 32 : 16);
        boolean z = false;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Configuration configuration = (Configuration) uu5Var.k(st.a);
            int i3 = configuration.screenWidthDp;
            int i4 = configuration.screenHeightDp;
            boolean zE = uu5Var.e(i3) | uu5Var.e(i4) | ((i2 & 14) == 4);
            Object objT = uu5Var.T();
            if (zE || objT == a13.a) {
                boolean z2 = (i3 >= 600) && (i4 >= 480);
                if (z2 && j7aVar == j7a.v) {
                    z = true;
                }
                ih ihVar = new ih(z2 ? c : b, z2, z);
                uu5Var.t0(ihVar);
                objT = ihVar;
            }
            ick.c(e.a((ih) objT), cz2Var, uu5Var, 8 | (i2 & 112));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o6h(j7aVar, cz2Var, i);
        }
    }

    public static final int b(float f, float f2, int i) {
        int i2 = (int) (((f + 8.0f) + 0.0f) / ((f2 + 8.0f) + 0.0f));
        return i2 < i ? i : i2;
    }

    public static final float c(uu5 uu5Var) {
        cf4 cf4Var = (cf4) uu5Var.k(a);
        if (cf4Var != null) {
            uu5Var.i0(241521901);
            uu5Var.r(false);
            return cf4Var.q;
        }
        uu5Var.i0(241524257);
        float f = ((Configuration) uu5Var.k(st.a)).screenWidthDp;
        uu5Var.r(false);
        return f;
    }

    public static final int d(uu5 uu5Var) {
        float fC = c(uu5Var);
        boolean zD = uu5Var.d(fC);
        Object objT = uu5Var.T();
        if (zD || objT == a13.a) {
            objT = Integer.valueOf(b(fC, 160.0f, 2));
            uu5Var.t0(objT);
        }
        return ((Number) objT).intValue();
    }

    public static final int e(uu5 uu5Var) {
        float fC = c(uu5Var);
        boolean zD = uu5Var.d(fC);
        Object objT = uu5Var.T();
        if (zD || objT == a13.a) {
            objT = Integer.valueOf(b(fC, 130.0f, 3));
            uu5Var.t0(objT);
        }
        return ((Number) objT).intValue();
    }
}
