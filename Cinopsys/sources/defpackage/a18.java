package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a18 {
    public static final zk4 a = new zk4(new rm5((byte) 27), (byte) 1);
    public static final float b = 22.0f;

    public static final void A(c18 c18Var, b18 b18Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(77196091);
        int i2 = (uu5Var.e(c18Var.ordinal()) ? 4 : 2) | i | (uu5Var.e(b18Var.ordinal()) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            String strK = K(c18Var, uu5Var);
            boolean z = b18Var == b18.q;
            sr9Var2 = pr9.q;
            aab.O(strK, Boolean.valueOf(z), et5Var, sr9Var2, uu5Var, i2 & 8064, 0);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 4, i, (Object) c18Var, (Object) b18Var, (Object) et5Var, (Object) sr9Var2);
        }
    }

    public static final void B(int i, uu5 uu5Var, String str) {
        uu5Var.k0(-920795259);
        int i2 = (uu5Var.g(str) ? 32 : 16) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            gjg.a(null, new z3g(16.0f, 16.0f, 16.0f, 16.0f), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), 0L, 0.0f, 0.0f, null, ul8.N(-502772406, new yk(str, (byte) 23), uu5Var), uu5Var, 12582912, 121);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i, (byte) 24);
        }
    }

    public static final void C(mx6 mx6Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(1441644496);
        byte b2 = 2;
        int i2 = i | (uu5Var.i(mx6Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1060943913, new k08(mx6Var, gt5Var, b2), uu5Var), uu5Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(mx6Var, gt5Var, et5Var, i, (byte) 25);
        }
    }

    public static final void D(String str, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(1287434105);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(239930176, new u08(str, et5Var2, et5Var, b2), uu5Var), uu5Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new v08(str, et5Var, et5Var2, i, (byte) 0);
        }
    }

    public static final void E(final boolean z, final et5 et5Var, final et5 et5Var2, long j, final ea6 ea6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(1338717262);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.f(j) ? 2048 : 1024) | (uu5Var.g(ea6Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            WeakHashMap weakHashMap = mak.w;
            final float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            final boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            gjg.a(n86.g(sr9Var, ea6Var, null, null, 0L, uu5Var, 390 | ((i2 >> 9) & 112), 60), null, zBooleanValue ? 0L : wl2.c(0.95f, j), 0L, 0.0f, 0.0f, null, ul8.N(-1267210605, new ut5() { // from class: w08
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        final float f = fD;
                        final boolean z2 = zBooleanValue;
                        final et5 et5Var3 = et5Var;
                        final et5 et5Var4 = et5Var2;
                        final boolean z3 = z;
                        m26.h(ea6Var, false, ul8.N(-1489063086, new ut5() { // from class: zz7
                            @Override // defpackage.ut5
                            public final Object p(Object obj3, Object obj4) {
                                uu5 uu5Var3 = (uu5) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    sr9 sr9VarH0 = leg.H0(ttf.h(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, f, 0.0f, 0.0f, 13), 56.0f), z2 ? m26.e : 4.0f, 0.0f, 2);
                                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                                    int iHashCode = Long.hashCode(uu5Var3.U);
                                    scb scbVarM = uu5Var3.m();
                                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarH0);
                                    u03.d.getClass();
                                    uu5Var3.m0();
                                    if (uu5Var3.T) {
                                        uu5Var3.l(ci7.l0);
                                    } else {
                                        uu5Var3.w0();
                                    }
                                    tl8.P(akd.y, uu5Var3, xhdVarA);
                                    tl8.P(akd.x, uu5Var3, scbVarM);
                                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                                    tl8.K(uu5Var3);
                                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                                    m26.f(null, ul8.N(22548008, new k21(et5Var3, (byte) 4), uu5Var3), uu5Var3, 48, 1);
                                    r4h.b(ual.d0(R.string.reorder_items, uu5Var3), new xj7(1.0f, true), 0L, null, 0L, null, po5.z, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.h, uu5Var3, 1572864, 0, 129980);
                                    m26.f(null, ul8.N(-245339745, new lx((byte) 3, et5Var4, z3), uu5Var3), uu5Var3, 48, 1);
                                    uu5Var3.r(true);
                                } else {
                                    uu5Var3.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var2), uu5Var2, 384, 2);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a81(z, et5Var, et5Var2, j, ea6Var, sr9Var, i);
        }
    }

    public static final void F(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        int i3;
        uu5Var.k0(-2119678553);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9 sr9VarH = ttf.h(sr9Var, b);
            jhd jhdVar = khd.a;
            zk4 zk4Var = sl8.a;
            gjg.a(sr9VarH, jhdVar, ((pl8) uu5Var.k(zk4Var)).a.a, ((pl8) uu5Var.k(zk4Var)).a.b, 0.0f, 0.0f, h8e.c(2.0f, ((pl8) uu5Var.k(zk4Var)).a.p), ul8.N(1511368770, new tk(i, b2), uu5Var), uu5Var, 12582912, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mu7(i, sr9Var, i2);
        }
    }

    public static final void G(final int i, final boolean z, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final long j, final ea6 ea6Var, final sr9 sr9Var, uu5 uu5Var, final int i2) {
        uu5Var.k0(1439734338);
        int i3 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(et5Var3) ? 16384 : 8192) | (uu5Var.i(et5Var4) ? 131072 : 65536) | (uu5Var.f(j) ? 1048576 : 524288) | (uu5Var.g(ea6Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i3 & 1, (38347923 & i3) != 38347922)) {
            WeakHashMap weakHashMap = mak.w;
            final float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            final boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            gjg.a(n86.g(sr9Var, ea6Var, null, null, 0L, uu5Var, 390 | ((i3 >> 18) & 112), 60), null, zBooleanValue ? 0L : wl2.c(0.95f, j), 0L, 0.0f, 0.0f, null, ul8.N(-872656825, new ut5() { // from class: s08
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        final float f = fD;
                        final boolean z2 = zBooleanValue;
                        final int i4 = i;
                        final boolean z3 = z;
                        final et5 et5Var5 = et5Var;
                        final et5 et5Var6 = et5Var2;
                        final et5 et5Var7 = et5Var3;
                        final et5 et5Var8 = et5Var4;
                        m26.h(ea6Var, false, ul8.N(-1877500858, new ut5() { // from class: a08
                            @Override // defpackage.ut5
                            public final Object p(Object obj3, Object obj4) {
                                boolean z4;
                                uu5 uu5Var3 = (uu5) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    pr9 pr9Var = pr9.q;
                                    sr9 sr9VarH = ttf.h(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13), 56.0f);
                                    boolean z5 = z2;
                                    sr9 sr9VarH0 = leg.H0(sr9VarH, z5 ? m26.e : 4.0f, 0.0f, 2);
                                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                                    int iHashCode = Long.hashCode(uu5Var3.U);
                                    scb scbVarM = uu5Var3.m();
                                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarH0);
                                    u03.d.getClass();
                                    uu5Var3.m0();
                                    if (uu5Var3.T) {
                                        uu5Var3.l(ci7.l0);
                                    } else {
                                        uu5Var3.w0();
                                    }
                                    tl8.P(akd.y, uu5Var3, xhdVarA);
                                    tl8.P(akd.x, uu5Var3, scbVarM);
                                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                                    tl8.K(uu5Var3);
                                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                                    et5 et5Var9 = et5Var5;
                                    boolean z6 = z3;
                                    m26.f(null, ul8.N(1989703580, new lx((byte) 4, et5Var9, z6), uu5Var3), uu5Var3, 48, 1);
                                    if (z5) {
                                        b3.r(12.0f, -236114670, uu5Var3, uu5Var3, pr9Var);
                                    } else {
                                        uu5Var3.i0(1270418264);
                                    }
                                    uu5Var3.r(false);
                                    int i5 = i4;
                                    r4h.b(ual.e0(R.string.list_selection_count, new Object[]{Integer.valueOf(i5)}, uu5Var3), new xj7(1.0f, true), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.h, uu5Var3, 1572864, 0, 131004);
                                    if (z6) {
                                        uu5Var3.i0(1270763821);
                                        r4c.a(ttf.p(leg.J0(pr9Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), 20.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var3, 390, 58);
                                        uu5Var3.r(false);
                                        z4 = true;
                                    } else {
                                        uu5Var3.i0(1271060150);
                                        z4 = true;
                                        m26.f(null, ul8.N(1240228343, new g20(et5Var6, i5, et5Var7, et5Var8, (byte) 2), uu5Var3), uu5Var3, 48, 1);
                                        uu5Var3.r(false);
                                    }
                                    uu5Var3.r(z4);
                                } else {
                                    uu5Var3.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var2), uu5Var2, 384, 2);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(i, z, et5Var, et5Var2, et5Var3, et5Var4, j, ea6Var, sr9Var, i2) { // from class: t08
                public final /* synthetic */ sr9 A;
                public final /* synthetic */ int q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ long y;
                public final /* synthetic */ ea6 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(100663297);
                    a18.G(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void H(c18 c18Var, boolean z, b18 b18Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        cz2 cz2VarN;
        uu5Var.k0(-212591288);
        int i2 = i | (uu5Var.e(c18Var.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.e(b18Var.ordinal()) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            String strK = K(c18Var, uu5Var);
            if (z) {
                uu5Var.i0(1770043096);
                cz2VarN = ul8.N(902084133, new kj4(b18Var, et5Var2, (byte) 16), uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1770267102);
                uu5Var.r(false);
                cz2VarN = null;
            }
            p7e.b(strK, z, et5Var, null, false, null, null, cz2VarN, uu5Var, (i2 & 112) | ((i2 >> 3) & 896), 120);
        } else {
            b18Var = b18Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((Enum) c18Var, z, (Enum) b18Var, et5Var, et5Var2, i, (byte) 14);
        }
    }

    public static final void I(List list, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(-349931311);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i : i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            uu5Var.i0(-1276536892);
            List<rqb> listQ1 = ql2.q1(list, 4);
            ArrayList arrayList = new ArrayList(rl2.t0(listQ1, 10));
            for (rqb rqbVar : listQ1) {
                uu5 uu5Var3 = uu5Var;
                arrayList.add(e77.R(rqbVar.a, rqbVar.b, rqbVar.c, rqbVar.d, uu5Var3, 0));
                uu5Var = uu5Var3;
            }
            uu5Var2 = uu5Var;
            uu5Var2.r(false);
            wj7.o(arrayList, null, uu5Var2, 0);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uj3(list, i, (byte) 1);
        }
    }

    public static final void J(final List list, final z68 z68Var, final int i, final float f, final c18 c18Var, final b18 b18Var, final boolean z, final int i2, final boolean z2, final gt5 gt5Var, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final sr9 sr9Var, uu5 uu5Var, final int i3) {
        uu5Var.k0(-657062338);
        int i4 = i3 | (uu5Var.g(list) ? 4 : 2) | (uu5Var.e(z68Var.ordinal()) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.d(f) ? 2048 : 1024) | (uu5Var.e(c18Var.ordinal()) ? 16384 : 8192) | (uu5Var.e(b18Var.ordinal()) ? 131072 : 65536) | (uu5Var.h(z) ? 1048576 : 524288) | (uu5Var.e(i2) ? 8388608 : 4194304) | (uu5Var.h(z2) ? 67108864 : 33554432) | (uu5Var.i(gt5Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i4 & 1, ((306783379 & i4) == 306783378 && ((((3072 | (uu5Var.i(et5Var) ? (char) 4 : (char) 2)) | (uu5Var.i(et5Var2) ? ' ' : (char) 16)) | (uu5Var.i(et5Var3) ? (char) 256 : (char) 128)) & 1171) == 1170) ? false : true)) {
            sr9 sr9VarH = ttf.h(ttf.f(sr9Var, 1.0f), 40.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH);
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
            int i5 = i4 << 12;
            mbc.d(list, z68Var, gt5Var, new np6((byte) 3), new xj7(1.0f, true), i, f, 0.0f, 0.0f, uu5Var, (i4 & 14) | 100663296 | (i4 & 112) | ((i4 >> 21) & 896) | (3670016 & i5) | (i5 & 29360128), 544);
            ayc.k(uu5Var, ttf.t(pr9.q, 8.0f));
            m26.f(null, ul8.N(373963796, new vt5() { // from class: g08
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    long j;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yhd) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        jw6 jw6VarO = dq4.o();
                        String strD0 = ual.d0(R.string.smart_list_filter_title, uu5Var2);
                        int i6 = i2;
                        if (i6 > 0) {
                            uu5Var2.i0(-389458910);
                            j = ((hc2) uu5Var2.k(p6h.g)).i;
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-389377380);
                            j = ((pl8) uu5Var2.k(sl8.a)).a.s;
                            uu5Var2.r(false);
                        }
                        aab.J(jw6VarO, strD0, et5Var2, null, j, i6, null, uu5Var2, 0, 72);
                        if (z) {
                            uu5Var2.i0(-389141377);
                            a18.A(c18Var, b18Var, et5Var, null, uu5Var2, 0);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-388942450);
                            uu5Var2.r(false);
                        }
                        aab.p(z2 ? s4c.q : s4c.t, et5Var3, null, uu5Var2, 0);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 48, 1);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, z68Var, i, f, c18Var, b18Var, z, i2, z2, gt5Var, et5Var, et5Var2, et5Var3, sr9Var, i3) { // from class: h08
                public final /* synthetic */ boolean A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ sr9 F;
                public final /* synthetic */ List q;
                public final /* synthetic */ z68 t;
                public final /* synthetic */ int u;
                public final /* synthetic */ float v;
                public final /* synthetic */ c18 w;
                public final /* synthetic */ b18 x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ int z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    a18.J(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final String K(c18 c18Var, uu5 uu5Var) {
        int i;
        int i2;
        switch (c18Var.ordinal()) {
            case 0:
                i = R.string.list_detail_sort_rank;
                i2 = 1125201073;
                break;
            case 1:
                i = R.string.list_detail_sort_title;
                i2 = 1125203666;
                break;
            case 2:
                i = R.string.list_detail_sort_rating;
                i2 = 1125206323;
                break;
            case 3:
                i = R.string.list_detail_sort_year;
                i2 = 1125208945;
                break;
            case 4:
                i = R.string.list_detail_sort_date_added;
                i2 = 1125211703;
                break;
            case 5:
                i = R.string.list_sort_my_rating;
                i2 = 1125214607;
                break;
            case 6:
                i = R.string.list_sort_runtime;
                i2 = 1125217197;
                break;
            case 7:
                i = R.string.list_sort_popularity;
                i2 = 1125219824;
                break;
            case 8:
                i = R.string.list_detail_sort_votes;
                i2 = 1125222386;
                break;
            case 9:
                i = R.string.list_detail_sort_most_watched;
                i2 = 1125225081;
                break;
            case 10:
                i = R.string.list_detail_sort_most_collected;
                i2 = 1125228059;
                break;
            default:
                throw q8k.g(1125200471, uu5Var, false);
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final k3b L(pz7 pz7Var, boolean z, uu5 uu5Var) {
        String str;
        wh9 wh9Var = pz7Var.b;
        Integer num = pz7Var.s;
        String str2 = pz7Var.d;
        int iOrdinal = wh9Var.ordinal();
        if ((iOrdinal != 2 && iOrdinal != 3) || (str = pz7Var.w) == null) {
            str = str2;
        }
        int iOrdinal2 = wh9Var.ordinal();
        String strT = null;
        if (iOrdinal2 == 2) {
            uu5Var.i0(1803102891);
            if (num == null) {
                uu5Var.i0(1803119196);
            } else {
                uu5Var.i0(1803119197);
                strT = ez1.T(num.intValue(), uu5Var);
            }
            uu5Var.r(false);
            if (strT == null) {
                uu5Var.i0(1859281725);
                String strE0 = ual.e0(R.string.season_number_label, new Object[]{0}, uu5Var);
                uu5Var.r(false);
                strT = strE0;
            } else {
                uu5Var.i0(1859279927);
                uu5Var.r(false);
            }
            uu5Var.r(false);
        } else if (iOrdinal2 != 3) {
            uu5Var.i0(1859290199);
            uu5Var.r(false);
            Integer num2 = pz7Var.e;
            strT = num2 != null ? String.valueOf(num2.intValue()) : null;
            if (strT == null) {
                strT = "";
            }
        } else {
            uu5Var.i0(1859286183);
            uu5Var.r(false);
            int iIntValue = num != null ? num.intValue() : 0;
            Integer num3 = pz7Var.t;
            String strX = lt4.x(iIntValue, num3 != null ? num3.intValue() : 0);
            if (!z) {
                strX = lra.p(strX, " ", str2);
            }
            strT = strX;
        }
        return new k3b(str, strT);
    }

    public static final void a(int i, et5 et5Var, uu5 uu5Var, boolean z) {
        uu5 uu5Var2;
        cz2 cz2VarN;
        uu5Var.k0(10844408);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String strD0 = ual.d0(R.string.list_empty, uu5Var);
            if (z || et5Var != null) {
                uu5Var.i0(943469357);
                cz2VarN = ul8.N(-853395991, new o21((byte) 6, et5Var, z), uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(943841573);
                uu5Var.r(false);
                cz2VarN = null;
            }
            uu5Var2 = uu5Var;
            up4.a(strD0, 0.0f, null, cz2VarN, uu5Var2, 48, 4);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(z, et5Var, i, (byte) 7);
        }
    }

    public static final void b(et5 et5Var, ea6 ea6Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        et5Var.getClass();
        uu5Var.k0(-938217675);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(ea6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            n86.a(48, ul8.N(-1393044977, new ag(qgl.b0(c3aVar, zBooleanValue ? 1.1f : 1.0f, uu5Var, 6, 0), zBooleanValue, ea6Var, et5Var, c3aVar, cz2Var), uu5Var), uu5Var, zBooleanValue);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) et5Var, (Object) ea6Var, (Object) cz2Var, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x0152  */
    /* JADX WARN: Code duplicated, block: B:46:0x0158  */
    /* JADX WARN: Code duplicated, block: B:49:0x0162  */
    /* JADX WARN: Code duplicated, block: B:50:0x016f  */
    /* JADX WARN: Code duplicated, block: B:54:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x025a  */
    /* JADX WARN: Code duplicated, block: B:66:0x026d  */
    /* JADX WARN: Code duplicated, block: B:72:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:77:0x0305  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        sr9 sr9Var2;
        boolean z;
        sr9 sr9Var3;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        Object objT;
        jy1 jy1Var;
        e4a e4aVar;
        int i3;
        boolean z2;
        Object objT2;
        e4a e4aVar2;
        int i4;
        Object objT3;
        e4a e4aVar3;
        boolean zG;
        Object objT4;
        e4a e4aVar4;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(317724520);
        int i5 = i | (uu5Var2.g(str) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                sr9Var2 = sr9Var;
                i5 |= uu5Var2.g(sr9Var2) ? 32 : 16;
            }
            if ((i5 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i5 & 1, z)) {
                pr9Var = pr9.q;
                if (i6 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                i3 = i5 & 14;
                if (i3 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objT2 = uu5Var2.T();
                if (z2 || objT2 == jy1Var) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT2);
                }
                e4aVar2 = (e4a) objT2;
                sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var4, 1.0f), 4.0f, 8.0f);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                sr9 sr9Var5 = sr9Var4;
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, bo2VarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                r4h.b(ual.d0(R.string.about_this_list, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).i, uu5Var, 1572864, 0, 131002);
                ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
                t5h t5hVar = akd.o(uu5Var).k;
                long jC = wl2.c(0.8f, akd.n(uu5Var).q);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    i4 = Integer.MAX_VALUE;
                } else {
                    i4 = 3;
                }
                int i7 = i4;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    e4aVar3 = e4aVar;
                    objT3 = new ss5(e4aVar3, (byte) 17);
                    uu5Var.t0(objT3);
                } else {
                    e4aVar3 = e4aVar;
                }
                sr9 sr9VarQ = ayc.q(pr9Var, false, null, null, (et5) objT3, 15);
                zG = uu5Var.g(e4aVar2);
                objT4 = uu5Var.T();
                if (zG || objT4 == jy1Var) {
                    objT4 = new j15(e4aVar3, e4aVar2, (byte) 4);
                    uu5Var.t0(objT4);
                }
                e4aVar4 = e4aVar3;
                r4h.b(str, sr9VarQ, jC, null, 0L, null, null, 0L, null, null, 0L, 2, false, i7, 0, (gt5) objT4, t5hVar, uu5Var, i3, 384, 45048);
                uu5Var2 = uu5Var;
                if (!((Boolean) e4aVar2.getValue()).booleanValue() && !((Boolean) e4aVar4.getValue()).booleanValue()) {
                    uu5Var2.i0(-790894172);
                    String strD0 = ual.d0(R.string.show_more, uu5Var2);
                    t5h t5hVar2 = akd.o(uu5Var2).n;
                    long j = ((hc2) uu5Var2.k(p6h.g)).i;
                    sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
                    Object objT5 = uu5Var2.T();
                    if (objT5 == jy1Var) {
                        objT5 = new ss5(e4aVar4, (byte) 18);
                        uu5Var2.t0(objT5);
                    }
                    r4h.b(strD0, ayc.q(sr9VarJ0, false, null, null, (et5) objT5, 15), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 0, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else if (((Boolean) e4aVar4.getValue()).booleanValue() || !((Boolean) e4aVar2.getValue()).booleanValue()) {
                    uu5Var2.i0(-790167408);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-790502146);
                    String strD1 = ual.d0(R.string.show_less_text, uu5Var2);
                    t5h t5hVar3 = akd.o(uu5Var2).n;
                    long j2 = ((hc2) uu5Var2.k(p6h.g)).i;
                    sr9 sr9VarJ1 = leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
                    Object objT6 = uu5Var2.T();
                    if (objT6 == jy1Var) {
                        objT6 = new ss5(e4aVar4, (byte) 19);
                        uu5Var2.t0(objT6);
                    }
                    r4h.b(strD1, ayc.q(sr9VarJ1, false, null, null, (et5) objT6, 15), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar3, uu5Var, 0, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                sr9Var3 = sr9Var5;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new c08(str, sr9Var3, i, i2, (byte) 0);
            }
        }
        i5 |= 48;
        sr9Var2 = sr9Var;
        if ((i5 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i5 & 1, z)) {
            pr9Var = pr9.q;
            if (i6 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4aVar = (e4a) objT;
            i3 = i5 & 14;
            if (i3 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objT2 = uu5Var2.T();
            if (z2) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            } else {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            e4aVar2 = (e4a) objT2;
            sr9 sr9VarG1 = leg.G0(ttf.f(sr9Var4, 1.0f), 4.0f, 8.0f);
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            sr9 sr9Var6 = sr9Var4;
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG1);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            r4h.b(ual.d0(R.string.about_this_list, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).i, uu5Var, 1572864, 0, 131002);
            ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
            t5h t5hVar4 = akd.o(uu5Var).k;
            long jC2 = wl2.c(0.8f, akd.n(uu5Var).q);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                i4 = Integer.MAX_VALUE;
            } else {
                i4 = 3;
            }
            int i8 = i4;
            objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                e4aVar3 = e4aVar;
                objT3 = new ss5(e4aVar3, (byte) 17);
                uu5Var.t0(objT3);
            } else {
                e4aVar3 = e4aVar;
            }
            sr9 sr9VarQ2 = ayc.q(pr9Var, false, null, null, (et5) objT3, 15);
            zG = uu5Var.g(e4aVar2);
            objT4 = uu5Var.T();
            if (zG) {
                objT4 = new j15(e4aVar3, e4aVar2, (byte) 4);
                uu5Var.t0(objT4);
            } else {
                objT4 = new j15(e4aVar3, e4aVar2, (byte) 4);
                uu5Var.t0(objT4);
            }
            e4aVar4 = e4aVar3;
            r4h.b(str, sr9VarQ2, jC2, null, 0L, null, null, 0L, null, null, 0L, 2, false, i8, 0, (gt5) objT4, t5hVar4, uu5Var, i3, 384, 45048);
            uu5Var2 = uu5Var;
            if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                if (((Boolean) e4aVar4.getValue()).booleanValue()) {
                    uu5Var2.i0(-790167408);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-790167408);
                    uu5Var2.r(false);
                }
            } else if (((Boolean) e4aVar4.getValue()).booleanValue()) {
                uu5Var2.i0(-790167408);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-790167408);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var3 = sr9Var6;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c08(str, sr9Var3, i, i2, (byte) 0);
        }
    }

    public static final void d(pz7 pz7Var, boolean z, boolean z2, boolean z3, boolean z4, et5 et5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, Integer num, uu5 uu5Var, int i, int i2) {
        Integer num2;
        int i3;
        pz7 pz7Var2;
        Integer num3;
        boolean z5;
        sr9 sr9VarR;
        int i4;
        boolean z6;
        boolean z7;
        boolean z8 = z4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1959583958);
        int i5 = (uu5Var2.i(pz7Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i5 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= uu5Var2.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= uu5Var2.h(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= uu5Var2.h(z8) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= uu5Var2.i(et5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i5 |= uu5Var2.i(et5Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i5 |= uu5Var2.i(et5Var3) ? 8388608 : 4194304;
        }
        int i6 = i5 | (uu5Var2.g(sr9Var) ? 67108864 : 33554432);
        int i7 = i2 & 512;
        if (i7 != 0) {
            i3 = i6 | 805306368;
            num2 = num;
        } else {
            num2 = num;
            i3 = i6 | (uu5Var2.g(num2) ? 536870912 : 268435456);
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 306783379) != 306783378)) {
            if (i7 != 0) {
                num2 = null;
            }
            if (pz7Var.b == wh9.w) {
                uu5Var2.i0(1964524527);
                z5 = ((a3g) uu5Var2.k(zc8.a)).a && !z8;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(770719430);
                uu5Var2.r(false);
                z5 = false;
            }
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var2 = (sr9) k3bVarD0.t;
            Integer num4 = num2;
            kpe kpeVarA = fpe.a(pz7Var.a, null, uu5Var2, 0, 2);
            sr9 sr9VarK = sr9Var.K(sr9Var2);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z9 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z9) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            pr9 pr9Var = pr9.q;
            if (num4 != null) {
                uu5Var2.i0(-1367967254);
                uu5Var2.r(false);
                i4 = 0;
                sr9VarR = pr9Var;
            } else {
                uu5Var2.i0(-1367817245);
                sr9 sr9VarG = b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var);
                tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
                boolean zI = uu5Var2.i(kpeVarA) | ((i3 & 458752) == 131072);
                Object objT = uu5Var2.T();
                if (zI || objT == a13.a) {
                    objT = new mk4(kpeVarA, et5Var, (byte) 2);
                    uu5Var2.t0(objT);
                }
                sr9VarR = ayc.r(sr9VarG, c3aVar, tz6Var, false, null, null, et5Var2, (et5) objT, 444);
                i4 = 0;
                uu5Var2.r(false);
            }
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, i4);
            boolean z10 = z5;
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarR);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            sr9 sr9Var3 = kpeVarA.a;
            int i8 = i3 & 14;
            pz7Var2 = pz7Var;
            y(pz7Var2, z10, sr9Var3, uu5Var2, i8);
            float f = b;
            yn1 yn1Var = yn1.a;
            if (num4 != null) {
                uu5Var2.i0(-1180540704);
                z6 = true;
                F(num4.intValue(), (i3 >> 27) & 14, uu5Var2, tl8.G(yn1Var.a(pr9Var, xe8.B), 0.0f, (f / 2.0f) + 0.0f, 1));
                z7 = false;
                uu5Var2.r(false);
            } else {
                z6 = true;
                z7 = false;
                uu5Var2.i0(-1180250482);
                uu5Var2.r(false);
            }
            int i9 = 6 | (i3 & 112) | (i3 & 896) | (i3 & 7168);
            int i10 = i3 >> 9;
            boolean z11 = z6;
            boolean z12 = z7;
            x(z, z2, z3, et5Var3, null, uu5Var2, i9 | (57344 & i10), 16);
            uu5Var2.r(z11);
            k3b k3bVarL = L(pz7Var2, z10, uu5Var2);
            String str = (String) k3bVarL.q;
            String str2 = (String) k3bVarL.t;
            zk4 zk4Var = sl8.a;
            r4h.b(str, leg.J0(pr9Var, 0.0f, num4 != null ? (f / 2.0f) + 0.0f + 6.0f + 0.0f : 6.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 1572864, 24960, 110520);
            uu5Var2 = uu5Var;
            if (str2.length() > 0) {
                uu5Var2.i0(-662754235);
                r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(z12);
            } else {
                uu5Var2.i0(-662460696);
                uu5Var2.r(z12);
            }
            uu5Var2.r(z11);
            z8 = z4;
            z(pz7Var2, z8, tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 6.0f, 0.0f, 11), 0.0f, -2.0f, z11 ? 1 : 0), uu5Var2, i8 | (i10 & 112));
            uu5Var2.r(z11);
            num3 = num4;
        } else {
            pz7Var2 = pz7Var;
            uu5Var2.b0();
            num3 = num2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new im4(pz7Var2, z, z2, z3, z8, et5Var, et5Var2, et5Var3, sr9Var, num3, i, i2);
        }
    }

    public static final void e(int i, uu5 uu5Var) {
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(2043434160);
        if (uu5Var.Y(i & 1, i != 0)) {
            int iE = v8k.e(uu5Var);
            pr9 pr9Var = pr9.q;
            float f = 8.0f;
            sr9 sr9VarG0 = leg.G0(ttf.d(pr9Var, 1.0f), 12.0f, 8.0f);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(1884954180);
            int i2 = 0;
            while (i2 < 2) {
                ee0 ee0Var = new ee0(f, true, new ds());
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                xhd xhdVarA = uhd.a(ee0Var, xe8.D, uu5Var, 6);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                uu5Var.i0(-1400545934);
                for (int i3 = 0; i3 < iE; i3++) {
                    tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.6666667f, new xj7(1.0f, true), false))));
                }
                uu5Var.r(false);
                uu5Var.r(true);
                i2++;
                f = 8.0f;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dp7(i, (byte) 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v12, types: [uu5] */
    /* JADX WARN: Type inference failed for: r10v16, types: [uu5] */
    /* JADX WARN: Type inference failed for: r10v18, types: [uu5] */
    /* JADX WARN: Type inference failed for: r10v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r10v21, types: [uu5] */
    /* JADX WARN: Type inference failed for: r10v22, types: [uu5] */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.String] */
    public static final void f(String str, String str2, boolean z, int i, String str3, String str4, List list, boolean z2, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        ?? r10;
        ?? r5;
        ?? r0;
        long j;
        uu5 uu5Var2;
        String string;
        ?? r6;
        ?? r11;
        ?? r7;
        ?? r12;
        uu5 uu5Var3;
        int i3 = i;
        Object obj = str3;
        uu5Var.k0(-461972519);
        int i4 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.e(i3) ? 2048 : 1024) | (uu5Var.g(obj) ? 16384 : 8192) | (uu5Var.g(str4) ? 131072 : 65536) | (uu5Var.g(list) ? 1048576 : 524288) | (uu5Var.h(z2) ? 8388608 : 4194304) | (uu5Var.i(gt5Var) ? 67108864 : 33554432);
        if (uu5Var.Y(i4 & 1, (306783379 & i4) != 306783378)) {
            long j2 = akd.n(uu5Var).s;
            boolean z3 = (i4 & 458752) == 131072;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                String strA = null;
                if (str4 != null) {
                    gu3 gu3Var = gu3.a;
                    o37 o37VarE = gu3.E(str4);
                    if (o37VarE != null) {
                        gu3.b.getClass();
                        strA = hu.a(o37VarE, "MMM yyyy");
                    }
                }
                objT = strA;
                uu5Var.t0(objT);
            }
            String str5 = (String) objT;
            sr9 sr9VarH0 = leg.H0(ttf.f(sr9Var, 1.0f), 0.0f, 8.0f, 1);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            boolean zIsEmpty = list.isEmpty();
            pr9 pr9Var = pr9.q;
            if (zIsEmpty) {
                uu5Var.i0(-1758294253);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1758616188);
                sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 140.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF1);
                I(list, uu5Var, (i4 >> 18) & 14);
                b3.t(uu5Var, true, pr9Var, 16.0f, uu5Var);
                uu5Var.r(false);
            }
            t5h t5hVar = akd.o(uu5Var).g;
            po5 po5Var = po5.A;
            r4h.b(str, leg.H0(pr9Var, 4.0f, 0.0f, 2), akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5h.a(t5hVar, 0L, 0L, po5Var, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var, (i4 & 14) | 48, 24960, 110584);
            uu5 uu5Var4 = uu5Var;
            ayc.k(uu5Var4, ttf.h(pr9Var, 4.0f));
            qg1 qg1Var = xe8.E;
            sr9 sr9VarC0 = bf3.c0(leg.H0(pr9Var, 4.0f, 0.0f, 2), bf3.a0(uu5Var4), false);
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var4, 48);
            int iHashCode3 = Long.hashCode(uu5Var4.U);
            scb scbVarM3 = uu5Var4.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarC0);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var, uu5Var4, xhdVarA);
            tl8.P(e00Var2, uu5Var4, scbVarM3);
            tb2.x(iHashCode3, uu5Var4, e00Var3, uu5Var4);
            tl8.P(e00Var4, uu5Var4, sr9VarF2);
            if (z2 || str2 == null || str2.length() == 0) {
                r0 = 0;
                j = j2;
                uu5Var4.i0(1883380079);
                uu5Var4.r(false);
                uu5Var2 = uu5Var4;
            } else {
                uu5Var4.i0(1882211503);
                String strE0 = ual.e0(R.string.by_user, new Object[]{str2}, uu5Var4);
                t5h t5hVar2 = akd.o(uu5Var4).l;
                long j3 = ((hc2) uu5Var4.k(p6h.g)).i;
                sr9 sr9VarV = ttf.v(pr9Var, 0.0f, 160.0f, 1);
                boolean z5 = ((i4 & 234881024) == 67108864) | ((i4 & 112) == 32);
                Object objT2 = uu5Var4.T();
                if (z5 || objT2 == jy1Var) {
                    objT2 = new hn4((byte) 1, gt5Var, str2);
                    uu5Var4.t0(objT2);
                }
                r0 = 0;
                r4h.b(strE0, ayc.q(sr9VarV, false, null, null, (et5) objT2, 15), j3, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar2, uu5Var4, 0, 24960, 110584);
                uu5 uu5Var5 = uu5Var4;
                if (z) {
                    b3.r(4.0f, 1882805990, uu5Var5, uu5Var5, pr9Var);
                    r4h.b(ual.d0(R.string.vip, uu5Var5), null, fcb.Z(uu5Var5), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(akd.o(uu5Var5).o, 0L, 0L, po5Var, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var5, 0, 0, 131066);
                    uu5 uu5Var6 = uu5Var5;
                    uu5Var6.r(false);
                    uu5Var3 = uu5Var6;
                } else {
                    uu5Var5.i0(1883183663);
                    uu5Var5.r(false);
                    uu5Var3 = uu5Var5;
                }
                j = j2;
                r4h.b(" · ", null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).l, uu5Var, 6, 0, 131066);
                uu5 uu5Var7 = uu5Var;
                uu5Var7.r(false);
                uu5Var2 = uu5Var7;
            }
            i3 = i;
            uu5 uu5Var8 = uu5Var2;
            r4h.b(ez1.H(i3, (i4 >> 9) & 14, uu5Var2), null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var8, 0, 0, 131066);
            ?? r13 = uu5Var8;
            if (str3 == null) {
                r13.i0(1883598504);
                r13.r(r0);
                r7 = str3;
                r11 = r13;
            } else {
                r13.i0(1883598505);
                r4h.b(" · ", null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(r13).l, uu5Var, 6, 0, 131066);
                if (str3.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    ?? r8 = str3;
                    String strValueOf = String.valueOf(r8.charAt(r0));
                    strValueOf.getClass();
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    sb.append((Object) upperCase);
                    sb.append(r8.substring(1));
                    string = sb.toString();
                    r6 = r8;
                } else {
                    String str6 = str3;
                    string = str6;
                    r6 = str6;
                }
                r4h.b(string, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
                ?? r14 = uu5Var;
                r14.r(r0);
                r7 = r6;
                r11 = r14;
            }
            if (str5 == null) {
                r11.i0(1884044656);
                r11.r(r0);
                r12 = r11;
            } else {
                r11.i0(1884044657);
                r4h.b(" · ", null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(r11).l, uu5Var, 6, 0, 131066);
                r4h.b(str5, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
                ?? r15 = uu5Var;
                r15.r(r0);
                r12 = r15;
            }
            r12.r(true);
            r12.r(true);
            r5 = r7;
            r10 = r12;
        } else {
            uu5 uu5Var9 = uu5Var;
            uu5Var9.b0();
            r5 = obj;
            r10 = uu5Var9;
        }
        f0d f0dVarW = r10.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ld(str, str2, z, i3, (String) r5, str4, list, z2, gt5Var, sr9Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0107  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109  */
    public static final void g(final pz7 pz7Var, final boolean z, final boolean z2, final boolean z3, boolean z4, final wv0 wv0Var, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final sr9 sr9Var, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        boolean z5;
        boolean z6;
        boolean z7;
        wh9 wh9Var = pz7Var.b;
        String str = pz7Var.a;
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(-997609021);
        int i2 = (uu5Var.i(pz7Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        int i3 = i2 | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i3 |= uu5Var.h(z4) ? 16384 : 8192;
        }
        int i4 = i3 | (uu5Var.e(wv0Var.ordinal()) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288);
        if ((12582912 & i) == 0) {
            i4 |= uu5Var.i(et5Var2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= uu5Var.i(et5Var3) ? 67108864 : 33554432;
        }
        int i5 = i4 | (uu5Var.g(sr9Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i5 & 1, (i5 & 306783379) != 306783378)) {
            a3g a3gVar = (a3g) uu5Var.k(zc8.a);
            boolean z8 = wh9Var == wh9.w && a3gVar.a && !z4;
            of9 of9Var = (of9) uu5Var.k(pf9.a);
            int iOrdinal = wh9Var.ordinal();
            jsh jshVar = jsh.v;
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    z6 = z4;
                } else if (of9Var.b.get(str) == jshVar) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else if (of9Var.a.get(str) == jshVar) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z9 = a3gVar.d && !z6;
            int i6 = i5 & 14;
            k3b k3bVarL = L(pz7Var, z8, uu5Var);
            String str2 = (String) k3bVarL.q;
            String str3 = (String) k3bVarL.t;
            boolean z10 = z9;
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var2 = (sr9) k3bVarD0.t;
            kpe kpeVarA = fpe.a(str, null, uu5Var, 0, 2);
            sr9 sr9VarK = ttf.f(sr9Var, 1.0f).K(sr9Var2);
            tz6 tz6Var = (tz6) uu5Var.k(pz6.a);
            boolean zI = uu5Var.i(kpeVarA) | ((i5 & 3670016) == 1048576);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new mk4(kpeVarA, et5Var, (byte) 3);
                uu5Var.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var2, (et5) objT, 444), 16.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z11 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z11) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 72.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarT);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            y(pz7Var, z8, kpeVarA.a, uu5Var, i6);
            int i7 = i5 >> 12;
            boolean z12 = z8;
            x(z, z2, z3, et5Var3, xe8.A, uu5Var, 196614 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (57344 & i7), 0);
            int i8 = i6 | ((i5 >> 9) & 112);
            z5 = z4;
            z(pz7Var, z5, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), uu5Var, i8);
            uu5Var.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarH0 = leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 4.0f, 1);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA2 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            t5h t5hVar = akd.o(uu5Var).n;
            long j = akd.n(uu5Var).s;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 0, 24960, 110584);
            uu5 uu5Var3 = uu5Var;
            if (z10) {
                z7 = false;
                uu5Var3.i0(2093308125);
            } else {
                uu5Var3.i0(621713351);
                Double d = pz7Var.i;
                if (d == null || d.doubleValue() <= 0.0d) {
                    d = null;
                }
                if (d == null) {
                    uu5Var3.i0(2093244698);
                    z7 = false;
                } else {
                    z7 = false;
                    uu5Var3.i0(2093244699);
                    fcb.t(d.doubleValue(), wv0Var, null, 0.0f, 0.0f, uu5Var3, i7 & 112);
                    uu5Var3 = uu5Var3;
                }
                uu5Var3.r(z7);
            }
            uu5Var3.r(z7);
            uu5Var3.r(true);
            uu5 uu5Var4 = uu5Var3;
            r4h.b(str2, null, akd.n(uu5Var3).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var3).h, uu5Var4, 1572864, 24960, 110522);
            uu5Var2 = uu5Var4;
            String str4 = pz7Var.h;
            String str5 = (str4 == null || xcg.X0(str4) || z12) ? null : str4;
            if (str5 == null) {
                uu5Var2.i0(-355809139);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-355809138);
                r4h.b(str5, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(uu5Var2).l, uu5Var2, 0, 24960, 110586);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            z5 = z4;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final boolean z13 = z5;
            f0dVarW.d = new ut5() { // from class: d08
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a18.g(pz7Var, z, z2, z3, z13, wv0Var, et5Var, et5Var2, et5Var3, sr9Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void h(int i, uu5 uu5Var, sr9 sr9Var, boolean z) {
        uu5Var.k0(562526317);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i;
        byte b2 = 1;
        if (!uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.b0();
        } else if (z) {
            uu5Var.i0(-740513195);
            uu5Var.r(false);
        } else {
            uu5Var.i0(-740755367);
            sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var, 1.0f), 4.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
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
            B(6, uu5Var, ual.d0(R.string.comments_off, uu5Var));
            uu5Var.r(true);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gu(z, sr9Var, i, b2);
        }
    }

    public static final void i(final String str, final String str2, final et5 et5Var, final boolean z, ea6 ea6Var, final float f, final long j, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final sr9 sr9Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final et5 et5Var5, final boolean z10, final et5 et5Var6, final et5 et5Var7, final et5 et5Var8, final et5 et5Var9, final et5 et5Var10, final boolean z11, final et5 et5Var11, final boolean z12, final et5 et5Var12, uu5 uu5Var, final int i) {
        int i2;
        final ea6 ea6Var2;
        et5 et5Var13;
        uu5 uu5Var2;
        et5 et5Var14;
        ea6 ea6Var3;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        uu5 uu5Var3;
        int i3;
        int i4;
        boolean z13;
        uu5 uu5Var4;
        boolean z14;
        uu5 uu5Var5;
        uu5Var.k0(1578866054);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(ea6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.d(f) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= uu5Var.f(j) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.i(et5Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= uu5Var.i(et5Var4) ? 536870912 : 268435456;
        }
        byte b2 = 6;
        int i5 = 6 | (uu5Var.h(z2) ? ' ' : (char) 16) | (uu5Var.h(z3) ? 256 : 128) | (uu5Var.h(z4) ? 2048 : 1024) | (uu5Var.h(z5) ? 16384 : 8192) | (uu5Var.h(z6) ? 131072 : 65536) | (uu5Var.h(z7) ? 1048576 : 524288) | (uu5Var.h(z8) ? 8388608 : 4194304) | (uu5Var.h(z9) ? 67108864 : 33554432) | (uu5Var.i(et5Var5) ? 536870912 : 268435456);
        int i6 = (uu5Var.h(z10) ? 4 : 2) | (uu5Var.i(et5Var6) ? 32 : 16) | (uu5Var.i(et5Var7) ? 256 : 128) | (uu5Var.i(et5Var8) ? 2048 : 1024) | (uu5Var.i(et5Var9) ? 16384 : 8192) | (uu5Var.i(et5Var10) ? 131072 : 65536) | (uu5Var.h(z11) ? 1048576 : 524288) | (uu5Var.i(et5Var11) ? 8388608 : 4194304) | (uu5Var.h(z12) ? 67108864 : 33554432) | (uu5Var.i(et5Var12) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378) ? false : true)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            sr9 sr9VarX = ttf.x(sr9Var, 3);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new rm5((byte) 28);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarP = ayc.p(sr9VarX, c3aVar, null, false, null, null, (et5) objT2, 28);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarP);
            u03.d.getClass();
            uu5Var.m0();
            boolean z15 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z15) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var4 = akd.y;
            tl8.P(e00Var4, uu5Var, wa9VarC);
            e00 e00Var5 = akd.x;
            tl8.P(e00Var5, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var6 = akd.z;
            tl8.P(e00Var6, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var7 = akd.w;
            tl8.P(e00Var7, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            if (f > 0.0f) {
                uu5Var.i0(1840510443);
                sr9 sr9VarB = yn1.a.b(pr9Var);
                boolean z16 = g86.a;
                int i7 = i2;
                e00Var2 = e00Var5;
                e00Var3 = e00Var6;
                i4 = 0;
                mp7 mp7VarA = a86.a(new d86(0.8f, f, j, j, ((hc2) uu5Var.k(p6h.g)).m));
                boolean z17 = (i7 & 458752) == 131072;
                Object objT3 = uu5Var.T();
                if (z17 || objT3 == jy1Var) {
                    objT3 = new h24(f, (byte) 1);
                    uu5Var5 = uu5Var;
                    uu5Var5.t0(objT3);
                } else {
                    uu5Var5 = uu5Var;
                }
                i3 = i7;
                uu5 uu5Var6 = uu5Var5;
                e00Var = e00Var7;
                ea6Var3 = ea6Var;
                uu5Var3 = uu5Var6;
                tn1.a(0, uu5Var3, n86.g(sr9VarB, ea6Var, mp7VarA, (et5) objT3, j, uu5Var6, ((i7 >> 9) & 112) | ((i7 >> 6) & 57344), 48));
                uu5Var3.r(false);
            } else {
                ea6Var3 = ea6Var;
                e00Var = e00Var7;
                e00Var2 = e00Var5;
                e00Var3 = e00Var6;
                uu5Var3 = uu5Var;
                i3 = i2;
                i4 = 0;
                uu5Var3.i0(1841270594);
                uu5Var3.r(false);
            }
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, i4);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarJ0);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, bo2VarA);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF1);
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 56.0f);
            zk4 zk4Var = n86.a;
            sr9 sr9VarH0 = leg.H0(sr9VarH, ((Boolean) uu5Var3.k(zk4Var)).booleanValue() ? 8.0f : 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
            e00 e00Var8 = e00Var2;
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarH0);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA);
            tl8.P(e00Var8, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF2);
            uu5Var3.i0(1423685631);
            boolean zBooleanValue = ((Boolean) uu5Var3.k(zk4Var)).booleanValue();
            uu5Var3.r(false);
            float f2 = !zBooleanValue ? f : 0.0f;
            int i8 = (i3 >> 9) & 112;
            b(et5Var2, ea6Var3, ul8.N(-1137789800, new pf0(f2, (byte) 10), uu5Var3), uu5Var3, ((i3 >> 21) & 14) | 384 | i8);
            if (((Boolean) uu5Var3.k(zk4Var)).booleanValue()) {
                uu5Var3.i0(1185527816);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                int i9 = i3;
                z13 = true;
                sy1.q(str, str2, et5Var, et5Var3, leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 6.0f, 0.0f, 2), uu5Var3, (i9 & 1022) | ((i9 >> 15) & 7168));
                uu5Var3.r(false);
                uu5Var4 = uu5Var3;
            } else {
                z13 = true;
                uu5Var3.i0(1186017802);
                t5h t5hVarA = t5h.a(((pl8) uu5Var3.k(sl8.a)).b.h, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16769023);
                po5 po5Var = po5.z;
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                uu5 uu5Var7 = uu5Var3;
                r4h.b(str, h8e.k(leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 8.0f, 0.0f, 2), f), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVarA, uu5Var7, (i3 & 14) | 1572864, 24960, 110524);
                uu5Var4 = uu5Var7;
                uu5Var4.r(false);
            }
            if (z2) {
                uu5Var4.i0(1187034168);
                if (z5) {
                    uu5Var4.i0(1186848974);
                    b(et5Var7, ea6Var3, ul8.N(-1596410037, new pf0(f2, (byte) 5), uu5Var4), uu5Var4, ((i6 >> 6) & 14) | 384 | i8);
                    uu5Var4.r(false);
                    et5Var14 = et5Var4;
                    et5Var13 = et5Var12;
                    uu5Var2 = uu5Var4;
                    z14 = false;
                } else {
                    uu5Var4.i0(1188011908);
                    Object objT4 = uu5Var4.T();
                    if (objT4 == jy1Var) {
                        objT4 = tl8.B(Boolean.FALSE);
                        uu5Var4.t0(objT4);
                    }
                    final e4a e4aVar = (e4a) objT4;
                    wa9 wa9VarC2 = tn1.c(rg1Var, false);
                    int iHashCode4 = Long.hashCode(uu5Var4.U);
                    scb scbVarM4 = uu5Var4.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var4, pr9Var);
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(e00Var4, uu5Var4, wa9VarC2);
                    tl8.P(e00Var8, uu5Var4, scbVarM4);
                    tb2.x(iHashCode4, uu5Var4, e00Var3, uu5Var4);
                    tl8.P(e00Var, uu5Var4, sr9VarF3);
                    Object objT5 = uu5Var4.T();
                    if (objT5 == jy1Var) {
                        objT5 = new ss5(e4aVar, (byte) 14);
                        uu5Var4.t0(objT5);
                    }
                    b((et5) objT5, ea6Var, ul8.N(-729778916, new pf0(f2, b2), uu5Var4), uu5Var4, i8 | 390);
                    boolean zBooleanValue2 = ((Boolean) e4aVar.getValue()).booleanValue();
                    Object objT6 = uu5Var4.T();
                    if (objT6 == jy1Var) {
                        objT6 = new ss5(e4aVar, (byte) 15);
                        uu5Var4.t0(objT6);
                    }
                    et5 et5Var15 = (et5) objT6;
                    vt5 vt5Var = new vt5() { // from class: tz7
                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            jy1 jy1Var2;
                            uu5 uu5Var8 = (uu5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((do2) obj).getClass();
                            if (uu5Var8.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                boolean z18 = z12;
                                e4a e4aVar2 = e4aVar;
                                jy1 jy1Var3 = a13.a;
                                if (z18) {
                                    uu5Var8.i0(1816910556);
                                    cz2 cz2Var = dok.P;
                                    et5 et5Var16 = et5Var12;
                                    boolean zG = uu5Var8.g(et5Var16);
                                    Object objT7 = uu5Var8.T();
                                    if (zG || objT7 == jy1Var3) {
                                        objT7 = new pa0(et5Var16, e4aVar2, (byte) 10);
                                        uu5Var8.t0(objT7);
                                    }
                                    jy1Var2 = jy1Var3;
                                    o7g.o(cz2Var, (et5) objT7, null, dok.Q, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    jy1Var2 = jy1Var3;
                                    uu5Var8.i0(1817449677);
                                    uu5Var8.r(false);
                                }
                                if (z10) {
                                    uu5Var8.i0(1817521287);
                                    cz2 cz2Var2 = dok.R;
                                    et5 et5Var17 = et5Var6;
                                    boolean zG2 = uu5Var8.g(et5Var17);
                                    Object objT8 = uu5Var8.T();
                                    if (zG2 || objT8 == jy1Var2) {
                                        objT8 = new pa0(et5Var17, e4aVar2, (byte) 12);
                                        uu5Var8.t0(objT8);
                                    }
                                    o7g.o(cz2Var2, (et5) objT8, null, dok.S, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1818080589);
                                    uu5Var8.r(false);
                                }
                                if (z7) {
                                    uu5Var8.i0(1818145627);
                                    cz2 cz2Var3 = dok.T;
                                    et5 et5Var18 = et5Var9;
                                    boolean zG3 = uu5Var8.g(et5Var18);
                                    Object objT9 = uu5Var8.T();
                                    if (zG3 || objT9 == jy1Var2) {
                                        objT9 = new pa0(et5Var18, e4aVar2, (byte) 13);
                                        uu5Var8.t0(objT9);
                                    }
                                    o7g.o(cz2Var3, (et5) objT9, null, dok.U, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1818685709);
                                    uu5Var8.r(false);
                                }
                                if (z6) {
                                    uu5Var8.i0(1818751584);
                                    cz2 cz2Var4 = dok.V;
                                    et5 et5Var19 = et5Var8;
                                    boolean zG4 = uu5Var8.g(et5Var19);
                                    Object objT10 = uu5Var8.T();
                                    if (zG4 || objT10 == jy1Var2) {
                                        objT10 = new pa0(et5Var19, e4aVar2, (byte) 14);
                                        uu5Var8.t0(objT10);
                                    }
                                    o7g.o(cz2Var4, (et5) objT10, null, dok.W, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1819286861);
                                    uu5Var8.r(false);
                                }
                                if (z8) {
                                    uu5Var8.i0(1819364392);
                                    cz2 cz2VarN = ul8.N(-46676432, new x10((byte) 9, z9), uu5Var8);
                                    et5 et5Var20 = et5Var5;
                                    boolean zG5 = uu5Var8.g(et5Var20);
                                    Object objT11 = uu5Var8.T();
                                    if (zG5 || objT11 == jy1Var2) {
                                        objT11 = new pa0(et5Var20, e4aVar2, (byte) 15);
                                        uu5Var8.t0(objT11);
                                    }
                                    o7g.o(cz2VarN, (et5) objT11, null, dok.X, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1820045741);
                                    uu5Var8.r(false);
                                }
                                if (z3) {
                                    uu5Var8.i0(1820113476);
                                    cz2 cz2Var5 = dok.Y;
                                    et5 et5Var21 = et5Var7;
                                    boolean zG6 = uu5Var8.g(et5Var21);
                                    Object objT12 = uu5Var8.T();
                                    if (zG6 || objT12 == jy1Var2) {
                                        objT12 = new pa0(et5Var21, e4aVar2, (byte) 16);
                                        uu5Var8.t0(objT12);
                                    }
                                    o7g.o(cz2Var5, (et5) objT12, null, dok.Z, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1820644909);
                                    uu5Var8.r(false);
                                }
                                if (z4) {
                                    uu5Var8.i0(1820710164);
                                    cz2 cz2Var6 = dok.a0;
                                    et5 et5Var22 = et5Var10;
                                    boolean zG7 = uu5Var8.g(et5Var22);
                                    Object objT13 = uu5Var8.T();
                                    if (zG7 || objT13 == jy1Var2) {
                                        objT13 = new pa0(et5Var22, e4aVar2, (byte) 17);
                                        uu5Var8.t0(objT13);
                                    }
                                    o7g.o(cz2Var6, (et5) objT13, null, dok.b0, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1821256973);
                                    uu5Var8.r(false);
                                }
                                if (z11) {
                                    uu5Var8.i0(1821325390);
                                    long j2 = ((pl8) uu5Var8.k(sl8.a)).a.w;
                                    cz2 cz2VarN2 = ul8.N(2008039437, new e11(j2, (byte) 3), uu5Var8);
                                    et5 et5Var23 = et5Var11;
                                    boolean zG8 = uu5Var8.g(et5Var23);
                                    Object objT14 = uu5Var8.T();
                                    if (zG8 || objT14 == jy1Var2) {
                                        objT14 = new pa0(et5Var23, e4aVar2, (byte) 18);
                                        uu5Var8.t0(objT14);
                                    }
                                    o7g.o(cz2VarN2, (et5) objT14, null, ul8.N(-1880620374, new e11(j2, (byte) 2), uu5Var8), null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1821970221);
                                    uu5Var8.r(false);
                                }
                                if (z) {
                                    uu5Var8.i0(1822037739);
                                    cz2 cz2Var7 = dok.c0;
                                    et5 et5Var24 = et5Var4;
                                    boolean zG9 = uu5Var8.g(et5Var24);
                                    Object objT15 = uu5Var8.T();
                                    if (zG9 || objT15 == jy1Var2) {
                                        objT15 = new pa0(et5Var24, e4aVar2, (byte) 11);
                                        uu5Var8.t0(objT15);
                                    }
                                    o7g.o(cz2Var7, (et5) objT15, null, dok.d0, null, false, null, null, uu5Var8, 3078, 500);
                                    uu5Var8.r(false);
                                } else {
                                    uu5Var8.i0(1822562445);
                                    uu5Var8.r(false);
                                }
                            } else {
                                uu5Var8.b0();
                            }
                            return woi.a;
                        }
                    };
                    et5Var13 = et5Var12;
                    et5Var14 = et5Var4;
                    uu5Var2 = uu5Var;
                    cz1.e(zBooleanValue2, et5Var15, null, 0L, ul8.N(-1166273995, vt5Var, uu5Var2), uu5Var2, 24624);
                    z13 = true;
                    uu5Var2.r(true);
                    z14 = false;
                    uu5Var2.r(false);
                }
                uu5Var2.r(z14);
                ea6Var2 = ea6Var;
            } else {
                et5Var14 = et5Var4;
                et5Var13 = et5Var12;
                uu5Var2 = uu5Var4;
                uu5Var2.i0(1194944190);
                if (z12) {
                    uu5Var2.i0(1195047761);
                    ea6Var2 = ea6Var;
                    b(et5Var13, ea6Var2, ul8.N(1093284706, new pf0(f2, (byte) 7), uu5Var2), uu5Var2, ((i6 >> 27) & 14) | 384 | i8);
                    uu5Var2.r(false);
                } else {
                    ea6Var2 = ea6Var;
                    uu5Var2.i0(1195919388);
                    uu5Var2.r(false);
                }
                if (z) {
                    uu5Var2.i0(1424053401);
                    b(et5Var14, ea6Var2, ul8.N(1459327435, new pf0(f2, (byte) 8), uu5Var2), uu5Var2, ((i3 >> 27) & 14) | 384 | i8);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1196738780);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            }
            lra.x(uu5Var2, z13, z13, z13);
        } else {
            ea6Var2 = ea6Var;
            et5Var13 = et5Var12;
            uu5Var2 = uu5Var;
            et5Var14 = et5Var4;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final et5 et5Var16 = et5Var14;
            final et5 et5Var17 = et5Var13;
            f0dVarW.d = new ut5() { // from class: uz7
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    a18.i(str, str2, et5Var, z, ea6Var2, f, j, et5Var2, et5Var3, et5Var16, sr9Var, z2, z3, z4, z5, z6, z7, z8, z9, et5Var5, z10, et5Var6, et5Var7, et5Var8, et5Var9, et5Var10, z11, et5Var11, z12, et5Var17, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void j(e4a e4aVar, boolean z) {
        e4aVar.setValue(Boolean.valueOf(z));
    }

    public static final void k(final z68 z68Var, final d18 d18Var, final ea6 ea6Var, final int i, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, uu5 uu5Var, final int i2) {
        z68 z68Var2;
        ea6 ea6Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5 uu5Var2;
        boolean z;
        uu5Var.k0(991486645);
        int i3 = i2 | (uu5Var.e(z68Var.ordinal()) ? 4 : 2) | (uu5Var.g(d18Var) ? 32 : 16) | (uu5Var.g(ea6Var) ? 256 : 128) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(gt5Var2) ? 131072 : 65536) | (uu5Var.i(gt5Var3) ? 1048576 : 524288) | (uu5Var.i(et5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 67108864 : 33554432) | (uu5Var.i(et5Var3) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, (i3 & 306783379) != 306783378)) {
            final mx6 mx6Var = (mx6) d18Var.g.get(z68Var);
            if (mx6Var == null) {
                uu5Var.i0(888964826);
                if (d18Var.i.contains(z68Var)) {
                    uu5Var.i0(888999980);
                    z = false;
                    dr4.c(null, et5Var2, null, null, false, null, null, uu5Var, ((i3 >> 21) & 112) | 196614, 220);
                    uu5Var.r(false);
                } else {
                    z = false;
                    uu5Var.i0(889100637);
                    e(0, uu5Var);
                    uu5Var.r(false);
                }
                uu5Var.r(z);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(z68Var, d18Var, ea6Var, i, gt5Var, gt5Var2, gt5Var3, et5Var, et5Var2, et5Var3, i2, b2) { // from class: e08
                    public final /* synthetic */ et5 A;
                    public final /* synthetic */ et5 B;
                    public final /* synthetic */ et5 C;
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ z68 t;
                    public final /* synthetic */ d18 u;
                    public final /* synthetic */ ea6 v;
                    public final /* synthetic */ int w;
                    public final /* synthetic */ gt5 x;
                    public final /* synthetic */ gt5 y;
                    public final /* synthetic */ gt5 z;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                a18.k(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                a18.k(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                z68Var2 = z68Var;
                ea6Var2 = ea6Var;
                uu5Var.i0(889167597);
                uu5Var.r(false);
                Object[] objArr = {z68Var2, d18Var.r, d18Var.s};
                pq6 pq6Var = ml7.u;
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = new rm5((byte) 29);
                    uu5Var.t0(objT);
                }
                ml7 ml7Var = (ml7) bf3.Y(objArr, pq6Var, (et5) objT, uu5Var, 384);
                boolean z2 = z68Var2 == d18Var.o;
                Object[] objArr2 = new Object[0];
                int i4 = i3 & 112;
                boolean zH = uu5Var.h(z2) | (i4 == 32);
                Object objT2 = uu5Var.T();
                if (zH || objT2 == jy1Var) {
                    objT2 = new se1(z2, d18Var, (byte) 5);
                    uu5Var.t0(objT2);
                }
                final boolean z3 = z2;
                v76.f(ml7Var, 12, objArr2, (et5) objT2, et5Var, uu5Var, ((i3 >> 9) & 57344) | 48, 0);
                final boolean z4 = d18Var.q;
                final int i5 = z4 ? 1 : i;
                v56 v56Var = new v56(i5);
                sr9 sr9VarB = d26.B(ttf.d(pr9.q, 1.0f), ea6Var2, 0.0f, 6);
                s1b s1bVarM = z4 ? leg.M(0.0f, 0.0f, 0.0f, 32.0f, 7) : new s1b(12.0f, 8.0f, 12.0f, 32.0f);
                ee0 ee0Var = new ee0(8.0f, true, new ds());
                ee0 ee0Var2 = new ee0(z4 ? 0.0f : 12.0f, true, new ds());
                boolean zI = uu5Var.i(mx6Var) | uu5Var.e(i5) | (i4 == 32) | ((i3 & 1879048192) == 536870912) | uu5Var.h(z4) | ((i3 & 57344) == 16384) | ((i3 & 458752) == 131072) | ((i3 & 3670016) == 1048576) | uu5Var.h(z3);
                Object objT3 = uu5Var.T();
                if (zI || objT3 == jy1Var) {
                    uu5Var2 = uu5Var;
                    gt5 gt5Var4 = new gt5() { // from class: f08
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            nk7 nk7Var = (nk7) obj;
                            nk7Var.getClass();
                            mx6 mx6Var2 = mx6Var;
                            k0 k0Var = (k0) mx6Var2;
                            boolean zIsEmpty = k0Var.isEmpty();
                            d18 d18Var2 = d18Var;
                            int i6 = i5;
                            if (zIsEmpty) {
                                nk7.s0(nk7Var, null, new ss(i6, (byte) 22), new cz2(1382052103, true, new k08((Object) d18Var2, (Object) et5Var3, (byte) 0)), 5);
                            }
                            nk7Var.t0(k0Var.b(), new gl5(new rw7((byte) 3), mx6Var2, (byte) 12), null, new h6(mx6Var2, (byte) 23), new cz2(-1117249557, true, new y08(mx6Var2, z4, d18Var2, gt5Var, gt5Var2, gt5Var3)));
                            if (z3 && d18Var2.x) {
                                nk7.s0(nk7Var, null, new ss(i6, (byte) 23), dok.K, 5);
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2.t0(gt5Var4);
                    objT3 = gt5Var4;
                } else {
                    uu5Var2 = uu5Var;
                }
                jn4.n(v56Var, sr9VarB, ml7Var, s1bVarM, ee0Var2, ee0Var, null, false, null, null, (gt5) objT3, uu5Var2, 1572864, 1936);
            }
            f0dVarW.d = ut5Var;
        }
        z68Var2 = z68Var;
        ea6Var2 = ea6Var;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final z68 z68Var3 = z68Var2;
            final ea6 ea6Var3 = ea6Var2;
            ut5Var = new ut5(z68Var3, d18Var, ea6Var3, i, gt5Var, gt5Var2, gt5Var3, et5Var, et5Var2, et5Var3, i2, b3) { // from class: e08
                public final /* synthetic */ et5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ byte q;
                public final /* synthetic */ z68 t;
                public final /* synthetic */ d18 u;
                public final /* synthetic */ ea6 v;
                public final /* synthetic */ int w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ gt5 y;
                public final /* synthetic */ gt5 z;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            a18.k(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            a18.k(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void l(final d18 d18Var, final wj2 wj2Var, final ea6 ea6Var, final float f, final int i, final gt5 gt5Var, final ut5 ut5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, final et5 et5Var6, final gt5 gt5Var5, final et5 et5Var7, final gt5 gt5Var6, et5 et5Var8, final et5 et5Var9, uu5 uu5Var, final int i2) {
        uu5 uu5Var2;
        qx3 qx3Var;
        e4a e4aVar;
        mx6 mx6Var;
        s8a s8aVar;
        d18 d18Var2;
        boolean z;
        uu5 uu5Var3;
        boolean z2;
        uu5 uu5Var4;
        boolean z3;
        e28 e28Var;
        boolean z4;
        String str;
        uu5 uu5Var5;
        boolean z5;
        et5 et5Var10 = et5Var8;
        uu5Var.k0(-695184307);
        int i3 = i2 | (uu5Var.g(d18Var) ? 4 : 2) | (uu5Var.g(wj2Var) ? 32 : 16) | (uu5Var.g(ea6Var) ? 256 : 128) | (uu5Var.d(f) ? 2048 : 1024) | (uu5Var.e(i) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(ut5Var) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.i(gt5Var3) ? 67108864 : 33554432) | (uu5Var.i(gt5Var4) ? 536870912 : 268435456);
        int i4 = 54 | (uu5Var.i(et5Var3) ? 256 : 128) | (uu5Var.i(et5Var4) ? 2048 : 1024) | (uu5Var.i(et5Var5) ? 16384 : 8192) | (uu5Var.i(et5Var6) ? 131072 : 65536) | (uu5Var.i(gt5Var5) ? 1048576 : 524288) | (uu5Var.i(et5Var7) ? 8388608 : 4194304) | (uu5Var.i(gt5Var6) ? 67108864 : 33554432) | (uu5Var.i(et5Var10) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && ((uu5Var.i(et5Var9) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            mx6 mx6Var2 = d18Var.f;
            tdb tdbVar = d18Var.g;
            z68 z68Var = d18Var.o;
            e28 e28Var2 = d18Var.a;
            e4a e4aVarN = tl8.N(mx6Var2, uu5Var);
            wch wchVarA0 = h6e.A0(ech.x, false, false, null, uu5Var, 6, 14);
            int iIndexOf = ((mx6) e4aVarN.getValue()).indexOf(z68Var);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            boolean zG = uu5Var.g(e4aVarN);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new ss5(e4aVarN, (byte) 16);
                uu5Var.t0(objT);
            }
            qx3 qx3VarB = w2b.b(iIndexOf, (et5) objT, uu5Var, 0, 2);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            boolean zG2 = uu5Var.g(qx3VarB) | uu5Var.g(e4aVarN) | ((i3 & 1879048192) == 536870912);
            Object objT3 = uu5Var.T();
            ja3 ja3Var = null;
            if (zG2 || objT3 == jy1Var) {
                objT3 = new a75(qx3VarB, gt5Var4, e4aVarN, ja3Var, (byte) 1);
                qx3Var = qx3VarB;
                e4aVar = e4aVarN;
                uu5Var.t0(objT3);
            } else {
                qx3Var = qx3VarB;
                e4aVar = e4aVarN;
            }
            jn4.h((ut5) objT3, uu5Var, qx3Var);
            mx6 mx6Var3 = d18Var.f;
            boolean zG3 = uu5Var.g(e4aVar) | ((i3 & 14) == 4) | uu5Var.g(qx3Var);
            Object objT4 = uu5Var.T();
            if (zG3 || objT4 == jy1Var) {
                mx6Var = mx6Var3;
                it7 it7Var = new it7(d18Var, qx3Var, e4aVar, null, (byte) 3);
                s8aVar = null;
                uu5Var.t0(it7Var);
                objT4 = it7Var;
            } else {
                mx6Var = mx6Var3;
                s8aVar = null;
            }
            jn4.i(z68Var, mx6Var, (ut5) objT4, uu5Var);
            boolean zG4 = uu5Var.g(tdbVar);
            Object objT5 = uu5Var.T();
            Object obj = objT5;
            if (zG4 || objT5 == jy1Var) {
                Iterable iterable = (List) tdbVar.get(z68.q);
                if (iterable == null) {
                    iterable = mp4.q;
                }
                List<pz7> listQ1 = ql2.q1(iterable, 4);
                ArrayList arrayList = new ArrayList(rl2.t0(listQ1, 10));
                for (pz7 pz7Var : listQ1) {
                    arrayList.add(new rqb(pz7Var.b, pz7Var.p, pz7Var.f, pz7Var.a));
                }
                uu5Var.t0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarL = e77.L(ttf.d(pr9Var, 1.0f), wj2Var, s8aVar);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarL);
            u03.d.getClass();
            uu5Var.m0();
            boolean z6 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z6) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            bvc.p(f, -2106390977, uu5Var, uu5Var, pr9Var);
            sr9 sr9VarJ = qt.J(dtk.h(pr9Var), new t6((Object) wj2Var, (byte) 5));
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (e28Var2 != null) {
                uu5Var.i0(1619245478);
                String str2 = e28Var2.d;
                String str3 = e28Var2.k;
                boolean z7 = e28Var2.m;
                int i5 = e28Var2.h;
                String str4 = e28Var2.f;
                String str5 = e28Var2.o;
                boolean zE = d18Var.e();
                boolean zI = ((i3 & 458752) == 131072) | uu5Var.i(e28Var2);
                Object objT6 = uu5Var.T();
                if (zI || objT6 == jy1Var) {
                    objT6 = new fu6(gt5Var, e28Var2, (byte) 12);
                    uu5Var.t0(objT6);
                }
                f(str2, str3, z7, i5, str4, str5, list, zE, (gt5) objT6, leg.H0(pr9Var, 12.0f, 0.0f, 2), uu5Var, 805306368);
                boolean z8 = d18Var.j0 && e28Var2.s;
                j38 j38Var = e28Var2.x;
                if (j38Var == null) {
                    uu5Var.i0(1619866004);
                    z3 = false;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1619866005);
                    String str6 = e28Var2.g;
                    uh7.a(j38Var, (str6 == null || xcg.X0(str6)) ? null : et5Var6, leg.H0(pr9Var, 12.0f, 0.0f, 2), uu5Var, 384);
                    z3 = false;
                    uu5Var.r(false);
                }
                if (d18Var.e()) {
                    uu5Var.i0(1620338569);
                    uu5Var.r(z3);
                } else {
                    uu5Var.i0(1620203068);
                    h(48, uu5Var, leg.H0(pr9Var, 12.0f, 0.0f, 2), z8);
                    uu5Var.r(z3);
                }
                boolean z9 = d18Var.i0 && !d18Var.e() && e28Var2.z;
                if (e28Var2.b == null || !(z9 || z8 || d18Var.X)) {
                    e28Var = e28Var2;
                    z4 = false;
                    str = null;
                    uu5Var.i0(1622364233);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1620783388);
                    str = null;
                    e28Var = e28Var2;
                    ick.c(n86.d.a(n86.m(ea6Var, uu5Var)), ul8.N(1399466150, new ms3(d18Var, z8, z9, et5Var4, e28Var2, ut5Var, et5Var5), uu5Var), uu5Var, 56);
                    z4 = false;
                    uu5Var.r(false);
                }
                if (d18Var2.e()) {
                    uu5Var.i0(1622537802);
                    n58 n58Var = d18Var.F;
                    if (n58Var == null) {
                        uu5Var.i0(1622572614);
                        uu5Var.r(z4);
                    } else {
                        uu5Var.i0(1622572615);
                        xg7.k(n58Var, et5Var2, leg.H0(pr9Var, 16.0f, 0.0f, 2), uu5Var, 432);
                        uu5Var.r(z4);
                    }
                    h6e.T(wchVarA0, null, 0.0f, null, uu5Var, 0, 14);
                    uu5 uu5Var6 = uu5Var;
                    uu5Var6.r(z4);
                    uu5Var5 = uu5Var6;
                } else {
                    uu5 uu5Var7 = uu5Var;
                    uu5Var7.i0(1622905865);
                    uu5Var7.r(z4);
                    uu5Var5 = uu5Var7;
                }
                if (d18Var2.e()) {
                    z5 = false;
                    uu5Var5.i0(1623201481);
                    uu5Var5.r(false);
                } else {
                    uu5Var5.i0(-1056023196);
                    String str7 = e28Var.e;
                    if (str7 == null || xcg.X0(str7)) {
                        str7 = str;
                    }
                    if (str7 == null) {
                        uu5Var5.i0(1623019293);
                        z5 = false;
                        uu5Var5.r(false);
                    } else {
                        z5 = false;
                        uu5Var5.i0(1623019294);
                        c(str7, leg.H0(pr9Var, 12.0f, 0.0f, 2), uu5Var5, 48, 0);
                        uu5Var5.r(false);
                    }
                    uu5Var5.r(z5);
                }
                uu5Var5.r(z5);
                et5Var10 = et5Var8;
                z = z5;
                uu5Var3 = uu5Var5;
            } else {
                uu5 uu5Var8 = uu5Var;
                jy1Var = jy1Var;
                d18Var2 = d18Var;
                if (d18Var2.R) {
                    uu5Var8.i0(1623250368);
                    et5Var10 = et5Var8;
                    w(et5Var10, leg.H0(pr9Var, 12.0f, 0.0f, 2), uu5Var8, ((i4 >> 27) & 14) | 48);
                    z = false;
                    uu5Var8.r(false);
                    uu5Var3 = uu5Var8;
                } else {
                    et5Var10 = et5Var8;
                    z = false;
                    uu5Var8.i0(1623474281);
                    uu5Var8.r(false);
                    uu5Var3 = uu5Var8;
                }
            }
            uu5Var3.r(true);
            String str8 = d18Var2.Y;
            if (str8 == null) {
                uu5Var3.i0(-2101914238);
                uu5Var3.r(z);
                final e4a e4aVar2 = e4aVar;
                ick.c(m26.a.a(uu5Var3.k(n86.a)), ul8.N(217481091, new t34((Object) d18Var2, (Object) qx3Var, (Object) hc3Var, (Object) e4aVar2, (Object) et5Var, (Object) et5Var2, (Object) et5Var3, (byte) 5), uu5Var), uu5Var, 56);
                sr9 sr9VarF = ttf.f(new xj7(1.0f, true), 1.0f);
                boolean zG5 = uu5Var.g(e4aVar2);
                Object objT7 = uu5Var.T();
                if (zG5 || objT7 == jy1Var) {
                    objT7 = new vj3(e4aVar2, (byte) 16);
                    uu5Var.t0(objT7);
                }
                z2 = true;
                e77.d(qx3Var, sr9VarF, null, null, 0, 0.0f, null, null, false, (gt5) objT7, null, null, null, null, ul8.N(-1866715357, new wt5() { // from class: xz7
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        int iIntValue = ((Integer) obj3).intValue();
                        uu5 uu5Var9 = (uu5) obj4;
                        int iIntValue2 = ((Integer) obj5).intValue();
                        ((l2b) obj2).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= uu5Var9.e(iIntValue) ? 32 : 16;
                        }
                        boolean zY = uu5Var9.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144);
                        woi woiVar = woi.a;
                        if (!zY) {
                            uu5Var9.b0();
                            return woiVar;
                        }
                        z68 z68Var2 = (z68) ql2.N0(iIntValue, (mx6) e4aVar2.getValue());
                        if (z68Var2 == null) {
                            return woiVar;
                        }
                        gt5 gt5Var7 = gt5Var6;
                        boolean zG6 = uu5Var9.g(gt5Var7) | uu5Var9.e(z68Var2.ordinal());
                        Object objT8 = uu5Var9.T();
                        if (zG6 || objT8 == a13.a) {
                            objT8 = new ik5(gt5Var7, z68Var2, (byte) 17);
                            uu5Var9.t0(objT8);
                        }
                        a18.k(z68Var2, d18Var, ea6Var, i, gt5Var2, gt5Var3, gt5Var5, et5Var7, (et5) objT8, et5Var9, uu5Var9, 0);
                        return woiVar;
                    }
                }, uu5Var), uu5Var, 0, 196608, 31740);
                uu5 uu5Var9 = uu5Var;
                uu5Var9.r(z);
                uu5Var4 = uu5Var9;
            } else {
                uu5 uu5Var10 = uu5Var3;
                boolean z10 = z;
                z2 = true;
                uu5Var10.i0(-2101914237);
                uh7.n(48, uu5Var10, ttf.f(pr9Var, 1.0f), wj7.L(str8, uu5Var10));
                uu5Var10.r(z10);
                uu5Var10.r(z10);
                uu5Var4 = uu5Var10;
            }
            uu5Var4.r(z2);
            uu5Var2 = uu5Var4;
        } else {
            uu5 uu5Var11 = uu5Var;
            uu5Var11.b0();
            uu5Var2 = uu5Var11;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final et5 et5Var11 = et5Var10;
            f0dVarW.d = new ut5(wj2Var, ea6Var, f, i, gt5Var, ut5Var, gt5Var2, gt5Var3, gt5Var4, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, gt5Var5, et5Var7, gt5Var6, et5Var11, et5Var9, i2) { // from class: yz7
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ et5 H;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ et5 J;
                public final /* synthetic */ gt5 K;
                public final /* synthetic */ et5 L;
                public final /* synthetic */ et5 M;
                public final /* synthetic */ wj2 t;
                public final /* synthetic */ ea6 u;
                public final /* synthetic */ float v;
                public final /* synthetic */ int w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ ut5 y;
                public final /* synthetic */ gt5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1);
                    a18.l(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 68201. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void m(defpackage.d28 r98, defpackage.et5 r99, defpackage.ut5 r100, defpackage.ut5 r101, defpackage.vt5 r102, defpackage.ut5 r103, defpackage.gt5 r104, defpackage.ut5 r105, defpackage.vt5 r106, defpackage.xt5 r107, defpackage.wt5 r108, defpackage.wt5 r109, defpackage.gt5 r110, defpackage.gt5 r111, defpackage.gt5 r112, defpackage.gt5 r113, defpackage.uu5 r114, int r115) {
        /*
            Method dump skipped, instruction units count: 6820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a18.m(d28, et5, ut5, ut5, vt5, ut5, gt5, ut5, vt5, xt5, wt5, wt5, gt5, gt5, gt5, gt5, uu5, int):void");
    }

    public static final v82 n(e4a e4aVar) {
        return (v82) e4aVar.getValue();
    }

    public static final boolean o(e4a e4aVar) {
        return ((Boolean) e4aVar.getValue()).booleanValue();
    }

    public static final boolean p(e4a e4aVar) {
        return ((Boolean) e4aVar.getValue()).booleanValue();
    }

    public static final float q(zz zzVar) {
        return ((Number) zzVar.getValue()).floatValue();
    }

    public static final pgb r(e4a e4aVar) {
        return (pgb) e4aVar.getValue();
    }

    public static final d18 s(e4a e4aVar) {
        return (d18) e4aVar.getValue();
    }

    public static final ix4 t(e4a e4aVar) {
        return (ix4) e4aVar.getValue();
    }

    public static final void u(float f, int i, uu5 uu5Var) {
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        qg1 qg1Var = xe8.D;
        uu5Var.k0(397379586);
        int i2 = i | (uu5Var.d(f) ? 4 : 2);
        boolean z = true;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            int iE = v8k.e(uu5Var);
            pr9 pr9Var = pr9.q;
            int i3 = iE;
            pr9 pr9Var2 = pr9Var;
            sr9 sr9VarH0 = leg.H0(leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13), 12.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.h(ttf.f(pr9Var2, 1.0f), 220.0f))));
            tn1.a(0, uu5Var, ere.g(uu5Var, dtk.g(ttf.h(ttf.f(pr9Var2, 0.55f), 20.0f), khd.b(6.0f))));
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, xhdVarA);
            tl8.P(e00Var3, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF1);
            uu5Var.i0(-1996884052);
            for (int i4 = 0; i4 < 3; i4++) {
                tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(20.0f, 20.0f, 20.0f, 20.0f, ttf.h(new xj7(1.0f, true), 40.0f))));
            }
            uu5Var.r(false);
            uu5Var.r(true);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var2);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, xhdVarA2);
            tl8.P(e00Var3, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF2);
            uu5Var.i0(1874977317);
            for (int i5 = 0; i5 < 3; i5++) {
                tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.h(ttf.t(pr9Var2, 72.0f), 32.0f))));
            }
            uu5Var.r(false);
            uu5Var.r(true);
            uu5Var.i0(712281558);
            int i6 = 0;
            while (i6 < 2) {
                ee0 ee0Var2 = new ee0(8.0f, z, new ds());
                sr9 sr9VarF3 = ttf.f(pr9Var2, 1.0f);
                xhd xhdVarA3 = uhd.a(ee0Var2, qg1Var, uu5Var, 6);
                pr9 pr9Var3 = pr9Var2;
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarF3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA3);
                tl8.P(e00Var3, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF4);
                uu5Var.i0(632843460);
                int i7 = i3;
                for (int i8 = 0; i8 < i7; i8++) {
                    tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.6666667f, new xj7(1.0f, true), false))));
                }
                z = true;
                uu5Var.r(false);
                uu5Var.r(true);
                i6++;
                i3 = i7;
                pr9Var2 = pr9Var3;
            }
            uu5Var.r(false);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pf0(f, i, (byte) 9);
        }
    }

    public static final void v(c18 c18Var, b18 b18Var, mx6 mx6Var, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(2089552379);
        int i2 = i | (uu5Var.e(c18Var.ordinal()) ? 4 : 2) | (uu5Var.e(b18Var.ordinal()) ? 32 : 16) | (uu5Var.g(mx6Var) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(1988778516, new wz7(mx6Var, c18Var, b18Var, gt5Var, et5Var, (byte) 0), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0(c18Var, b18Var, mx6Var, gt5Var, et5Var, et5Var2, i);
        }
    }

    public static final void w(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1867166104);
        int i2 = i | (uu5Var2.i(et5Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String strD0 = ual.d0(R.string.error_generic, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, new xj7(1.0f, true), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 0, 0, 131064);
            uu5Var2 = uu5Var;
            rpe.y(et5Var, null, false, null, null, null, dok.j0, uu5Var2, (i2 & 14) | 805306368, 510);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xf(et5Var, sr9Var, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    /* JADX WARN: Code duplicated, block: B:71:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x014f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0155  */
    /* JADX WARN: Code duplicated, block: B:77:0x0159  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x020b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0244  */
    /* JADX WARN: Code duplicated, block: B:89:0x0259  */
    /* JADX WARN: Code duplicated, block: B:91:0x0299  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void x(final boolean z, final boolean z2, final boolean z3, final et5 et5Var, rg1 rg1Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        rg1 rg1Var2;
        boolean z4;
        final rg1 rg1Var3;
        f0d f0dVarW;
        rg1 rg1Var4;
        pr9 pr9Var;
        rg1 rg1Var5;
        boolean z5;
        boolean z6;
        pr9 pr9Var2;
        long jC;
        jw6 jw6VarB;
        int i4;
        long jC2;
        uu5Var.k0(497112071);
        int i5 = i & 6;
        yn1 yn1Var = yn1.a;
        if (i5 == 0) {
            i3 = (uu5Var.g(yn1Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.h(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                rg1Var2 = rg1Var;
                i3 |= uu5Var.g(rg1Var2) ? 131072 : 65536;
            }
            if ((74899 & i3) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i3 & 1, z4)) {
                if (i6 != 0) {
                    rg1Var4 = xe8.u;
                } else {
                    rg1Var4 = rg1Var2;
                }
                pr9Var = pr9.q;
                if (z2) {
                    uu5Var.i0(418724011);
                    if (z3) {
                        uu5Var.i0(418717408);
                        tn1.a(0, uu5Var, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, yn1Var.b(pr9Var)), wl2.c(0.35f, ((pl8) uu5Var.k(sl8.a)).a.a), qt.e));
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(418958619);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarP = ttf.p(leg.F0(yn1Var.a(pr9Var, rg1Var4), 6.0f), 22.0f);
                    if (z3) {
                        jC = -4294967296L;
                    } else {
                        jC = wl2.c(0.3f, -72057594037927936L);
                    }
                    sr9 sr9VarW = v76.w(sr9VarP, jC, khd.a);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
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
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    if (z3) {
                        jw6VarB = ez1.u();
                    } else {
                        jw6VarB = dbb.c;
                        if (jw6VarB == null) {
                            iw6 iw6Var = new iw6("Outlined.RadioButtonUnchecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            h1g h1gVar = new h1g(-72057594037927936L);
                            q6b q6bVarI = tb2.i(12.0f, 2.0f);
                            q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
                            q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
                            q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
                            q6bVarI.c();
                            q6bVarI.j(12.0f, 20.0f);
                            q6bVarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                            q6bVarI.m(3.58f, -8.0f, 8.0f, -8.0f);
                            q6bVarI.m(8.0f, 3.58f, 8.0f, 8.0f);
                            q6bVarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
                            q6bVarI.c();
                            iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                            jw6VarB = iw6Var.b();
                            dbb.c = jw6VarB;
                        }
                    }
                    if (z3) {
                        i4 = R.string.item_selected;
                    } else {
                        i4 = R.string.cd_select_items;
                    }
                    String strD0 = ual.d0(i4, uu5Var);
                    if (z3) {
                        uu5Var.i0(-1492084813);
                        jC2 = ((pl8) uu5Var.k(sl8.a)).a.a;
                        z6 = false;
                        uu5Var.r(false);
                    } else {
                        z6 = false;
                        uu5Var.i0(-1492006538);
                        uu5Var.r(false);
                        jC2 = wl2.c(0.9f, -4294967296L);
                    }
                    pr9Var2 = pr9Var;
                    rg1Var5 = rg1Var4;
                    rs6.a(jw6VarB, strD0, ttf.d(pr9Var, 1.0f), jC2, uu5Var, 384, 0);
                    z5 = true;
                    uu5Var.r(true);
                    uu5Var.r(z6);
                } else {
                    rg1Var5 = rg1Var4;
                    z5 = true;
                    z6 = false;
                    pr9Var2 = pr9Var;
                    uu5Var.i0(419969467);
                    uu5Var.r(false);
                }
                if (z || z2) {
                    z5 = z6;
                }
                ul8.d(z5, yn1Var.a(pr9Var2, rg1Var5), qr4.f(null, 0.0f, 3).a(qr4.h(null, 0.0f, 7)), qr4.g(null, 0.0f, 3).a(qr4.i(null, 0.0f, 7)), null, ul8.N(-2033003985, new nb(et5Var, rg1Var5, (byte) 29), uu5Var), uu5Var, 200064, 16);
                rg1Var3 = rg1Var5;
            } else {
                uu5Var.b0();
                rg1Var3 = rg1Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: i08
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        a18.x(z, z2, z3, et5Var, rg1Var3, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 196608;
        rg1Var2 = rg1Var;
        if ((74899 & i3) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i3 & 1, z4)) {
            if (i6 != 0) {
                rg1Var4 = xe8.u;
            } else {
                rg1Var4 = rg1Var2;
            }
            pr9Var = pr9.q;
            if (z2) {
                uu5Var.i0(418724011);
                if (z3) {
                    uu5Var.i0(418717408);
                    tn1.a(0, uu5Var, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, yn1Var.b(pr9Var)), wl2.c(0.35f, ((pl8) uu5Var.k(sl8.a)).a.a), qt.e));
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(418958619);
                    uu5Var.r(false);
                }
                sr9 sr9VarP2 = ttf.p(leg.F0(yn1Var.a(pr9Var, rg1Var4), 6.0f), 22.0f);
                if (z3) {
                    jC = -4294967296L;
                } else {
                    jC = wl2.c(0.3f, -72057594037927936L);
                }
                sr9 sr9VarW2 = v76.w(sr9VarP2, jC, khd.a);
                wa9 wa9VarC2 = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                if (z3) {
                    jw6VarB = ez1.u();
                } else {
                    jw6VarB = dbb.c;
                    if (jw6VarB == null) {
                        iw6 iw6Var2 = new iw6("Outlined.RadioButtonUnchecked", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        q6b q6bVarI2 = tb2.i(12.0f, 2.0f);
                        q6bVarI2.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        q6bVarI2.m(4.48f, 10.0f, 10.0f, 10.0f);
                        q6bVarI2.m(10.0f, -4.48f, 10.0f, -10.0f);
                        q6bVarI2.l(17.52f, 2.0f, 12.0f, 2.0f);
                        q6bVarI2.c();
                        q6bVarI2.j(12.0f, 20.0f);
                        q6bVarI2.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                        q6bVarI2.m(3.58f, -8.0f, 8.0f, -8.0f);
                        q6bVarI2.m(8.0f, 3.58f, 8.0f, 8.0f);
                        q6bVarI2.m(-3.58f, 8.0f, -8.0f, 8.0f);
                        q6bVarI2.c();
                        iw6.a(iw6Var2, q6bVarI2.a, 0, h1gVar2);
                        jw6VarB = iw6Var2.b();
                        dbb.c = jw6VarB;
                    }
                }
                if (z3) {
                    i4 = R.string.item_selected;
                } else {
                    i4 = R.string.cd_select_items;
                }
                String strD1 = ual.d0(i4, uu5Var);
                if (z3) {
                    uu5Var.i0(-1492084813);
                    jC2 = ((pl8) uu5Var.k(sl8.a)).a.a;
                    z6 = false;
                    uu5Var.r(false);
                } else {
                    z6 = false;
                    uu5Var.i0(-1492006538);
                    uu5Var.r(false);
                    jC2 = wl2.c(0.9f, -4294967296L);
                }
                pr9Var2 = pr9Var;
                rg1Var5 = rg1Var4;
                rs6.a(jw6VarB, strD1, ttf.d(pr9Var, 1.0f), jC2, uu5Var, 384, 0);
                z5 = true;
                uu5Var.r(true);
                uu5Var.r(z6);
            } else {
                rg1Var5 = rg1Var4;
                z5 = true;
                z6 = false;
                pr9Var2 = pr9Var;
                uu5Var.i0(419969467);
                uu5Var.r(false);
            }
            if (z) {
                z5 = z6;
            } else {
                z5 = z6;
            }
            ul8.d(z5, yn1Var.a(pr9Var2, rg1Var5), qr4.f(null, 0.0f, 3).a(qr4.h(null, 0.0f, 7)), qr4.g(null, 0.0f, 3).a(qr4.i(null, 0.0f, 7)), null, ul8.N(-2033003985, new nb(et5Var, rg1Var5, (byte) 29), uu5Var), uu5Var, 200064, 16);
            rg1Var3 = rg1Var5;
        } else {
            uu5Var.b0();
            rg1Var3 = rg1Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: i08
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a18.x(z, z2, z3, et5Var, rg1Var3, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void y(pz7 pz7Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        Object obj;
        int i2;
        uu5Var.k0(1357990060);
        if ((i & 6) == 0) {
            obj = pz7Var;
            i2 = (uu5Var.i(obj) ? 4 : 2) | i;
        } else {
            obj = pz7Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            gjg.a(d26.f(0.667f, ttf.f(pr9.q, 1.0f), false).K(sr9Var), new z3g(8.0f, 8.0f, 8.0f, 8.0f), ((pl8) uu5Var.k(sl8.a)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(-1925966521, new s9(obj, uu5Var.k(st.b), z, uu5Var.k(a), (byte) 16), uu5Var), uu5Var, 12582912, 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new j08(pz7Var, z, sr9Var, i, (byte) 1);
        }
    }

    public static final void z(pz7 pz7Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        wh9 wh9Var = pz7Var.b;
        uu5Var.k0(1301361523);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(pz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (!uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.b0();
        } else if (wh9Var == wh9.v || wh9Var == wh9.w) {
            int i3 = i2;
            uu5Var.i0(-1808453284);
            r9g.c(z ? jsh.v : jsh.q, false, sr9Var, false, false, false, false, null, null, null, uu5Var, (i3 & 896) | 48, 1016);
            uu5Var.r(false);
        } else if (wh9Var == wh9.z) {
            uu5Var.i0(-1808040767);
            r9g.b(sr9Var, pz7Var.a, pz7Var.p, uu5Var, (i2 >> 6) & 14, 0);
            uu5Var.r(false);
        } else {
            int i4 = i2;
            uu5Var.i0(-1807887162);
            r9g.d(pz7Var.a, wh9Var == wh9.t, sr9Var, null, false, uu5Var, i4 & 896, 24);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new j08(pz7Var, z, sr9Var, i, (byte) 0);
        }
    }
}
