package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oy3 {
    public static final rnb a = new rnb(30, true);

    public static final void a(f0h f0hVar, pzg pzgVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Context context;
        uu5Var.k0(1904307118);
        int i2 = (uu5Var.g(f0hVar) ? 4 : 2) | i | (uu5Var.i(pzgVar) ? 32 : 16);
        byte b = 27;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                uu5Var.i0(-1009482584);
                context = (Context) uu5Var.k(st.b);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1009433480);
                uu5Var.r(false);
                context = null;
            }
            boolean zI = ((i2 & 112) == 32 || uu5Var.i(pzgVar)) | ((i2 & 14) == 4) | uu5Var.i(context);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new f5(pzgVar, context, f0hVar, b);
                uu5Var.t0(objT);
            }
            uu5Var2 = uu5Var;
            ca3.b(null, null, (gt5) objT, uu5Var2, 0, 3);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(f0hVar, pzgVar, i, b);
        }
    }

    public static final void b(final int i, final int i2, final long j, uu5 uu5Var) {
        final int i3;
        int i4;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5Var.k0(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (uu5Var.e(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.f(j) ? 32 : 16;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) uu5Var.k(st.b);
            boolean zG = uu5Var.g(context) | ((i4 & 14) == 4);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                uu5Var.t0(objT);
            }
            int iIntValue = ((Number) objT).intValue();
            if (iIntValue == -1) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 1;
                ut5Var = new ut5() { // from class: ny3
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        int i5 = i2;
                        long j2 = j;
                        int i6 = i3;
                        uu5 uu5Var2 = (uu5) obj2;
                        ((Integer) obj3).getClass();
                        int i7 = i5 | 1;
                        switch (b2) {
                            case 0:
                                oy3.b(i6, nal.K(i7), j2, uu5Var2);
                                break;
                            default:
                                oy3.b(i6, nal.K(i7), j2, uu5Var2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                h3b h3bVarO = ck7.O(iIntValue, 0, uu5Var);
                boolean z = (i4 & 112) == 32;
                Object objT2 = uu5Var.T();
                if (z || objT2 == obj) {
                    objT2 = j == 16 ? null : new yi1(5, j);
                    uu5Var.t0(objT2);
                }
                tn1.a(0, uu5Var, v7h.k0(ttf.p(pr9.q, ba3.e), h3bVarO, null, s73.b, 0.0f, (dm2) objT2, 22));
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b2 = 0;
            ut5Var = new ut5() { // from class: ny3
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    int i5 = i2;
                    long j2 = j;
                    int i6 = i;
                    uu5 uu5Var2 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    int i7 = i5 | 1;
                    switch (b3) {
                        case 0:
                            oy3.b(i6, nal.K(i7), j2, uu5Var2);
                            break;
                        default:
                            oy3.b(i6, nal.K(i7), j2, uu5Var2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void c(f0h f0hVar, qzg qzgVar, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(f0hVar) : uu5Var.i(f0hVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(qzgVar) : uu5Var.i(qzgVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        boolean z = false;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && uu5Var.g(qzgVar));
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new ri8(new z93(new m12(qzgVar, et5Var, (byte) 13)));
                uu5Var.t0(objT);
            }
            ri8 ri8Var = (ri8) objT;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(f0hVar))) {
                z = true;
            }
            Object objT2 = uu5Var.T();
            if (z || objT2 == jy1Var) {
                objT2 = new qi(f0hVar, (byte) 25);
                uu5Var.t0(objT2);
            }
            ww.a(ri8Var, (et5) objT2, a, ul8.N(1315155414, new bd2((Object) qzgVar, (Object) f0hVar, (byte) 26), uu5Var), uu5Var, 3456, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu(f0hVar, qzgVar, et5Var, i);
        }
    }

    public static final void d(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1392105195);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            o7g.x(sr9Var, d0h.a, cz2Var, uu5Var, (i2 & 14) | 384 | ((i2 << 6) & 7168));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gy(sr9Var, cz2Var, i, b);
        }
    }
}
