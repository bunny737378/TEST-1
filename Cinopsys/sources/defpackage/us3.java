package defpackage;

import android.view.KeyEvent;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class us3 {
    public static final s1b a = leg.M(0.0f, 0.0f, 12.0f, 12.0f, 3);
    public static final s1b b = leg.M(24.0f, 16.0f, 12.0f, 0.0f, 8);
    public static final s1b c = leg.M(24.0f, 0.0f, 12.0f, 12.0f, 2);

    public static final void a(sr9 sr9Var, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cr3 cr3Var, t5h t5hVar, cz2 cz2Var4, uu5 uu5Var, int i) {
        int i2;
        Object obj;
        Object obj2;
        Object obj3;
        uu5Var.k0(-121497197);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            obj = cz2Var2;
            i2 |= uu5Var.i(obj) ? 256 : 128;
        } else {
            obj = cz2Var2;
        }
        if ((i & 3072) == 0) {
            obj2 = cz2Var3;
            i2 |= uu5Var.i(obj2) ? 2048 : 1024;
        } else {
            obj2 = cz2Var3;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(cr3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            obj3 = t5hVar;
            i2 |= uu5Var.g(obj3) ? 131072 : 65536;
        } else {
            obj3 = t5hVar;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.d(120.0f) ? 1048576 : 524288;
        }
        int i3 = i2 | 113246208;
        if ((805306368 & i) == 0) {
            i3 |= uu5Var.i(cz2Var4) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (uu5Var.Y(i4 & 1, (i4 & 306783379) != 306783378)) {
            sr9 sr9VarS = ttf.s(sr9Var, 360.0f, 0.0f, 0.0f, 0.0f, 14);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new as3((byte) 3);
                uu5Var.t0(objT);
            }
            sr9 sr9VarW = v76.w(a8e.b(sr9VarS, false, (gt5) objT), cr3Var.a, qt.e);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            d(cz2Var, cr3Var.b, cr3Var.c, ul8.N(500940066, new kz0(obj, obj2, (Object) cz2Var, (Object) cr3Var, obj3, (byte) 8), uu5Var), uu5Var, (i4 & 112) | 196614 | ((i4 >> 6) & 57344));
            uu5Var.i0(-1081306235);
            uu5Var.r(false);
            cz2Var4.p(uu5Var, Integer.valueOf((i4 >> 27) & 14));
            uu5Var.i0(-1081126683);
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o20(sr9Var, cz2Var, cz2Var2, cz2Var3, cr3Var, t5hVar, cz2Var4, i);
        }
    }

    public static final void b(final vs3 vs3Var, sr9 sr9Var, lr3 lr3Var, final cr3 cr3Var, cz2 cz2Var, cz2 cz2Var2, boolean z, ck5 ck5Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        lr3 lr3Var2;
        cz2 cz2Var3;
        cz2 cz2Var4;
        boolean z2;
        ck5 ck5Var2;
        lr3 lr3Var3;
        cz2 cz2VarN;
        sr9 sr9Var3;
        int i2;
        boolean z3;
        ck5 ck5Var3;
        cz2 cz2Var5;
        cz2 cz2VarN2;
        uu5Var.k0(1105472031);
        byte b2 = 4;
        int i3 = i | (uu5Var.g(vs3Var) ? 4 : 2) | 176 | (uu5Var.g(cr3Var) ? 2048 : 1024) | 14376960;
        final byte b3 = 0;
        final byte b4 = 1;
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            uu5Var.d0();
            int i4 = i & 1;
            jy1 jy1Var = a13.a;
            if (i4 == 0 || uu5Var.D()) {
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    gr3 gr3Var = gr3.a;
                    objT = new lr3();
                    uu5Var.t0(objT);
                }
                lr3Var3 = (lr3) objT;
                int i5 = i3 & (-897);
                cz2VarN = ul8.N(1655706771, new ut5() { // from class: mr3
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b5 = b3;
                        woi woiVar = woi.a;
                        pr9 pr9Var = pr9.q;
                        vs3 vs3Var2 = vs3Var;
                        switch (b5) {
                            case 0:
                                uu5 uu5Var2 = (uu5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var2.b0();
                                } else {
                                    gr3.a.b(vs3Var2.a(), leg.E0(pr9Var, us3.b), cr3Var.b, uu5Var2, 3120);
                                }
                                break;
                            default:
                                uu5 uu5Var3 = (uu5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var3.b0();
                                } else {
                                    sr9 sr9VarE0 = leg.E0(pr9Var, us3.a);
                                    int iA = vs3Var2.a();
                                    boolean zG = uu5Var3.g(vs3Var2);
                                    Object objT2 = uu5Var3.T();
                                    if (zG || objT2 == a13.a) {
                                        objT2 = new ls3(vs3Var2, (byte) 0);
                                        uu5Var3.t0(objT2);
                                    }
                                    us3.f(sr9VarE0, iA, (gt5) objT2, cr3Var, uu5Var3, 6);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var);
                cz2 cz2VarN3 = ul8.N(1439279037, new yd3(vs3Var, lr3Var3, cr3Var, b2), uu5Var);
                Object objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = fk2.g(uu5Var);
                }
                sr9Var3 = pr9.q;
                i2 = i5;
                z3 = true;
                ck5Var3 = (ck5) objT2;
                cz2Var5 = cz2VarN3;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                lr3Var3 = lr3Var;
                cz2VarN = cz2Var;
                cz2Var5 = cz2Var2;
                z3 = z;
                i2 = i3 & (-897);
                ck5Var3 = ck5Var;
            }
            uu5Var.s();
            boolean zG = uu5Var.g(vs3Var.b);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == jy1Var) {
                objT3 = vs3Var.c;
                uu5Var.t0(objT3);
            }
            vv1 vv1Var = (vv1) objT3;
            if (z3) {
                uu5Var.i0(-690563017);
                cz2VarN2 = ul8.N(-1483431603, new ut5() { // from class: mr3
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        pr9 pr9Var = pr9.q;
                        vs3 vs3Var2 = vs3Var;
                        switch (b5) {
                            case 0:
                                uu5 uu5Var2 = (uu5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var2.b0();
                                } else {
                                    gr3.a.b(vs3Var2.a(), leg.E0(pr9Var, us3.b), cr3Var.b, uu5Var2, 3120);
                                }
                                break;
                            default:
                                uu5 uu5Var3 = (uu5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var3.b0();
                                } else {
                                    sr9 sr9VarE0 = leg.E0(pr9Var, us3.a);
                                    int iA = vs3Var2.a();
                                    boolean zG2 = uu5Var3.g(vs3Var2);
                                    Object objT4 = uu5Var3.T();
                                    if (zG2 || objT4 == a13.a) {
                                        objT4 = new ls3(vs3Var2, (byte) 0);
                                        uu5Var3.t0(objT4);
                                    }
                                    us3.f(sr9VarE0, iA, (gt5) objT4, cr3Var, uu5Var3, 6);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-690175393);
                uu5Var.r(false);
                cz2VarN2 = null;
            }
            cz2 cz2Var6 = cz2VarN2;
            ck5 ck5Var4 = ck5Var3;
            cz2 cz2Var7 = cz2VarN;
            cz2 cz2Var8 = cz2Var5;
            sr9 sr9Var4 = sr9Var3;
            a(sr9Var4, cz2Var7, cz2Var8, cz2Var6, cr3Var, wki.a(6, uu5Var), ul8.N(1171988524, new kz0((Object) vs3Var, (Object) vv1Var, (Object) lr3Var3, (Object) cr3Var, (Object) ck5Var4, (byte) 9), uu5Var), uu5Var, 805306806 | ((i2 << 3) & 57344));
            cz2Var3 = cz2Var7;
            cz2Var4 = cz2Var8;
            z2 = z3;
            lr3Var2 = lr3Var3;
            ck5Var2 = ck5Var4;
            sr9Var2 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            lr3Var2 = lr3Var;
            cz2Var3 = cz2Var;
            cz2Var4 = cz2Var2;
            z2 = z;
            ck5Var2 = ck5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zr3(vs3Var, sr9Var2, lr3Var2, cr3Var, cz2Var3, cz2Var4, z2, ck5Var2, i);
        }
    }

    public static final void c(Long l, final long j, gt5 gt5Var, gt5 gt5Var2, final vv1 vv1Var, final u47 u47Var, lr3 lr3Var, final er3 er3Var, final cr3 cr3Var, uu5 uu5Var, int i) {
        boolean z;
        za7 za7Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-434467002);
        int i2 = i | (uu5Var2.g(l) ? 4 : 2) | (uu5Var2.f(j) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128) | (uu5Var2.i(gt5Var2) ? 2048 : 1024) | (uu5Var2.g(vv1Var) ? 16384 : 8192) | (uu5Var2.i(u47Var) ? 131072 : 65536) | (uu5Var2.g(lr3Var) ? 1048576 : 524288) | (uu5Var2.g(er3Var) ? 8388608 : 4194304) | (uu5Var2.g(cr3Var) ? 67108864 : 33554432);
        if (uu5Var2.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            final zv1 zv1VarF = vv1Var.f(j);
            byte b2 = 1;
            int i3 = (((zv1VarF.a - u47Var.q) * 12) + zv1VarF.b) - 1;
            if (i3 < 0) {
                i3 = 0;
            }
            final do7 do7VarA = fo7.a(i3, 2, uu5Var2);
            Integer numValueOf = Integer.valueOf(i3);
            boolean zG = uu5Var2.g(do7VarA) | uu5Var2.e(i3);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new ns3(do7VarA, i3, null, (byte) 0);
                uu5Var2.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var2, numValueOf);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = jn4.B(uu5Var2);
                uu5Var2.t0(objT2);
            }
            final hc3 hc3Var = (hc3) objT2;
            Object[] objArr = new Object[0];
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new k23((byte) 20);
                uu5Var2.t0(objT3);
            }
            final e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT3, uu5Var2, 48);
            final sj5 sj5Var = (sj5) uu5Var2.k(x13.f);
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                ck5 ck5Var = ck5.b;
                objT4 = bk5.a;
                uu5Var2.t0(objT4);
            }
            ((bk5) objT4).getClass();
            ck5 ck5Var2 = new ck5();
            final ck5 ck5Var3 = new ck5();
            final ck5 ck5Var4 = new ck5();
            final ck5 ck5Var5 = new ck5();
            boolean zG2 = uu5Var2.g(u47Var);
            Object objT5 = uu5Var2.T();
            if (zG2 || objT5 == jy1Var) {
                objT5 = Integer.valueOf(((u47Var.t - u47Var.q) + 1) * 12);
                uu5Var2.t0(objT5);
            }
            int iIntValue = ((Number) objT5).intValue();
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarH0 = leg.H0(pr9Var, 12.0f, 0.0f, 2);
            boolean z3 = i3 < iIntValue + (-1);
            boolean z4 = i3 > 0;
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            Locale locale = vv1Var.a;
            lr3Var.getClass();
            boolean z5 = z4;
            String strA = k2g.A(j, "yMMMM", locale, lr3Var.a);
            if (strA == null) {
                strA = "-";
            }
            sr9 sr9VarD = d77.d(pr9Var, ck5Var2);
            boolean zI = uu5Var2.i(hc3Var) | uu5Var2.g(do7VarA);
            Object objT6 = uu5Var2.T();
            if (zI || objT6 == jy1Var) {
                objT6 = new qr3(hc3Var, do7VarA, (byte) 0);
                uu5Var2.t0(objT6);
            }
            et5 et5Var = (et5) objT6;
            boolean zI2 = uu5Var2.i(hc3Var) | uu5Var2.g(do7VarA);
            Object objT7 = uu5Var2.T();
            if (zI2 || objT7 == jy1Var) {
                objT7 = new qr3(hc3Var, do7VarA, b2);
                uu5Var2.t0(objT7);
            }
            et5 et5Var2 = (et5) objT7;
            boolean zG3 = uu5Var2.g(e4aVar);
            Object objT8 = uu5Var2.T();
            if (zG3 || objT8 == jy1Var) {
                objT8 = new kt2(e4aVar, (byte) 13);
                uu5Var2.t0(objT8);
            }
            et5 et5Var3 = (et5) objT8;
            boolean zG4 = uu5Var2.g(ck5Var4) | uu5Var2.i(sj5Var);
            Object objT9 = uu5Var2.T();
            if (zG4 || objT9 == jy1Var) {
                z = false;
                objT9 = new rr3(ck5Var4, sj5Var, (byte) 0);
                uu5Var2.t0(objT9);
            } else {
                z = false;
            }
            j(sr9VarH0, z3, z5, zBooleanValue, strA, sr9VarD, et5Var, et5Var2, et5Var3, (et5) objT9, ck5Var3, cr3Var, uu5Var2, 0);
            wa9 wa9VarC = tn1.c(xe8.u, z);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                za7Var = za7Var2;
                uu5Var2.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            sr9 sr9VarH1 = leg.H0(pr9Var, 12.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            l(cr3Var, vv1Var, uu5Var2, ((i2 >> 24) & 14) | ((i2 >> 9) & 112));
            boolean zG5 = uu5Var2.g(ck5Var2);
            Object objT10 = uu5Var2.T();
            if (zG5 || objT10 == jy1Var) {
                objT10 = new sr3(ck5Var2, (byte) 0);
                uu5Var2.t0(objT10);
            }
            g(do7VarA, l, gt5Var, gt5Var2, vv1Var, u47Var, lr3Var, er3Var, cr3Var, (et5) objT10, sj5Var, uu5Var2, ((i2 << 3) & 112) | (i2 & 896) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2) | (29360128 & i2) | (i2 & 234881024));
            uu5Var2.r(true);
            id5 id5VarI0 = jn4.i0(3, uu5Var2);
            id5 id5VarI1 = jn4.i0(4, uu5Var2);
            id5 id5VarI2 = jn4.i0(3, uu5Var2);
            ul8.d(((Boolean) e4aVar.getValue()).booleanValue(), dtk.h(pr9Var), qr4.d(id5VarI2, 14).a(qr4.e(0.6f, id5VarI0)), qr4.m(id5VarI2, 14).a(qr4.g(id5VarI1, 0.0f, 2)), null, ul8.N(1193716082, new vt5() { // from class: tr3
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var3 = (uu5) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        String strA2 = bv3.A(R.string.m3c_date_picker_year_picker_pane_title, uu5Var3);
                        boolean zG6 = uu5Var3.g(strA2);
                        Object objT11 = uu5Var3.T();
                        jy1 jy1Var2 = a13.a;
                        if (zG6 || objT11 == jy1Var2) {
                            objT11 = new u6(strA2, (byte) 22);
                            uu5Var3.t0(objT11);
                        }
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarB = a8e.b(pr9Var2, false, (gt5) objT11);
                        bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                        int iHashCode4 = Long.hashCode(uu5Var3.U);
                        scb scbVarM4 = uu5Var3.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarB);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(ci7.l0);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(akd.y, uu5Var3, bo2VarA3);
                        tl8.P(akd.x, uu5Var3, scbVarM4);
                        tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode4));
                        tl8.K(uu5Var3);
                        tl8.P(akd.w, uu5Var3, sr9VarF3);
                        sr9 sr9VarH2 = leg.H0(ttf.k(pr9Var2, 335.0f), 12.0f, 0.0f, 2);
                        e4a e4aVar2 = e4aVar;
                        boolean zG7 = uu5Var3.g(e4aVar2);
                        hc3 hc3Var2 = hc3Var;
                        boolean zI3 = zG7 | uu5Var3.i(hc3Var2);
                        do7 do7Var = do7VarA;
                        boolean zG8 = zI3 | uu5Var3.g(do7Var);
                        u47 u47Var2 = u47Var;
                        boolean zI4 = zG8 | uu5Var3.i(u47Var2);
                        zv1 zv1Var = zv1VarF;
                        boolean zI5 = zI4 | uu5Var3.i(zv1Var);
                        Object objT12 = uu5Var3.T();
                        if (zI5 || objT12 == jy1Var2) {
                            p9 p9Var = new p9(hc3Var2, e4aVar2, do7Var, u47Var2, zv1Var, (byte) 6);
                            uu5Var3.t0(p9Var);
                            objT12 = p9Var;
                        }
                        gt5 gt5Var3 = (gt5) objT12;
                        ck5 ck5Var6 = ck5Var3;
                        boolean zG9 = uu5Var3.g(ck5Var6);
                        Object objT13 = uu5Var3.T();
                        if (zG9 || objT13 == jy1Var2) {
                            objT13 = new sr3(ck5Var6, (byte) 1);
                            uu5Var3.t0(objT13);
                        }
                        et5 et5Var4 = (et5) objT13;
                        ck5 ck5Var7 = ck5Var5;
                        boolean zG10 = uu5Var3.g(ck5Var7);
                        sj5 sj5Var2 = sj5Var;
                        boolean zI6 = zG10 | uu5Var3.i(sj5Var2);
                        Object objT14 = uu5Var3.T();
                        if (zI6 || objT14 == jy1Var2) {
                            objT14 = new rr3(ck5Var7, sj5Var2, (byte) 1);
                            uu5Var3.t0(objT14);
                        }
                        et5 et5Var5 = (et5) objT14;
                        long j2 = j;
                        er3 er3Var2 = er3Var;
                        vv1 vv1Var2 = vv1Var;
                        cr3 cr3Var2 = cr3Var;
                        ck5 ck5Var8 = ck5Var4;
                        us3.n(sr9VarH2, j2, gt5Var3, er3Var2, vv1Var2, u47Var2, cr3Var2, ck5Var8, et5Var4, et5Var5, uu5Var3, 0);
                        long j3 = cr3Var2.x;
                        sr9 sr9VarD2 = d77.d(pr9Var2, ck5Var7);
                        boolean zI7 = uu5Var3.i(sj5Var2) | uu5Var3.g(ck5Var8);
                        Object objT15 = uu5Var3.T();
                        if (zI7 || objT15 == jy1Var2) {
                            objT15 = new g6(sj5Var2, ck5Var8, (byte) 19);
                            uu5Var3.t0(objT15);
                        }
                        jz1.l(ihk.j(sr9VarD2, (gt5) objT15).K(kk5.q), 0.0f, j3, uu5Var3, 0, 2);
                        uu5Var3.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, 196656, 16);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ur3(l, j, gt5Var, gt5Var2, vv1Var, u47Var, lr3Var, er3Var, cr3Var, i);
        }
    }

    public static final void d(final cz2 cz2Var, final long j, final long j2, final cz2 cz2Var2, uu5 uu5Var, final int i) {
        int i2;
        long j3;
        uu5Var.k0(2020490761);
        int i3 = i & 6;
        pr9 pr9Var = pr9.q;
        if (i3 == 0) {
            i2 = (uu5Var.g(pr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            j3 = j;
            i2 |= uu5Var.f(j3) ? 256 : 128;
        } else {
            j3 = j;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.f(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.d(120.0f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(cz2Var2) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            sr9 sr9VarK = ttf.f(pr9Var, 1.0f).K(cz2Var != null ? ttf.b(pr9Var, 0.0f, 120.0f, 1) : pr9Var);
            bo2 bo2VarA = zn2.a(jn4.g, xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            if (cz2Var != null) {
                uu5Var.i0(396894187);
                fcb.m(j3, wki.a(9, uu5Var), ul8.N(1344395458, new gm(cz2Var, (byte) 9), uu5Var), uu5Var, ((i2 >> 6) & 14) | 384);
                uu5Var.r(false);
            } else {
                uu5Var.i0(397163267);
                uu5Var.r(false);
            }
            ick.c(lra.j(j2, a73.a), cz2Var2, uu5Var, 8 | ((i2 >> 12) & 112));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: nr3
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    us3.d(cz2Var, j, j2, cz2Var2, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void e(final String str, final sr9 sr9Var, final boolean z, final et5 et5Var, final boolean z2, final boolean z3, final boolean z4, final String str2, final cr3 cr3Var, uu5 uu5Var, final int i) {
        long j;
        int i2;
        d5g d5gVarN;
        uu5Var.k0(-945355136);
        int i3 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.h(z3) ? 131072 : 65536) | (uu5Var.h(z4) ? 1048576 : 524288) | (uu5Var.h(false) ? 8388608 : 4194304) | (uu5Var.g(str2) ? 67108864 : 33554432) | (uu5Var.g(cr3Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, (306783379 & i3) != 306783378)) {
            boolean z5 = (234881024 & i3) == 67108864;
            Object objT = uu5Var.T();
            if (z5 || objT == a13.a) {
                objT = new u6(str2, (byte) 24);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9Var, true, (gt5) objT);
            fje fjeVarB = kje.b(6, uu5Var);
            int i4 = i3 >> 6;
            if (z) {
                j = z3 ? cr3Var.r : cr3Var.s;
            } else {
                j = 0;
            }
            if (z2) {
                uu5Var.i0(-1319881536);
                i2 = i4;
                d5gVarN = lsf.a(j, jn4.i0(3, uu5Var), null, uu5Var, 0, 12);
                uu5Var.r(false);
            } else {
                i2 = i4;
                uu5Var.i0(-1319654864);
                d5gVarN = tl8.N(new wl2(j), uu5Var);
                uu5Var.r(false);
            }
            gjg.b(z, et5Var, sr9VarB, z3, fjeVarB, ((wl2) d5gVarN.getValue()).a, 0L, 0.0f, (!z4 || z) ? null : h8e.c(1.0f, cr3Var.u), null, ul8.N(1126347158, new ut5() { // from class: js3
                /* JADX WARN: Code duplicated, block: B:22:0x0096  */
                /* JADX WARN: Code duplicated, block: B:26:0x009f A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarM = ttf.m(pr9Var, 40.0f, 40.0f);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarM);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, wa9VarC);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        Object objT2 = uu5Var2.T();
                        if (objT2 == a13.a) {
                            objT2 = new as3((byte) 1);
                            uu5Var2.t0(objT2);
                        }
                        sr9 sr9VarA = a8e.a(pr9Var, (gt5) objT2);
                        cr3 cr3Var2 = cr3Var;
                        long j2 = cr3Var2.o;
                        boolean z6 = z;
                        boolean z7 = z3;
                        if (z6) {
                            if (z7) {
                                j2 = cr3Var2.p;
                            } else if (!z7) {
                                j2 = cr3Var2.q;
                            } else if (!z4) {
                                if (z7) {
                                    j2 = cr3Var2.n;
                                }
                            } else if (z7) {
                                j2 = cr3Var2.n;
                            }
                        } else if (!z4 && z7) {
                            j2 = cr3Var2.t;
                        } else if (z7) {
                            j2 = cr3Var2.n;
                        }
                        long j3 = j2;
                        uu5Var2.i0(-969442410);
                        zz zzVarA = lsf.a(j3, jn4.i0(3, uu5Var2), null, uu5Var2, 0, 12);
                        uu5Var2.r(false);
                        r4h.b(str, sr9VarA, ((wl2) zzVarA.getValue()).a, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, null, uu5Var2, 0, 0, 261112);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, i2 & 7294, 1472);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, sr9Var, z, et5Var, z2, z3, z4, str2, cr3Var, i) { // from class: ks3
                public final /* synthetic */ cr3 A;
                public final /* synthetic */ String q;
                public final /* synthetic */ sr9 t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ String z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    us3.e(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(sr9 sr9Var, int i, gt5 gt5Var, cr3 cr3Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1461252485);
        int i3 = (uu5Var.e(i) ? 32 : 16) | i2 | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(cr3Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            ick.c(lra.j(cr3Var.c, a73.a), ul8.N(-1734512197, new d40(i, (Object) gt5Var, (Object) sr9Var, (byte) 9), uu5Var), uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((byte) 8, i, i2, (Object) sr9Var, (Object) gt5Var, (Object) cr3Var);
        }
    }

    public static final void g(final do7 do7Var, final Long l, final gt5 gt5Var, gt5 gt5Var2, final vv1 vv1Var, final u47 u47Var, final lr3 lr3Var, final er3 er3Var, final cr3 cr3Var, final et5 et5Var, final sj5 sj5Var, uu5 uu5Var, int i) {
        Object objE;
        do7 do7Var2 = do7Var;
        uu5Var.k0(-1038629066);
        int i2 = i | (uu5Var.g(do7Var2) ? 4 : 2) | (uu5Var.g(l) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(gt5Var2) ? 2048 : 1024) | (uu5Var.g(vv1Var) ? 16384 : 8192) | (uu5Var.i(u47Var) ? 131072 : 65536) | (uu5Var.g(lr3Var) ? 1048576 : 524288) | (uu5Var.g(er3Var) ? 8388608 : 4194304) | (uu5Var.g(cr3Var) ? 67108864 : 33554432) | (uu5Var.i(et5Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && ((uu5Var.g(sj5Var) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            final dv1 dv1VarH = vv1Var.h();
            boolean zG = uu5Var.g(u47Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objE = vv1Var.e(u47Var.q, 1);
                uu5Var.t0(objE);
            } else {
                objE = objT;
            }
            final zv1 zv1Var = (zv1) objE;
            boolean z = false;
            r4h.a(wki.a(0, uu5Var), ul8.N(-1911156825, new ut5() { // from class: yr3
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    do7 do7Var3;
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objT2 = uu5Var2.T();
                        jy1 jy1Var2 = a13.a;
                        if (objT2 == jy1Var2) {
                            objT2 = new as3((byte) 0);
                            uu5Var2.t0(objT2);
                        }
                        sr9 sr9VarB = a8e.b(pr9.q, false, (gt5) objT2);
                        gr3 gr3Var = gr3.a;
                        ev3 ev3VarI = qgl.I();
                        id5 id5VarI0 = jn4.i0(3, uu5Var2);
                        boolean zG2 = uu5Var2.g(ev3VarI);
                        final do7 do7Var4 = do7Var;
                        boolean zG3 = zG2 | uu5Var2.g(do7Var4);
                        Object objT3 = uu5Var2.T();
                        if (zG3 || objT3 == jy1Var2) {
                            objT3 = new nyf(new fr3(new fr3(do7Var4, (byte) 1), (byte) 0), ev3VarI, id5VarI0);
                            uu5Var2.t0(objT3);
                        }
                        nyf nyfVar = (nyf) objT3;
                        final u47 u47Var2 = u47Var;
                        boolean zI = uu5Var2.i(u47Var2);
                        final vv1 vv1Var2 = vv1Var;
                        boolean zI2 = zI | uu5Var2.i(vv1Var2);
                        final zv1 zv1Var2 = zv1Var;
                        boolean zI3 = zI2 | uu5Var2.i(zv1Var2);
                        final gt5 gt5Var3 = gt5Var;
                        boolean zG4 = zI3 | uu5Var2.g(gt5Var3);
                        final dv1 dv1Var = dv1VarH;
                        boolean zI4 = zG4 | uu5Var2.i(dv1Var);
                        final Long l2 = l;
                        boolean zG5 = zI4 | uu5Var2.g(l2);
                        final lr3 lr3Var2 = lr3Var;
                        boolean zI5 = zG5 | uu5Var2.i(lr3Var2);
                        final er3 er3Var2 = er3Var;
                        boolean zG6 = zI5 | uu5Var2.g(er3Var2);
                        final cr3 cr3Var2 = cr3Var;
                        boolean zG7 = zG6 | uu5Var2.g(cr3Var2) | uu5Var2.g(do7Var4);
                        final sj5 sj5Var2 = sj5Var;
                        boolean zI6 = zG7 | uu5Var2.i(sj5Var2);
                        final et5 et5Var2 = et5Var;
                        boolean zG8 = zI6 | uu5Var2.g(et5Var2);
                        Object objT4 = uu5Var2.T();
                        if (zG8 || objT4 == jy1Var2) {
                            gt5 gt5Var4 = new gt5() { // from class: bs3
                                @Override // defpackage.gt5
                                public final Object j(Object obj3) {
                                    u47 u47Var3 = u47Var2;
                                    int i3 = ((u47Var3.t - u47Var3.q) + 1) * 12;
                                    final vv1 vv1Var3 = vv1Var2;
                                    final zv1 zv1Var3 = zv1Var2;
                                    final gt5 gt5Var5 = gt5Var3;
                                    final dv1 dv1Var2 = dv1Var;
                                    final Long l3 = l2;
                                    final lr3 lr3Var3 = lr3Var2;
                                    final er3 er3Var3 = er3Var2;
                                    final cr3 cr3Var3 = cr3Var2;
                                    final do7 do7Var5 = do7Var4;
                                    final sj5 sj5Var3 = sj5Var2;
                                    final et5 et5Var3 = et5Var2;
                                    mn7.v0((mn7) obj3, i3, null, new cz2(-600599685, true, new wt5() { // from class: ds3
                                        @Override // defpackage.wt5
                                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                            int i4;
                                            rl7 rl7Var = (rl7) obj4;
                                            int iIntValue2 = ((Integer) obj5).intValue();
                                            uu5 uu5Var3 = (uu5) obj6;
                                            int iIntValue3 = ((Integer) obj7).intValue();
                                            if ((iIntValue3 & 6) == 0) {
                                                i4 = (uu5Var3.g(rl7Var) ? 4 : 2) | iIntValue3;
                                            } else {
                                                i4 = iIntValue3;
                                            }
                                            if ((iIntValue3 & 48) == 0) {
                                                i4 |= uu5Var3.e(iIntValue2) ? 32 : 16;
                                            }
                                            if (uu5Var3.Y(i4 & 1, (i4 & 147) != 146)) {
                                                vv1 vv1Var4 = vv1Var3;
                                                zv1 zv1VarK = vv1Var4.k(zv1Var3, iIntValue2);
                                                k4b k4bVar = new k4b(rl7Var.a, null);
                                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                                int iHashCode = Long.hashCode(uu5Var3.U);
                                                scb scbVarM = uu5Var3.m();
                                                sr9 sr9VarF0 = v7h.f0(uu5Var3, k4bVar);
                                                u03.d.getClass();
                                                uu5Var3.m0();
                                                if (uu5Var3.T) {
                                                    uu5Var3.l(ci7.l0);
                                                } else {
                                                    uu5Var3.w0();
                                                }
                                                tl8.P(akd.y, uu5Var3, wa9VarC);
                                                tl8.P(akd.x, uu5Var3, scbVarM);
                                                tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                                                tl8.K(uu5Var3);
                                                tl8.P(akd.w, uu5Var3, sr9VarF0);
                                                us3.i(zv1VarK, gt5Var5, dv1Var2.v, l3, lr3Var3, er3Var3, cr3Var3, vv1Var4.a, do7Var5, sj5Var3, et5Var3, uu5Var3, 221184);
                                                uu5Var3.r(true);
                                            } else {
                                                uu5Var3.b0();
                                            }
                                            return woi.a;
                                        }
                                    }), 6);
                                    return woi.a;
                                }
                            };
                            do7Var3 = do7Var4;
                            uu5Var2.t0(gt5Var4);
                            objT4 = gt5Var4;
                        } else {
                            do7Var3 = do7Var4;
                        }
                        gk7.e(sr9VarB, do7Var3, null, null, null, nyfVar, false, null, (gt5) objT4, uu5Var2, 0);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 48);
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 7168) == 2048);
            if ((57344 & i2) == 16384) {
                z = true;
            }
            boolean zI = z2 | z | uu5Var.i(u47Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                do7Var2 = do7Var;
                objT2 = new kd((Object) do7Var2, (Object) gt5Var2, (Object) vv1Var, (Object) u47Var, (ja3) null, (byte) 11);
                uu5Var.t0(objT2);
            } else {
                do7Var2 = do7Var;
            }
            jn4.h((ut5) objT2, uu5Var, do7Var2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rq3(do7Var2, l, gt5Var, gt5Var2, vv1Var, u47Var, lr3Var, er3Var, cr3Var, et5Var, sj5Var, i);
        }
    }

    public static final void h(et5 et5Var, jw6 jw6Var, String str, sr9 sr9Var, boolean z, uu5 uu5Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        sr9 sr9Var2;
        boolean z3;
        uu5Var.k0(-368059805);
        byte b2 = 4;
        int i5 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.g(jw6Var) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
        } else {
            i3 = i5 | (uu5Var.g(sr9Var) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i4 = i3 | 24576;
            z2 = z;
        } else {
            z2 = z;
            i4 = i3 | (uu5Var.h(z2) ? 16384 : 8192);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            sr9 sr9Var3 = i6 != 0 ? pr9.q : sr9Var;
            boolean z4 = i7 == 0 ? z2 : true;
            hqh.c(a7e.a1(uu5Var), ul8.N(-456272562, new df2(str, b2), uu5Var), hqh.d(0, 7, uu5Var), null, false, ul8.N(-1124908186, new ob(et5Var, sr9Var3, z4, jw6Var, str), uu5Var), uu5Var, 100663344, 248);
            sr9Var2 = sr9Var3;
            z3 = z4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z3 = z2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vr3(et5Var, jw6Var, str, sr9Var2, z3, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x027d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0284  */
    /* JADX WARN: Code duplicated, block: B:114:0x0289  */
    /* JADX WARN: Code duplicated, block: B:115:0x028c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0290  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:120:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:127:0x0301  */
    /* JADX WARN: Code duplicated, block: B:132:0x0313  */
    /* JADX WARN: Code duplicated, block: B:135:0x0324  */
    public static final void i(zv1 zv1Var, gt5 gt5Var, long j, Long l, lr3 lr3Var, er3 er3Var, cr3 cr3Var, Locale locale, do7 do7Var, sj5 sj5Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5 uu5Var3;
        int i2;
        e00 e00Var;
        akd akdVar;
        hc3 hc3Var;
        boolean z;
        int i3;
        jy1 jy1Var;
        int i4;
        e00 e00Var2;
        jy1 jy1Var2;
        boolean z2;
        int i5;
        boolean z3;
        hc3 hc3Var2;
        boolean z4;
        pr9 pr9Var;
        sr9 sr9VarJ;
        boolean z5;
        boolean zF;
        Object objT;
        zv1 zv1Var2 = zv1Var;
        lr3 lr3Var2 = lr3Var;
        uu5 uu5Var4 = uu5Var;
        e00 e00Var3 = akd.w;
        e00 e00Var4 = akd.z;
        e00 e00Var5 = akd.x;
        e00 e00Var6 = akd.y;
        akd akdVar2 = jn4.f;
        uu5Var4.k0(1724672983);
        int i6 = i | (uu5Var4.g(zv1Var2) ? 4 : 2) | (uu5Var4.i(gt5Var) ? 32 : 16) | (uu5Var4.f(j) ? 256 : 128) | (uu5Var4.g(l) ? 2048 : 1024) | (uu5Var4.g(lr3Var2) ? 1048576 : 524288) | (uu5Var4.g(er3Var) ? 8388608 : 4194304) | (uu5Var4.g(cr3Var) ? 67108864 : 33554432) | (uu5Var4.g(locale) ? 536870912 : 268435456);
        if (uu5Var4.Y(i6 & 1, ((i6 & 306783379) == 306783378 && ((((uu5Var4.g(do7Var) ? (char) 4 : (char) 2) | (uu5Var4.g(sj5Var) ? ' ' : (char) 16)) | (uu5Var4.i(et5Var) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
            uu5Var4.i0(-960202325);
            uu5Var4.r(false);
            Object objT2 = uu5Var4.T();
            jy1 jy1Var3 = a13.a;
            if (objT2 == jy1Var3) {
                objT2 = jn4.B(uu5Var4);
                uu5Var4.t0(objT2);
            }
            hc3 hc3Var3 = (hc3) objT2;
            boolean z6 = uu5Var4.k(x13.j) == eh7.t;
            int i7 = zv1Var2.d;
            hc3 hc3Var4 = hc3Var3;
            int i8 = zv1Var2.c;
            er3Var.getClass();
            int i9 = i8 + i7;
            boolean z7 = z6;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarK = ttf.k(pr9Var2, 288.0f).K(pr9Var2);
            int i10 = i9 - 1;
            bo2 bo2VarA = zn2.a(akdVar2, xe8.G, uu5Var4, 6);
            int i11 = i7;
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarK);
            u03.d.getClass();
            uu5Var4.m0();
            jy1 jy1Var4 = jy1Var3;
            boolean z8 = uu5Var4.T;
            za7 za7Var = ci7.l0;
            if (z8) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var6, uu5Var4, bo2VarA);
            tl8.P(e00Var5, uu5Var4, scbVarM);
            tb2.x(iHashCode, uu5Var4, e00Var4, uu5Var4);
            tl8.P(e00Var3, uu5Var4, sr9VarF0);
            uu5Var4.i0(-1663449878);
            int i12 = 0;
            int i13 = 0;
            int i14 = 6;
            while (i13 < i14) {
                sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                int i15 = i12;
                xhd xhdVarA = uhd.a(akdVar2, xe8.E, uu5Var4, 54);
                pr9 pr9Var3 = pr9Var2;
                int iHashCode2 = Long.hashCode(uu5Var4.U);
                scb scbVarM2 = uu5Var4.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarF);
                u03.d.getClass();
                uu5Var4.m0();
                int i16 = i13;
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var6, uu5Var4, xhdVarA);
                tl8.P(e00Var5, uu5Var4, scbVarM2);
                tb2.x(iHashCode2, uu5Var4, e00Var4, uu5Var4);
                tl8.P(e00Var3, uu5Var4, sr9VarF1);
                uu5Var4.i0(-1092569031);
                i12 = i15;
                int i17 = 0;
                while (i17 < 7) {
                    int i18 = i11;
                    if (i12 < i18 || i12 >= i9) {
                        uu5Var3 = uu5Var4;
                        i2 = i12;
                        e00Var3 = e00Var3;
                        e00Var = e00Var6;
                        akdVar = akdVar2;
                        hc3Var = hc3Var4;
                        z = z7;
                        i3 = i10;
                        jy1Var = jy1Var4;
                        i4 = i18;
                        e00Var2 = e00Var5;
                        uu5Var3.i0(490256726);
                        sr9 sr9VarS = ttf.s(pr9Var3, 40.0f, 40.0f, 0.0f, 0.0f, 12);
                        zk4 zk4Var = x57.c;
                        ayc.k(uu5Var3, ttf.q(sr9VarS, ((cf4) uu5Var3.k(zk4Var)).q, ((cf4) uu5Var3.k(zk4Var)).q));
                        uu5Var3.r(false);
                    } else {
                        uu5Var4.i0(491361535);
                        int i19 = i12 - i18;
                        long j2 = (((long) i19) * 86400000) + zv1Var2.e;
                        boolean z9 = j2 == j;
                        boolean z10 = l != null && j2 == l.longValue();
                        uu5Var4.i0(492321698);
                        uu5Var4.r(false);
                        StringBuilder sb = new StringBuilder();
                        uu5Var4.i0(974818987);
                        uu5Var4.r(false);
                        if (z9) {
                            uu5Var4.i0(974842237);
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(bv3.A(R.string.m3c_date_picker_today_description, uu5Var4));
                            uu5Var4.r(false);
                        } else {
                            uu5Var4.i0(975009451);
                            uu5Var4.r(false);
                        }
                        String string = sb.length() == 0 ? null : sb.toString();
                        String strA = lr3Var2.a(Long.valueOf(j2), locale, true);
                        if (strA == null) {
                            strA = "";
                        }
                        boolean zF2 = uu5Var4.f(j2) | ((i6 & 29360128) == 8388608);
                        Object objT3 = uu5Var4.T();
                        if (zF2) {
                            jy1Var2 = jy1Var4;
                        } else {
                            jy1Var2 = jy1Var4;
                            if (objT3 == jy1Var2) {
                            }
                            boolean zBooleanValue = ((Boolean) objT3).booleanValue();
                            String strA2 = sv1.a(i19 + 1, locale, 7);
                            if (i12 == i18) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i5 = i10;
                            if (i12 == i5) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (sj5Var == null) {
                                i2 = i12;
                                i3 = i5;
                                i4 = i18;
                                jy1Var = jy1Var2;
                                e00Var2 = e00Var5;
                                e00Var = e00Var6;
                                akdVar = akdVar2;
                                hc3Var2 = hc3Var4;
                                z4 = z7;
                                pr9Var = pr9Var3;
                                sr9VarJ = pr9Var;
                            } else if (z2) {
                                i2 = i12;
                                i3 = i5;
                                jy1Var = jy1Var2;
                                e00Var2 = e00Var5;
                                akdVar = akdVar2;
                                pr9Var = pr9Var3;
                                i4 = i18;
                                e00Var = e00Var6;
                                z4 = z7;
                                hc3Var2 = hc3Var4;
                                sr9VarJ = ihk.j(pr9Var, new rs3(et5Var, do7Var, z4, sj5Var, hc3Var4));
                            } else {
                                i2 = i12;
                                i3 = i5;
                                i4 = i18;
                                jy1Var = jy1Var2;
                                e00Var2 = e00Var5;
                                e00Var = e00Var6;
                                akdVar = akdVar2;
                                hc3Var2 = hc3Var4;
                                z4 = z7;
                                pr9Var = pr9Var3;
                                if (z3) {
                                    sr9VarJ = ihk.j(pr9Var, new ss3(sj5Var, do7Var, z4, hc3Var2));
                                } else {
                                    sr9VarJ = ihk.j(pr9Var, new jr3(z4, sj5Var, (byte) 1));
                                }
                            }
                            pr9Var3 = pr9Var;
                            if ((i6 & 112) == 32) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            zF = z5 | uu5Var4.f(j2);
                            objT = uu5Var4.T();
                            if (zF || objT == jy1Var) {
                                objT = new gs3(gt5Var, j2, (byte) 0);
                                uu5Var4.t0(objT);
                            }
                            et5 et5Var2 = (et5) objT;
                            if (string != null) {
                                strA = lra.p(string, ", ", strA);
                            }
                            sr9 sr9Var = sr9VarJ;
                            boolean z11 = z10;
                            hc3Var = hc3Var2;
                            boolean z12 = z10;
                            uu5 uu5Var5 = uu5Var4;
                            z = z4;
                            e(strA2, sr9Var, z12, et5Var2, z11, zBooleanValue, z9, strA, cr3Var, uu5Var5, (i6 << 3) & 1879048192);
                            uu5Var3 = uu5Var5;
                            uu5Var3.r(false);
                        }
                        objT3 = Boolean.TRUE;
                        uu5Var4.t0(objT3);
                        boolean zBooleanValue2 = ((Boolean) objT3).booleanValue();
                        String strA3 = sv1.a(i19 + 1, locale, 7);
                        if (i12 == i18) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i5 = i10;
                        if (i12 == i5) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (sj5Var == null) {
                            i2 = i12;
                            i3 = i5;
                            i4 = i18;
                            jy1Var = jy1Var2;
                            e00Var2 = e00Var5;
                            e00Var = e00Var6;
                            akdVar = akdVar2;
                            hc3Var2 = hc3Var4;
                            z4 = z7;
                            pr9Var = pr9Var3;
                            sr9VarJ = pr9Var;
                        } else if (z2) {
                            i2 = i12;
                            i3 = i5;
                            jy1Var = jy1Var2;
                            e00Var2 = e00Var5;
                            akdVar = akdVar2;
                            pr9Var = pr9Var3;
                            i4 = i18;
                            e00Var = e00Var6;
                            z4 = z7;
                            hc3Var2 = hc3Var4;
                            sr9VarJ = ihk.j(pr9Var, new rs3(et5Var, do7Var, z4, sj5Var, hc3Var4));
                        } else {
                            i2 = i12;
                            i3 = i5;
                            i4 = i18;
                            jy1Var = jy1Var2;
                            e00Var2 = e00Var5;
                            e00Var = e00Var6;
                            akdVar = akdVar2;
                            hc3Var2 = hc3Var4;
                            z4 = z7;
                            pr9Var = pr9Var3;
                            if (z3) {
                                sr9VarJ = ihk.j(pr9Var, new ss3(sj5Var, do7Var, z4, hc3Var2));
                            } else {
                                sr9VarJ = ihk.j(pr9Var, new jr3(z4, sj5Var, (byte) 1));
                            }
                        }
                        pr9Var3 = pr9Var;
                        if ((i6 & 112) == 32) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zF = z5 | uu5Var4.f(j2);
                        objT = uu5Var4.T();
                        if (zF) {
                            objT = new gs3(gt5Var, j2, (byte) 0);
                            uu5Var4.t0(objT);
                        } else {
                            objT = new gs3(gt5Var, j2, (byte) 0);
                            uu5Var4.t0(objT);
                        }
                        et5 et5Var3 = (et5) objT;
                        if (string != null) {
                            strA = lra.p(string, ", ", strA);
                        }
                        sr9 sr9Var2 = sr9VarJ;
                        boolean z13 = z10;
                        hc3Var = hc3Var2;
                        boolean z14 = z10;
                        uu5 uu5Var6 = uu5Var4;
                        z = z4;
                        e(strA3, sr9Var2, z14, et5Var3, z13, zBooleanValue2, z9, strA, cr3Var, uu5Var6, (i6 << 3) & 1879048192);
                        uu5Var3 = uu5Var6;
                        uu5Var3.r(false);
                    }
                    i12 = i2 + 1;
                    i17++;
                    lr3Var2 = lr3Var;
                    z7 = z;
                    uu5Var4 = uu5Var3;
                    hc3Var4 = hc3Var;
                    e00Var5 = e00Var2;
                    e00Var6 = e00Var;
                    akdVar2 = akdVar;
                    i11 = i4;
                    i9 = i9;
                    za7Var = za7Var;
                    e00Var3 = e00Var3;
                    e00Var4 = e00Var4;
                    i10 = i3;
                    jy1Var4 = jy1Var;
                    zv1Var2 = zv1Var;
                }
                uu5 uu5Var7 = uu5Var4;
                uu5Var7.r(false);
                uu5Var7.r(true);
                i13 = i16 + 1;
                lr3Var2 = lr3Var;
                uu5Var4 = uu5Var7;
                pr9Var2 = pr9Var3;
                i11 = i11;
                i9 = i9;
                za7Var = za7Var;
                i10 = i10;
                i14 = 6;
                jy1Var4 = jy1Var4;
                zv1Var2 = zv1Var;
            }
            uu5Var2 = uu5Var4;
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var4;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hs3(zv1Var, gt5Var, j, l, lr3Var, er3Var, cr3Var, locale, do7Var, sj5Var, et5Var, i);
        }
    }

    public static final void j(sr9 sr9Var, boolean z, boolean z2, boolean z3, String str, sr9 sr9Var2, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, ck5 ck5Var, cr3 cr3Var, uu5 uu5Var, int i) {
        uu5Var.k0(942117263);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.g(str) ? 16384 : 8192) | (uu5Var.g(sr9Var2) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.i(et5Var2) ? 8388608 : 4194304) | (uu5Var.i(et5Var3) ? 67108864 : 33554432) | (uu5Var.i(et5Var4) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (((uu5Var.g(ck5Var) ? (char) 4 : (char) 2) | (uu5Var.g(cr3Var) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            sr9 sr9VarK = ttf.k(ttf.f(sr9Var, 1.0f), 56.0f);
            xhd xhdVarA = uhd.a(z3 ? jn4.a : jn4.g, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarD = d77.d(pr9.q, ck5Var);
            boolean z4 = ((i2 & 7168) == 2048) | ((1879048192 & i2) == 536870912);
            Object objT = uu5Var.T();
            if (z4 || objT == a13.a) {
                objT = new jr3(z3, et5Var4, (byte) 2);
                uu5Var.t0(objT);
            }
            o(((i2 >> 6) & 112) | ((i2 >> 24) & 14) | 3072, ul8.N(921071711, new bd2((Object) str, (Object) cr3Var, (byte) 25), uu5Var), et5Var3, uu5Var, ihk.j(sr9VarD, (gt5) objT), z3);
            if (z3) {
                uu5Var.i0(-1240891753);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1241751848);
                ick.c(lra.j(cr3Var.f, a73.a), ul8.N(591596400, new zf(et5Var2, z2, et5Var, sr9Var2, z), uu5Var), uu5Var, 56);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xr3(sr9Var, z, z2, z3, str, sr9Var2, et5Var, et5Var2, et5Var3, et5Var4, ck5Var, cr3Var, i);
        }
    }

    public static final void k(final Long l, final long j, final int i, final gt5 gt5Var, final gt5 gt5Var2, final vv1 vv1Var, final u47 u47Var, final lr3 lr3Var, final er3 er3Var, final cr3 cr3Var, final ck5 ck5Var, uu5 uu5Var, final int i2) {
        uu5Var.k0(-2053685029);
        int i3 = i2 | (uu5Var.g(l) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var2) ? 16384 : 8192) | (uu5Var.g(vv1Var) ? 131072 : 65536) | (uu5Var.i(u47Var) ? 1048576 : 524288) | (uu5Var.g(lr3Var) ? 8388608 : 4194304) | (uu5Var.g(er3Var) ? 67108864 : 33554432) | (uu5Var.g(cr3Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && ((uu5Var.g(ck5Var) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            int i4 = -((w04) uu5Var.k(x13.e)).N0(48.0f);
            id5 id5VarI0 = jn4.i0(3, uu5Var);
            id5 id5VarI1 = jn4.i0(4, uu5Var);
            id5 id5VarI2 = jn4.i0(0, uu5Var);
            id5 id5VarI3 = jn4.i0(0, uu5Var);
            cd4 cd4Var = new cd4(i);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new v52((byte) 28);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(pr9.q, false, (gt5) objT);
            boolean zI = uu5Var.i(id5VarI2) | uu5Var.i(id5VarI0) | uu5Var.i(id5VarI1) | uu5Var.e(i4) | uu5Var.i(id5VarI3);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new rz1((byte) 1, i4, (Object) id5VarI2, (Object) id5VarI0, (Object) id5VarI1, (Object) id5VarI3);
                uu5Var.t0(objT2);
            }
            rn3.b(cd4Var, sr9VarB, (gt5) objT2, null, "DatePickerDisplayModeAnimation", null, ul8.N(1838500091, new wt5() { // from class: or3
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    cd4 cd4Var2 = (cd4) obj2;
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= uu5Var2.e(cd4Var2.a) ? 32 : 16;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                        int i5 = cd4Var2.a;
                        Long l2 = l;
                        gt5 gt5Var3 = gt5Var;
                        vv1 vv1Var2 = vv1Var;
                        u47 u47Var2 = u47Var;
                        lr3 lr3Var2 = lr3Var;
                        er3 er3Var2 = er3Var;
                        cr3 cr3Var2 = cr3Var;
                        if (i5 == 0) {
                            uu5Var2.i0(1567031954);
                            us3.c(l2, j, gt5Var3, gt5Var2, vv1Var2, u47Var2, lr3Var2, er3Var2, cr3Var2, uu5Var2, 0);
                            uu5Var2.r(false);
                        } else if (i5 == 1) {
                            uu5Var2.i0(1567050592);
                            tq3.a(l2, gt5Var3, vv1Var2, u47Var2, lr3Var2, er3Var2, cr3Var2, ck5Var, uu5Var2, 0);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(1334373351);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i3 >> 6) & 14) | 1597440, 40);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(l, j, i, gt5Var, gt5Var2, vv1Var, u47Var, lr3Var, er3Var, cr3Var, ck5Var, i2) { // from class: pr3
                public final /* synthetic */ er3 A;
                public final /* synthetic */ cr3 B;
                public final /* synthetic */ ck5 C;
                public final /* synthetic */ Long q;
                public final /* synthetic */ long t;
                public final /* synthetic */ int u;
                public final /* synthetic */ gt5 v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ vv1 x;
                public final /* synthetic */ u47 y;
                public final /* synthetic */ lr3 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    us3.k(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(cr3 cr3Var, vv1 vv1Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var3.k0(-1849465391);
        int i2 = i | (uu5Var3.g(cr3Var) ? 4 : 2) | (uu5Var3.g(vv1Var) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var3.Y(i2 & 1, (i2 & 19) != 18)) {
            int iD = vv1Var.d();
            List listI = vv1Var.i();
            ArrayList arrayList = new ArrayList();
            int i3 = iD - 1;
            int size = listI.size();
            for (int i4 = i3; i4 < size; i4++) {
                arrayList.add(listI.get(i4));
            }
            for (int i5 = 0; i5 < i3; i5++) {
                arrayList.add(listI.get(i5));
            }
            t5h t5hVarA = wki.a(0, uu5Var3);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(ttf.b(pr9Var, 0.0f, 48.0f, 1), 1.0f);
            xhd xhdVarA = uhd.a(jn4.f, xe8.E, uu5Var3, 54);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z = uu5Var3.T;
            et5 et5Var = ci7.l0;
            if (z) {
                uu5Var3.l(et5Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA);
            tl8.P(e00Var3, uu5Var3, scbVarM);
            tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF0);
            uu5Var3.i0(24563235);
            int size2 = arrayList.size();
            int i6 = 0;
            uu5 uu5Var4 = uu5Var3;
            while (i6 < size2) {
                k3b k3bVar = (k3b) arrayList.get(i6);
                boolean zG = uu5Var4.g(k3bVar);
                Object objT = uu5Var4.T();
                if (zG || objT == a13.a) {
                    objT = new wr3(k3bVar, b2);
                    uu5Var4.t0(objT);
                }
                sr9 sr9VarS = ttf.s(a8e.a(pr9Var, (gt5) objT), 40.0f, 40.0f, 0.0f, 0.0f, 12);
                egc egcVar = x57.c;
                sr9 sr9VarQ = ttf.q(sr9VarS, ((cf4) uu5Var4.k(egcVar)).q, ((cf4) uu5Var4.k(egcVar)).q);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var4.U);
                scb scbVarM2 = uu5Var4.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarQ);
                u03.d.getClass();
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(et5Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var4, uu5Var4, wa9VarC);
                tl8.P(e00Var3, uu5Var4, scbVarM2);
                tb2.x(iHashCode2, uu5Var4, e00Var2, uu5Var4);
                tl8.P(e00Var, uu5Var4, sr9VarF1);
                uu5 uu5Var5 = uu5Var4;
                r4h.b((String) k3bVar.t, ttf.z(pr9Var, 3), cr3Var.d, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5hVarA, uu5Var5, 48, 0, 130040);
                uu5 uu5Var6 = uu5Var5;
                uu5Var6.r(true);
                i6++;
                b2 = 0;
                e00Var = e00Var;
                e00Var3 = e00Var3;
                e00Var4 = e00Var4;
                e00Var2 = e00Var2;
                et5Var = et5Var;
                size2 = size2;
                pr9Var = pr9Var;
                arrayList = arrayList;
                uu5Var4 = uu5Var6;
            }
            uu5Var4.r(b2);
            uu5Var4.r(true);
            uu5Var2 = uu5Var4;
        } else {
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(cr3Var, vv1Var, i, (byte) 24);
        }
    }

    public static final void m(String str, sr9 sr9Var, boolean z, boolean z2, et5 et5Var, String str2, cr3 cr3Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1153850597);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.h(true) ? 131072 : 65536) | (uu5Var.g(str2) ? 1048576 : 524288) | (uu5Var.g(cr3Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean z3 = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                objT = (!z2 || z) ? null : h8e.c(1.0f, cr3Var.u);
                uu5Var.t0(objT);
            } else {
                i2 = i2;
            }
            ll1 ll1Var = (ll1) objT;
            boolean z4 = (i2 & 3670016) == 1048576;
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new u6(str2, (byte) 25);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarB = a8e.b(sr9Var, true, (gt5) objT2);
            int i3 = i2 >> 6;
            gjg.b(z, et5Var, sr9VarB, true, kje.b(6, uu5Var), ((wl2) lsf.a(z ? cr3Var.l : 0L, jn4.i0(3, uu5Var), null, uu5Var, 0, 12).getValue()).a, 0L, 0.0f, ll1Var, null, ul8.N(-564400443, new za0(str, cr3Var, z2, z), uu5Var), uu5Var, (i3 & 14) | ((i2 >> 9) & 112) | (i3 & 7168), 1472);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(str, sr9Var, z, z2, et5Var, str2, cr3Var, i);
        }
    }

    public static final void n(sr9 sr9Var, long j, gt5 gt5Var, er3 er3Var, vv1 vv1Var, u47 u47Var, cr3 cr3Var, ck5 ck5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(-724154510);
        int i2 = (uu5Var.i(et5Var2) ? 536870912 : 268435456) | i | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(er3Var) ? 2048 : 1024) | (uu5Var.g(vv1Var) ? 16384 : 8192) | (uu5Var.i(u47Var) ? 131072 : 65536) | (uu5Var.g(cr3Var) ? 1048576 : 524288) | (uu5Var.g(ck5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var) ? 67108864 : 33554432);
        if (uu5Var.Y(i2 & 1, (306783379 & i2) != 306783378)) {
            r4h.a(wki.a(0, uu5Var), ul8.N(1910384865, new cs3(vv1Var, j, u47Var, sr9Var, cr3Var, et5Var, et5Var2, ck5Var, gt5Var, er3Var), uu5Var), uu5Var, 48);
            boolean z = (i2 & 29360128) == 8388608;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new qs3(ck5Var, null, (byte) 0);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, ck5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cs3(sr9Var, j, gt5Var, er3Var, vv1Var, u47Var, cr3Var, ck5Var, et5Var, et5Var2, i);
        }
    }

    public static final void o(int i, cz2 cz2Var, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        uu5Var.k0(-709923073);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            jhd jhdVar = khd.a;
            s1b s1bVar = qr1.a;
            rpe.y(et5Var, sr9Var, false, jhdVar, qr1.k(((wl2) uu5Var.k(a73.a)).a, 0L, uu5Var, 13), null, ul8.N(1899489890, new hf2(cz2Var, z), uu5Var), uu5Var, (i2 & 14) | 807075840 | ((i2 >> 3) & 112), 388);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oc2(et5Var, z, sr9Var, cz2Var, i);
        }
    }

    public static final boolean p(KeyEvent keyEvent) {
        if (gq4.X(keyEvent) == 2) {
            return cs4.B(((long) keyEvent.getKeyCode()) << 32, 90194313216L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, -4294967308884901888L);
        }
        return false;
    }

    public static final boolean q(KeyEvent keyEvent) {
        if (gq4.X(keyEvent) == 2) {
            return cs4.B(((long) keyEvent.getKeyCode()) << 32, 94489280512L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, -4294967313179869184L);
        }
        return false;
    }
}
