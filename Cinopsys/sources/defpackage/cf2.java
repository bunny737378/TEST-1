package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class cf2 {
    public static final float a = (dm1.f + 8.0f) + 0.0f;

    public static final void a(final a6a a6aVar, ooe ooeVar, final gt5 gt5Var, uu5 uu5Var, int i) {
        boolean z;
        uu5Var.k0(-1318857746);
        int i2 = i | (uu5Var.i(a6aVar) ? 4 : 2) | (uu5Var.g(ooeVar) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        final byte b = 1;
        final byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(0);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean z2 = (i2 & 112) == 32;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new af2(ooeVar, e4aVar, null, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, ooeVar);
            wzi wziVarA = zl9.a(uu5Var);
            mxb mxbVar = (mxb) d26.R(r1d.a(mxb.class), wziVarA, null, new ye2((gc0) uu5Var.k(zl9.a)), wziVarA instanceof q76 ? ((q76) wziVarA).c() : ug3.b, uu5Var);
            int iIntValue = ((Number) e4aVar.getValue()).intValue();
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new fd2((byte) 2);
                uu5Var.t0(objT3);
            }
            et5 et5Var = (et5) objT3;
            int i3 = i2 & 896;
            boolean z3 = i3 == 256;
            Object objT4 = uu5Var.T();
            if (z3 || objT4 == jy1Var) {
                objT4 = new ab0(gt5Var, (byte) 6);
                uu5Var.t0(objT4);
            }
            et5 et5Var2 = (et5) objT4;
            boolean zI = uu5Var.i(a6aVar) | (i3 == 256);
            Object objT5 = uu5Var.T();
            if (zI || objT5 == jy1Var) {
                objT5 = new ut5() { // from class: te2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        switch (b2) {
                            case 0:
                                a6a a6aVar2 = a6aVar;
                                gt5 gt5Var2 = gt5Var;
                                String str = (String) obj;
                                str.getClass();
                                a6aVar2.f = ro.w;
                                gt5Var2.j(new tx9(str, (Boolean) obj2));
                                break;
                            default:
                                a6a a6aVar3 = a6aVar;
                                gt5 gt5Var3 = gt5Var;
                                String str2 = (String) obj;
                                str2.getClass();
                                a6aVar3.f = ro.w;
                                gt5Var3.j(new owe(4, (Boolean) obj2, str2));
                                break;
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(objT5);
            }
            ut5 ut5Var = (ut5) objT5;
            boolean zI2 = uu5Var.i(a6aVar) | (i3 == 256);
            Object objT6 = uu5Var.T();
            if (zI2 || objT6 == jy1Var) {
                objT6 = new ut5() { // from class: te2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        switch (b) {
                            case 0:
                                a6a a6aVar2 = a6aVar;
                                gt5 gt5Var2 = gt5Var;
                                String str = (String) obj;
                                str.getClass();
                                a6aVar2.f = ro.w;
                                gt5Var2.j(new tx9(str, (Boolean) obj2));
                                break;
                            default:
                                a6a a6aVar3 = a6aVar;
                                gt5 gt5Var3 = gt5Var;
                                String str2 = (String) obj;
                                str2.getClass();
                                a6aVar3.f = ro.w;
                                gt5Var3.j(new owe(4, (Boolean) obj2, str2));
                                break;
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(objT6);
            }
            ut5 ut5Var2 = (ut5) objT6;
            boolean z4 = i3 == 256;
            Object objT7 = uu5Var.T();
            if (z4 || objT7 == jy1Var) {
                objT7 = new ue2(gt5Var, (byte) 0);
                uu5Var.t0(objT7);
            }
            wt5 wt5Var = (wt5) objT7;
            boolean z5 = i3 == 256;
            Object objT8 = uu5Var.T();
            if (z5 || objT8 == jy1Var) {
                objT8 = new ve2(gt5Var, (byte) 0);
                uu5Var.t0(objT8);
            }
            vt5 vt5Var = (vt5) objT8;
            boolean z6 = i3 == 256;
            Object objT9 = uu5Var.T();
            if (z6 || objT9 == jy1Var) {
                z = true;
                objT9 = new se2(gt5Var, (byte) 1);
                uu5Var.t0(objT9);
            } else {
                z = true;
            }
            ut5 ut5Var3 = (ut5) objT9;
            boolean z7 = i3 == 256 ? z : false;
            Object objT10 = uu5Var.T();
            if (z7 || objT10 == jy1Var) {
                objT10 = new ab0(gt5Var, (byte) 7);
                uu5Var.t0(objT10);
            }
            et5 et5Var3 = (et5) objT10;
            boolean z8 = i3 == 256;
            Object objT11 = uu5Var.T();
            if (z8 || objT11 == jy1Var) {
                objT11 = new ln(gt5Var, (byte) 10);
                uu5Var.t0(objT11);
            }
            gt5 gt5Var2 = (gt5) objT11;
            boolean z9 = i3 == 256;
            Object objT12 = uu5Var.T();
            if (z9 || objT12 == jy1Var) {
                objT12 = new ln(gt5Var, (byte) 11);
                uu5Var.t0(objT12);
            }
            gt5 gt5Var3 = (gt5) objT12;
            boolean z10 = i3 == 256;
            Object objT13 = uu5Var.T();
            if (z10 || objT13 == jy1Var) {
                objT13 = new ln(gt5Var, (byte) 4);
                uu5Var.t0(objT13);
            }
            gt5 gt5Var4 = (gt5) objT13;
            boolean z11 = i3 == 256;
            Object objT14 = uu5Var.T();
            if (z11 || objT14 == jy1Var) {
                objT14 = new ln(gt5Var, (byte) 5);
                uu5Var.t0(objT14);
            }
            gt5 gt5Var5 = (gt5) objT14;
            boolean z12 = i3 == 256;
            Object objT15 = uu5Var.T();
            if (z12 || objT15 == jy1Var) {
                objT15 = new ab0(gt5Var, (byte) 2);
                uu5Var.t0(objT15);
            }
            et5 et5Var4 = (et5) objT15;
            boolean z13 = i3 == 256;
            Object objT16 = uu5Var.T();
            if (z13 || objT16 == jy1Var) {
                objT16 = new ln(gt5Var, (byte) 6);
                uu5Var.t0(objT16);
            }
            gt5 gt5Var6 = (gt5) objT16;
            boolean z14 = i3 == 256;
            Object objT17 = uu5Var.T();
            if (z14 || objT17 == jy1Var) {
                objT17 = new ln(gt5Var, (byte) 7);
                uu5Var.t0(objT17);
            }
            gt5 gt5Var7 = (gt5) objT17;
            boolean z15 = i3 == 256;
            Object objT18 = uu5Var.T();
            if (z15 || objT18 == jy1Var) {
                objT18 = new ln(gt5Var, (byte) 8);
                uu5Var.t0(objT18);
            }
            gt5 gt5Var8 = (gt5) objT18;
            boolean z16 = i3 == 256;
            Object objT19 = uu5Var.T();
            if (z16 || objT19 == jy1Var) {
                objT19 = new ab0(gt5Var, (byte) 3);
                uu5Var.t0(objT19);
            }
            et5 et5Var5 = (et5) objT19;
            boolean z17 = i3 == 256;
            Object objT20 = uu5Var.T();
            if (z17 || objT20 == jy1Var) {
                objT20 = new ab0(gt5Var, (byte) 4);
                uu5Var.t0(objT20);
            }
            et5 et5Var6 = (et5) objT20;
            boolean z18 = i3 == 256;
            Object objT21 = uu5Var.T();
            if (z18 || objT21 == jy1Var) {
                objT21 = new ab0(gt5Var, (byte) 5);
                uu5Var.t0(objT21);
            }
            et5 et5Var7 = (et5) objT21;
            boolean z19 = i3 == 256;
            Object objT22 = uu5Var.T();
            if (z19 || objT22 == jy1Var) {
                objT22 = new se2(gt5Var, (byte) 0);
                uu5Var.t0(objT22);
            }
            ut5 ut5Var4 = (ut5) objT22;
            boolean z20 = i3 == 256;
            Object objT23 = uu5Var.T();
            if (z20 || objT23 == jy1Var) {
                objT23 = new ln(gt5Var, (byte) 9);
                uu5Var.t0(objT23);
            }
            n7b.s(null, false, iIntValue, et5Var, et5Var2, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, et5Var3, gt5Var2, gt5Var3, gt5Var4, gt5Var5, et5Var4, gt5Var6, gt5Var7, gt5Var8, et5Var5, et5Var6, et5Var7, ut5Var4, (gt5) objT23, mxbVar, uu5Var, 3126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(a6aVar, ooeVar, gt5Var, false, i, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x019f  */
    public static final void b(final ond ondVar, final m7a m7aVar, final a6a a6aVar, final gt5 gt5Var, uu5 uu5Var, final int i) {
        int i2;
        f0d f0dVarW;
        ut5 ut5Var;
        sm1 sm1Var;
        ech echVar;
        Object obj;
        hp1 hp1Var;
        int i3;
        gt5Var.getClass();
        uu5Var.k0(204807951);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(ondVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(m7aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(a6aVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 2048 : 1024;
        }
        int i4 = i2;
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            wzi wziVarA = zl9.a(uu5Var);
            egc egcVar = zl9.a;
            final qi8 qi8Var = (qi8) d26.R(r1d.a(qi8.class), wziVarA, null, (szi) uu5Var.k(egcVar), v76.I(wziVarA), uu5Var);
            final e4a e4aVarB = zsk.B(qi8Var.m, uu5Var);
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = new wg((byte) 21);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            wzi wziVarA2 = zl9.a(uu5Var);
            final x01 x01Var = (x01) d26.R(r1d.a(x01.class), wziVarA2, null, (szi) uu5Var.k(egcVar), v76.I(wziVarA2), uu5Var);
            boolean z = ((ki8) e4aVarB.getValue()).c;
            pr9 pr9Var = pr9.q;
            if (z) {
                uu5Var.i0(-1714222509);
                uu5Var.r(false);
                int iOrdinal = ((ki8) e4aVarB.getValue()).a.ordinal();
                sm1 sm1Var2 = sm1.t;
                if (iOrdinal == 0) {
                    sm1Var = sm1.q;
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return;
                    }
                    sm1Var = sm1Var2;
                }
                sm1 sm1Var3 = ondVar.a;
                if (sm1Var3 == null) {
                    sm1Var3 = sm1Var;
                }
                String strZ = v76.Z(new ond(sm1Var3, 2));
                if (strZ == null) {
                    strZ = "main";
                }
                as4.q(0, uu5Var, strZ);
                boolean z2 = sm1Var3 != sm1Var;
                boolean zI = uu5Var.i(m7aVar) | uu5Var.e(sm1Var.ordinal());
                Object objT2 = uu5Var.T();
                if (zI || objT2 == obj2) {
                    objT2 = new re2(m7aVar, sm1Var, (byte) 1);
                    uu5Var.t0(objT2);
                }
                d26.a(0, 0, (et5) objT2, uu5Var, z2);
                final bch bchVar = (bch) uu5Var.k(lch.a);
                if (!e77.i(ql2.T0(m7aVar.e), ondVar)) {
                    echVar = null;
                } else if (sm1Var3 == sm1Var2) {
                    echVar = ech.q;
                } else if (sm1Var3 == sm1.v) {
                    echVar = ech.t;
                } else {
                    echVar = null;
                }
                boolean zI2 = uu5Var.i(bchVar) | uu5Var.e(echVar == null ? -1 : echVar.ordinal());
                Object objT3 = uu5Var.T();
                if (zI2 || objT3 == obj2) {
                    objT3 = new ju0(bchVar, echVar, (byte) 4);
                    uu5Var.t0(objT3);
                }
                jn4.d(bchVar, echVar, (gt5) objT3, uu5Var);
                zk4 zk4Var = dm1.a;
                Object objT4 = uu5Var.T();
                if (objT4 == obj2) {
                    objT4 = new em1();
                    uu5Var.t0(objT4);
                }
                final em1 em1Var = (em1) objT4;
                Object objT5 = uu5Var.T();
                if (objT5 == obj2) {
                    objT5 = tb2.g(uu5Var);
                }
                final ea6 ea6Var = (ea6) objT5;
                final ekd ekdVarL = i53.L(uu5Var);
                final sm1 sm1Var4 = sm1Var;
                Object objT6 = uu5Var.T();
                if (objT6 == obj2) {
                    hp1Var = null;
                    i3 = 1;
                    Object objA = soe.a(1, 5, null);
                    uu5Var.t0(objA);
                    obj = objA;
                } else {
                    obj = objT6;
                    hp1Var = null;
                    i3 = 1;
                }
                final c4a c4aVar = (c4a) obj;
                Object objT7 = uu5Var.T();
                if (objT7 == obj2) {
                    objT7 = soe.a(i3, 5, hp1Var);
                    uu5Var.t0(objT7);
                }
                final c4a c4aVar2 = (c4a) objT7;
                Object objT8 = uu5Var.T();
                if (objT8 == obj2) {
                    objT8 = soe.a(i3, 5, hp1Var);
                    uu5Var.t0(objT8);
                }
                final c4a c4aVar3 = (c4a) objT8;
                Object objT9 = uu5Var.T();
                if (objT9 == obj2) {
                    objT9 = soe.a(i3, 5, hp1Var);
                    uu5Var.t0(objT9);
                }
                final c4a c4aVar4 = (c4a) objT9;
                Object objT10 = uu5Var.T();
                if (objT10 == obj2) {
                    objT10 = soe.a(i3, 5, hp1Var);
                    uu5Var.t0(objT10);
                }
                final c4a c4aVar5 = (c4a) objT10;
                boolean zE = uu5Var.e(sm1Var3.ordinal());
                Object objT11 = uu5Var.T();
                if (zE || objT11 == obj2) {
                    objT11 = tl8.B(null);
                    uu5Var.t0(objT11);
                }
                final e4a e4aVar2 = (e4a) objT11;
                boolean zG = uu5Var.g(em1Var);
                Object objT12 = uu5Var.T();
                if (zG || objT12 == obj2) {
                    objT12 = new vb2(em1Var, null, (byte) 1);
                    uu5Var.t0(objT12);
                }
                jn4.h((ut5) objT12, uu5Var, sm1Var3);
                Object objT13 = uu5Var.T();
                if (objT13 == obj2) {
                    objT13 = new bf2(em1Var);
                    uu5Var.t0(objT13);
                }
                bf2 bf2Var = (bf2) objT13;
                int i5 = i4 & 7168;
                boolean zI3 = uu5Var.i(a6aVar) | (i5 == 2048);
                Object objT14 = uu5Var.T();
                if (zI3 || objT14 == obj2) {
                    final byte b = 0;
                    objT14 = new gt5() { // from class: he2
                        @Override // defpackage.gt5
                        public final Object j(Object obj3) {
                            switch (b) {
                                case 0:
                                    a6a a6aVar2 = a6aVar;
                                    gt5 gt5Var2 = gt5Var;
                                    qh9 qh9Var = (qh9) obj3;
                                    qh9Var.getClass();
                                    a6aVar2.f = ro.t;
                                    a6aVar2.c(qh9Var, false);
                                    gt5Var2.j(new tx9(qh9Var.a, Boolean.valueOf(qh9Var.i)));
                                    break;
                                default:
                                    a6a a6aVar3 = a6aVar;
                                    gt5 gt5Var3 = gt5Var;
                                    qh9 qh9Var2 = (qh9) obj3;
                                    qh9Var2.getClass();
                                    a6aVar3.f = ro.t;
                                    a6aVar3.c(qh9Var2, false);
                                    gt5Var3.j(new owe(4, Boolean.valueOf(qh9Var2.i), qh9Var2.a));
                                    break;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT14);
                }
                final gt5 gt5Var2 = (gt5) objT14;
                boolean zI4 = uu5Var.i(a6aVar) | (i5 == 2048);
                Object objT15 = uu5Var.T();
                if (zI4 || objT15 == obj2) {
                    final byte b2 = 1;
                    objT15 = new gt5() { // from class: he2
                        @Override // defpackage.gt5
                        public final Object j(Object obj3) {
                            switch (b2) {
                                case 0:
                                    a6a a6aVar2 = a6aVar;
                                    gt5 gt5Var3 = gt5Var;
                                    qh9 qh9Var = (qh9) obj3;
                                    qh9Var.getClass();
                                    a6aVar2.f = ro.t;
                                    a6aVar2.c(qh9Var, false);
                                    gt5Var3.j(new tx9(qh9Var.a, Boolean.valueOf(qh9Var.i)));
                                    break;
                                default:
                                    a6a a6aVar3 = a6aVar;
                                    gt5 gt5Var4 = gt5Var;
                                    qh9 qh9Var2 = (qh9) obj3;
                                    qh9Var2.getClass();
                                    a6aVar3.f = ro.t;
                                    a6aVar3.c(qh9Var2, false);
                                    gt5Var4.j(new owe(4, Boolean.valueOf(qh9Var2.i), qh9Var2.a));
                                    break;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT15);
                }
                final gt5 gt5Var3 = (gt5) objT15;
                boolean zI5 = uu5Var.i(a6aVar) | (i5 == 2048);
                Object objT16 = uu5Var.T();
                if (zI5 || objT16 == obj2) {
                    final byte b3 = 0;
                    objT16 = new ut5() { // from class: ie2
                        @Override // defpackage.ut5
                        public final Object p(Object obj3, Object obj4) {
                            switch (b3) {
                                case 0:
                                    a6a a6aVar2 = a6aVar;
                                    gt5 gt5Var4 = gt5Var;
                                    String str = (String) obj3;
                                    str.getClass();
                                    a6aVar2.f = ro.u;
                                    gt5Var4.j(new tx9(str, (Boolean) obj4));
                                    break;
                                case 1:
                                    a6a a6aVar3 = a6aVar;
                                    gt5 gt5Var5 = gt5Var;
                                    String str2 = (String) obj3;
                                    str2.getClass();
                                    a6aVar3.f = ro.u;
                                    gt5Var5.j(new owe(4, (Boolean) obj4, str2));
                                    break;
                                case 2:
                                    a6a a6aVar4 = a6aVar;
                                    gt5 gt5Var6 = gt5Var;
                                    String str3 = (String) obj3;
                                    str3.getClass();
                                    a6aVar4.f = ro.v;
                                    gt5Var6.j(new tx9(str3, (Boolean) obj4));
                                    break;
                                default:
                                    a6a a6aVar5 = a6aVar;
                                    gt5 gt5Var7 = gt5Var;
                                    String str4 = (String) obj3;
                                    str4.getClass();
                                    a6aVar5.f = ro.v;
                                    gt5Var7.j(new owe(4, (Boolean) obj4, str4));
                                    break;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT16);
                }
                final ut5 ut5Var2 = (ut5) objT16;
                boolean zI6 = uu5Var.i(a6aVar) | (i5 == 2048);
                Object objT17 = uu5Var.T();
                if (zI6 || objT17 == obj2) {
                    final byte b4 = 1;
                    objT17 = new ut5() { // from class: ie2
                        @Override // defpackage.ut5
                        public final Object p(Object obj3, Object obj4) {
                            switch (b4) {
                                case 0:
                                    a6a a6aVar2 = a6aVar;
                                    gt5 gt5Var4 = gt5Var;
                                    String str = (String) obj3;
                                    str.getClass();
                                    a6aVar2.f = ro.u;
                                    gt5Var4.j(new tx9(str, (Boolean) obj4));
                                    break;
                                case 1:
                                    a6a a6aVar3 = a6aVar;
                                    gt5 gt5Var5 = gt5Var;
                                    String str2 = (String) obj3;
                                    str2.getClass();
                                    a6aVar3.f = ro.u;
                                    gt5Var5.j(new owe(4, (Boolean) obj4, str2));
                                    break;
                                case 2:
                                    a6a a6aVar4 = a6aVar;
                                    gt5 gt5Var6 = gt5Var;
                                    String str3 = (String) obj3;
                                    str3.getClass();
                                    a6aVar4.f = ro.v;
                                    gt5Var6.j(new tx9(str3, (Boolean) obj4));
                                    break;
                                default:
                                    a6a a6aVar5 = a6aVar;
                                    gt5 gt5Var7 = gt5Var;
                                    String str4 = (String) obj3;
                                    str4.getClass();
                                    a6aVar5.f = ro.v;
                                    gt5Var7.j(new owe(4, (Boolean) obj4, str4));
                                    break;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT17);
                }
                final ut5 ut5Var3 = (ut5) objT17;
                boolean z3 = i5 == 2048;
                Object objT18 = uu5Var.T();
                if (z3 || objT18 == obj2) {
                    final byte b5 = 0;
                    objT18 = new vt5() { // from class: je2
                        @Override // defpackage.vt5
                        public final Object g(Object obj3, Object obj4, Object obj5) {
                            byte b6 = b5;
                            woi woiVar = woi.a;
                            gt5 gt5Var4 = gt5Var;
                            switch (b6) {
                                case 0:
                                    String str = (String) obj3;
                                    int iIntValue = ((Integer) obj4).intValue();
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    str.getClass();
                                    gt5Var4.j(new ot4(str, iIntValue, iIntValue2, null));
                                    break;
                                default:
                                    String str2 = (String) obj3;
                                    str2.getClass();
                                    gt5Var4.j(new exd(str2, ((Integer) obj4).intValue(), (Integer) obj5, (Integer) null, 8));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var.t0(objT18);
                }
                final vt5 vt5Var = (vt5) objT18;
                boolean z4 = i5 == 2048;
                Object objT19 = uu5Var.T();
                if (z4 || objT19 == obj2) {
                    final byte b6 = 1;
                    objT19 = new vt5() { // from class: je2
                        @Override // defpackage.vt5
                        public final Object g(Object obj3, Object obj4, Object obj5) {
                            byte b7 = b6;
                            woi woiVar = woi.a;
                            gt5 gt5Var4 = gt5Var;
                            switch (b7) {
                                case 0:
                                    String str = (String) obj3;
                                    int iIntValue = ((Integer) obj4).intValue();
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    str.getClass();
                                    gt5Var4.j(new ot4(str, iIntValue, iIntValue2, null));
                                    break;
                                default:
                                    String str2 = (String) obj3;
                                    str2.getClass();
                                    gt5Var4.j(new exd(str2, ((Integer) obj4).intValue(), (Integer) obj5, (Integer) null, 8));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var.t0(objT19);
                }
                final vt5 vt5Var2 = (vt5) objT19;
                boolean z5 = i5 == 2048;
                Object objT20 = uu5Var.T();
                if (z5 || objT20 == obj2) {
                    objT20 = new le2(gt5Var, (byte) 0);
                    uu5Var.t0(objT20);
                }
                final gt5 gt5Var4 = (gt5) objT20;
                boolean zI7 = uu5Var.i(a6aVar) | (i5 == 2048);
                Object objT21 = uu5Var.T();
                if (zI7 || objT21 == obj2) {
                    final byte b7 = 2;
                    objT21 = new ut5() { // from class: ie2
                        @Override // defpackage.ut5
                        public final Object p(Object obj3, Object obj4) {
                            switch (b7) {
                                case 0:
                                    a6a a6aVar2 = a6aVar;
                                    gt5 gt5Var5 = gt5Var;
                                    String str = (String) obj3;
                                    str.getClass();
                                    a6aVar2.f = ro.u;
                                    gt5Var5.j(new tx9(str, (Boolean) obj4));
                                    break;
                                case 1:
                                    a6a a6aVar3 = a6aVar;
                                    gt5 gt5Var6 = gt5Var;
                                    String str2 = (String) obj3;
                                    str2.getClass();
                                    a6aVar3.f = ro.u;
                                    gt5Var6.j(new owe(4, (Boolean) obj4, str2));
                                    break;
                                case 2:
                                    a6a a6aVar4 = a6aVar;
                                    gt5 gt5Var7 = gt5Var;
                                    String str3 = (String) obj3;
                                    str3.getClass();
                                    a6aVar4.f = ro.v;
                                    gt5Var7.j(new tx9(str3, (Boolean) obj4));
                                    break;
                                default:
                                    a6a a6aVar5 = a6aVar;
                                    gt5 gt5Var8 = gt5Var;
                                    String str4 = (String) obj3;
                                    str4.getClass();
                                    a6aVar5.f = ro.v;
                                    gt5Var8.j(new owe(4, (Boolean) obj4, str4));
                                    break;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT21);
                }
                final ut5 ut5Var4 = (ut5) objT21;
                boolean zI8 = uu5Var.i(a6aVar) | (i5 == 2048);
                Object objT22 = uu5Var.T();
                final byte b8 = 3;
                if (zI8 || objT22 == obj2) {
                    objT22 = new ut5() { // from class: ie2
                        @Override // defpackage.ut5
                        public final Object p(Object obj3, Object obj4) {
                            switch (b8) {
                                case 0:
                                    a6a a6aVar2 = a6aVar;
                                    gt5 gt5Var5 = gt5Var;
                                    String str = (String) obj3;
                                    str.getClass();
                                    a6aVar2.f = ro.u;
                                    gt5Var5.j(new tx9(str, (Boolean) obj4));
                                    break;
                                case 1:
                                    a6a a6aVar3 = a6aVar;
                                    gt5 gt5Var6 = gt5Var;
                                    String str2 = (String) obj3;
                                    str2.getClass();
                                    a6aVar3.f = ro.u;
                                    gt5Var6.j(new owe(4, (Boolean) obj4, str2));
                                    break;
                                case 2:
                                    a6a a6aVar4 = a6aVar;
                                    gt5 gt5Var7 = gt5Var;
                                    String str3 = (String) obj3;
                                    str3.getClass();
                                    a6aVar4.f = ro.v;
                                    gt5Var7.j(new tx9(str3, (Boolean) obj4));
                                    break;
                                default:
                                    a6a a6aVar5 = a6aVar;
                                    gt5 gt5Var8 = gt5Var;
                                    String str4 = (String) obj3;
                                    str4.getClass();
                                    a6aVar5.f = ro.v;
                                    gt5Var8.j(new owe(4, (Boolean) obj4, str4));
                                    break;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT22);
                }
                final ut5 ut5Var5 = (ut5) objT22;
                boolean z6 = i5 == 2048;
                Object objT23 = uu5Var.T();
                if (z6 || objT23 == obj2) {
                    objT23 = new le2(gt5Var, (byte) 1);
                    uu5Var.t0(objT23);
                }
                final gt5 gt5Var5 = (gt5) objT23;
                boolean z7 = i5 == 2048;
                Object objT24 = uu5Var.T();
                if (z7 || objT24 == obj2) {
                    objT24 = new m0(gt5Var, (byte) 3);
                    uu5Var.t0(objT24);
                }
                final ut5 ut5Var6 = (ut5) objT24;
                final ih ihVar = (ih) uu5Var.k(v8k.e);
                float f = ihVar.b ? 80.0f : 0.0f;
                final ea6 ea6VarM = n86.m(ea6Var, uu5Var);
                n86.d(ea6VarM, uu5Var, 0);
                final float f2 = f;
                final sm1 sm1Var5 = sm1Var3;
                qt.a(e77.L(ttf.d(pr9Var, 1.0f), bf2Var, null), null, ul8.N(-571883931, new vt5() { // from class: we2
                    /* JADX WARN: Code duplicated, block: B:103:0x0402  */
                    /* JADX WARN: Code duplicated, block: B:106:0x0438  */
                    /* JADX WARN: Code duplicated, block: B:107:0x043b  */
                    /* JADX WARN: Code duplicated, block: B:110:0x045f  */
                    /* JADX WARN: Code duplicated, block: B:111:0x0486  */
                    /* JADX WARN: Code duplicated, block: B:116:0x04c7  */
                    /* JADX WARN: Code duplicated, block: B:45:0x01c4 A[PHI: r10
                      0x01c4: PHI (r10v9 sh9) = (r10v8 sh9), (r10v28 sh9) binds: [B:42:0x01ba, B:44:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Code duplicated, block: B:51:0x01d0  */
                    /* JADX WARN: Code duplicated, block: B:55:0x0201  */
                    /* JADX WARN: Code duplicated, block: B:60:0x022c  */
                    /* JADX WARN: Code duplicated, block: B:64:0x0243  */
                    /* JADX WARN: Code duplicated, block: B:67:0x0258  */
                    /* JADX WARN: Code duplicated, block: B:68:0x0267  */
                    /* JADX WARN: Code duplicated, block: B:72:0x028a  */
                    /* JADX WARN: Code duplicated, block: B:76:0x02a0  */
                    /* JADX WARN: Code duplicated, block: B:77:0x02ea  */
                    /* JADX WARN: Code duplicated, block: B:79:0x031f  */
                    /* JADX WARN: Code duplicated, block: B:81:0x032b  */
                    /* JADX WARN: Code duplicated, block: B:84:0x033d  */
                    /* JADX WARN: Code duplicated, block: B:87:0x0351  */
                    /* JADX WARN: Code duplicated, block: B:91:0x0373 A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:92:0x0375  */
                    /* JADX WARN: Code duplicated, block: B:95:0x0396 A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:97:0x039b  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r15v1, types: [zk4] */
                    /* JADX WARN: Type inference failed for: r3v21 */
                    /* JADX WARN: Type inference failed for: r3v22 */
                    /* JADX WARN: Type inference failed for: r6v19 */
                    /* JADX WARN: Type inference failed for: r6v3 */
                    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
                    /* JADX WARN: Type inference failed for: r7v22, types: [fu5] */
                    @Override // defpackage.vt5
                    public final Object g(Object obj3, Object obj4, Object obj5) {
                        jy1 jy1Var;
                        sh9 sh9Var;
                        v2 v2Var;
                        sh9 sh9Var2;
                        boolean z8;
                        boolean zE2;
                        Object objT25;
                        gt5 gt5Var6;
                        final qi8 qi8Var2;
                        boolean zI9;
                        Object objT26;
                        boolean z9;
                        et5 et5Var;
                        boolean zI10;
                        Object objT27;
                        et5 et5Var2;
                        ze zeVar;
                        boolean zI11;
                        Object objT28;
                        ?? r6;
                        et5 et5Var3;
                        pr9 pr9Var2;
                        jy1 jy1Var2;
                        boolean z10;
                        boolean z11;
                        boolean zG2;
                        Object objT29;
                        bch bchVar2;
                        x01 x01Var2;
                        boolean zI12;
                        Object objT30;
                        e4a e4aVar3;
                        rg1 rg1Var;
                        ao1 ao1Var;
                        gt5 gt5Var7;
                        e4a e4aVar4;
                        ea6 ea6Var2;
                        uu5 uu5Var2;
                        boolean zI13;
                        Object objT31;
                        boolean zI14;
                        Object objT32;
                        qi8 qi8Var3;
                        float f3;
                        ea6 ea6Var3;
                        final ih ihVar2 = ihVar;
                        boolean z12 = ihVar2.b;
                        ao1 ao1Var2 = (ao1) obj3;
                        uu5 uu5Var3 = (uu5) obj4;
                        int iIntValue = ((Integer) obj5).intValue();
                        rg1 rg1Var2 = xe8.B;
                        ao1Var2.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= uu5Var3.g(ao1Var2) ? 4 : 2;
                        }
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                            float fC = ao1Var2.c();
                            final float f4 = f2;
                            ggc ggcVarA = v8k.a.a(new cf4((fC - f4) + 0.0f));
                            zk4 zk4Var2 = n86.f;
                            ea6 ea6Var4 = ea6VarM;
                            ggc ggcVarA2 = zk4Var2.a(ea6Var4);
                            ggc ggcVarA3 = n86.e.a(Boolean.TRUE);
                            ?? r15 = dm1.a;
                            em1 em1Var2 = em1Var;
                            ggc ggcVarA4 = r15.a(em1Var2);
                            zk4 zk4Var3 = ub8.a;
                            e4a e4aVar5 = e4aVar;
                            boolean zG3 = uu5Var3.g(e4aVar5);
                            Object objT33 = uu5Var3.T();
                            jy1 jy1Var3 = a13.a;
                            if (zG3 || objT33 == jy1Var3) {
                                objT33 = new sl1(e4aVar5, (byte) 1);
                                uu5Var3.t0(objT33);
                            }
                            ggc[] ggcVarArr = {ggcVarA, ggcVarA2, ggcVarA3, ggcVarA4, zk4Var3.a((et5) objT33)};
                            final ea6 ea6Var5 = ea6Var;
                            final sm1 sm1Var6 = sm1Var5;
                            final ekd ekdVar = ekdVarL;
                            final ond ondVar2 = ondVar;
                            final c4a c4aVar6 = c4aVar;
                            final c4a c4aVar7 = c4aVar5;
                            final e4a e4aVar6 = e4aVar2;
                            final gt5 gt5Var8 = gt5Var2;
                            final gt5 gt5Var9 = gt5Var3;
                            final gt5 gt5Var10 = gt5Var;
                            final c4a c4aVar8 = c4aVar2;
                            final ut5 ut5Var7 = ut5Var2;
                            final ut5 ut5Var8 = ut5Var3;
                            final vt5 vt5Var3 = vt5Var;
                            final vt5 vt5Var4 = vt5Var2;
                            final gt5 gt5Var11 = gt5Var4;
                            final ut5 ut5Var9 = ut5Var4;
                            final ut5 ut5Var10 = ut5Var5;
                            final gt5 gt5Var12 = gt5Var5;
                            final ut5 ut5Var11 = ut5Var6;
                            final c4a c4aVar9 = c4aVar3;
                            final m7a m7aVar2 = m7aVar;
                            final sm1 sm1Var7 = sm1Var4;
                            final a6a a6aVar2 = a6aVar;
                            final c4a c4aVar10 = c4aVar4;
                            ick.d(ggcVarArr, ul8.N(-469200091, new ut5() { // from class: ke2
                                @Override // defpackage.ut5
                                public final Object p(Object obj6, Object obj7) {
                                    sr9 sr9VarB;
                                    uu5 uu5Var4 = (uu5) obj6;
                                    int iIntValue2 = ((Integer) obj7).intValue();
                                    if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        pr9 pr9Var3 = pr9.q;
                                        sr9 sr9VarD = ttf.d(pr9Var3, 1.0f);
                                        boolean z13 = ihVar2.b;
                                        ea6 ea6Var6 = ea6Var5;
                                        if (z13) {
                                            uu5Var4.i0(-2116001071);
                                            sr9VarB = n86.l(leg.J0(pr9Var3, f4, 0.0f, 0.0f, 0.0f, 14), ea6Var6, 0.0f, uu5Var4);
                                            uu5Var4.r(false);
                                        } else {
                                            uu5Var4.i0(-2115673401);
                                            uu5Var4.r(false);
                                            sr9VarB = d26.B(pr9Var3, ea6Var6, 0.0f, 6);
                                        }
                                        sr9 sr9VarK = sr9VarD.K(sr9VarB);
                                        Object objT34 = uu5Var4.T();
                                        if (objT34 == a13.a) {
                                            objT34 = new xd2((byte) 6);
                                            uu5Var4.t0(objT34);
                                        }
                                        final ekd ekdVar2 = ekdVar;
                                        final ond ondVar3 = ondVar2;
                                        final c4a c4aVar11 = c4aVar6;
                                        final sm1 sm1Var8 = sm1Var6;
                                        final c4a c4aVar12 = c4aVar7;
                                        final e4a e4aVar7 = e4aVar6;
                                        final gt5 gt5Var13 = gt5Var8;
                                        final gt5 gt5Var14 = gt5Var9;
                                        final gt5 gt5Var15 = gt5Var10;
                                        final c4a c4aVar13 = c4aVar8;
                                        final ut5 ut5Var12 = ut5Var7;
                                        final ut5 ut5Var13 = ut5Var8;
                                        final vt5 vt5Var5 = vt5Var3;
                                        final vt5 vt5Var6 = vt5Var4;
                                        final gt5 gt5Var16 = gt5Var11;
                                        final ut5 ut5Var14 = ut5Var9;
                                        final ut5 ut5Var15 = ut5Var10;
                                        final gt5 gt5Var17 = gt5Var12;
                                        final ut5 ut5Var16 = ut5Var11;
                                        final c4a c4aVar14 = c4aVar9;
                                        final m7a m7aVar3 = m7aVar2;
                                        final sm1 sm1Var9 = sm1Var7;
                                        final a6a a6aVar3 = a6aVar2;
                                        final c4a c4aVar15 = c4aVar10;
                                        rn3.b(sm1Var8, sr9VarK, (gt5) objT34, null, "tabContent", null, ul8.N(658950954, new wt5() { // from class: ne2
                                            @Override // defpackage.wt5
                                            public final Object n(Object obj8, Object obj9, Object obj10, Object obj11) {
                                                final sm1 sm1Var10 = (sm1) obj9;
                                                uu5 uu5Var5 = (uu5) obj10;
                                                int iIntValue3 = ((Integer) obj11).intValue();
                                                ((m00) obj8).getClass();
                                                sm1Var10.getClass();
                                                if ((iIntValue3 & 48) == 0) {
                                                    iIntValue3 |= uu5Var5.e(sm1Var10.ordinal()) ? 32 : 16;
                                                }
                                                if (uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                                    String strName = sm1Var10.name();
                                                    final ond ondVar4 = ondVar3;
                                                    final c4a c4aVar16 = c4aVar11;
                                                    final sm1 sm1Var11 = sm1Var8;
                                                    final c4a c4aVar17 = c4aVar12;
                                                    final e4a e4aVar8 = e4aVar7;
                                                    final gt5 gt5Var18 = gt5Var13;
                                                    final gt5 gt5Var19 = gt5Var14;
                                                    final gt5 gt5Var20 = gt5Var15;
                                                    final c4a c4aVar18 = c4aVar13;
                                                    final ut5 ut5Var17 = ut5Var12;
                                                    final ut5 ut5Var18 = ut5Var13;
                                                    final vt5 vt5Var7 = vt5Var5;
                                                    final vt5 vt5Var8 = vt5Var6;
                                                    final gt5 gt5Var21 = gt5Var16;
                                                    final ut5 ut5Var19 = ut5Var14;
                                                    final ut5 ut5Var20 = ut5Var15;
                                                    final gt5 gt5Var22 = gt5Var17;
                                                    final ut5 ut5Var21 = ut5Var16;
                                                    final c4a c4aVar19 = c4aVar14;
                                                    final m7a m7aVar4 = m7aVar3;
                                                    final sm1 sm1Var12 = sm1Var9;
                                                    final a6a a6aVar4 = a6aVar3;
                                                    final c4a c4aVar20 = c4aVar15;
                                                    ekdVar2.b(strName, ul8.N(-302640757, new ut5() { // from class: pe2
                                                        @Override // defpackage.ut5
                                                        public final Object p(Object obj12, Object obj13) {
                                                            uu5 uu5Var6 = (uu5) obj12;
                                                            int iIntValue4 = ((Integer) obj13).intValue();
                                                            if (uu5Var6.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                                                sm1 sm1Var13 = sm1Var10;
                                                                int iOrdinal2 = sm1Var13.ordinal();
                                                                ond ondVar5 = ondVar4;
                                                                sm1 sm1Var14 = sm1Var11;
                                                                c4a c4aVar21 = c4aVar17;
                                                                e4a e4aVar9 = e4aVar8;
                                                                gt5 gt5Var23 = gt5Var20;
                                                                jy1 jy1Var4 = a13.a;
                                                                if (iOrdinal2 == 0) {
                                                                    uu5Var6.i0(-834339583);
                                                                    dwg dwgVar = ondVar5.b;
                                                                    if (sm1Var13 != sm1Var14) {
                                                                        c4aVar21 = null;
                                                                    }
                                                                    boolean zG4 = uu5Var6.g(e4aVar9);
                                                                    Object objT35 = uu5Var6.T();
                                                                    if (zG4 || objT35 == jy1Var4) {
                                                                        objT35 = new qe2(e4aVar9, (byte) 0);
                                                                        uu5Var6.t0(objT35);
                                                                    }
                                                                    sj6.g(dwgVar, c4aVar16, c4aVar21, (gt5) objT35, gt5Var18, gt5Var19, gt5Var23, uu5Var6, 0, 0);
                                                                    uu5Var6.r(false);
                                                                } else if (iOrdinal2 == 1) {
                                                                    uu5Var6.i0(-833724512);
                                                                    dwg dwgVar2 = ondVar5.b;
                                                                    if (sm1Var13 != sm1Var14) {
                                                                        c4aVar21 = null;
                                                                    }
                                                                    boolean zG5 = uu5Var6.g(e4aVar9);
                                                                    Object objT36 = uu5Var6.T();
                                                                    if (zG5 || objT36 == jy1Var4) {
                                                                        objT36 = new qe2(e4aVar9, (byte) 1);
                                                                        uu5Var6.t0(objT36);
                                                                    }
                                                                    h9c.p(dwgVar2, c4aVar18, c4aVar21, (gt5) objT36, ut5Var17, ut5Var18, vt5Var7, vt5Var8, gt5Var21, gt5Var23, uu5Var6, 0, 0);
                                                                    uu5Var6.r(false);
                                                                } else if (iOrdinal2 == 2) {
                                                                    uu5Var6.i0(-832872446);
                                                                    dwg dwgVar3 = ondVar5.b;
                                                                    m7a m7aVar5 = m7aVar4;
                                                                    boolean zI15 = uu5Var6.i(m7aVar5);
                                                                    sm1 sm1Var15 = sm1Var12;
                                                                    boolean zE3 = zI15 | uu5Var6.e(sm1Var15.ordinal());
                                                                    Object objT37 = uu5Var6.T();
                                                                    if (zE3 || objT37 == jy1Var4) {
                                                                        objT37 = new re2(m7aVar5, sm1Var15, (byte) 0);
                                                                        uu5Var6.t0(objT37);
                                                                    }
                                                                    vbb.N(dwgVar3, ut5Var19, ut5Var20, gt5Var22, ut5Var21, gt5Var23, c4aVar19, (et5) objT37, uu5Var6, 0);
                                                                    uu5Var6.r(false);
                                                                } else {
                                                                    if (iOrdinal2 != 3) {
                                                                        throw q8k.g(1220011848, uu5Var6, false);
                                                                    }
                                                                    uu5Var6.i0(-832248881);
                                                                    cf2.a(a6aVar4, c4aVar20, gt5Var23, uu5Var6, 0);
                                                                    uu5Var6.r(false);
                                                                }
                                                            } else {
                                                                uu5Var6.b0();
                                                            }
                                                            return woi.a;
                                                        }
                                                    }, uu5Var5), uu5Var5, 48);
                                                } else {
                                                    uu5Var5.b0();
                                                }
                                                return woi.a;
                                            }
                                        }, uu5Var4), uu5Var4, 1597824, 40);
                                    } else {
                                        uu5Var4.b0();
                                    }
                                    return woi.a;
                                }
                            }, uu5Var3), uu5Var3, 48);
                            e4a e4aVar7 = e4aVarB;
                            boolean zG4 = uu5Var3.g(((ki8) e4aVar7.getValue()).g);
                            Object objT34 = uu5Var3.T();
                            sh9 sh9Var3 = sh9.q;
                            gt5 gt5Var13 = null;
                            if (zG4) {
                                jy1Var = jy1Var3;
                            } else {
                                jy1Var = jy1Var3;
                                if (objT34 != jy1Var) {
                                }
                                v2Var = (v2) objT34;
                                sh9Var2 = (sh9) e4aVar6.getValue();
                                if (sh9Var2 == null || (sh9Var2 = (sh9) ql2.M0(v2Var)) != null) {
                                    sh9Var3 = sh9Var2;
                                }
                                if (sm1Var6 != sm1.q || sm1Var6 == sm1.t) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                zE2 = uu5Var3.e(sm1Var6.ordinal()) | uu5Var3.i(c4aVar6) | uu5Var3.i(c4aVar8) | uu5Var3.i(c4aVar9) | uu5Var3.i(c4aVar10) | uu5Var3.i(m7aVar2);
                                objT25 = uu5Var3.T();
                                if (zE2 || objT25 == jy1Var) {
                                    objT25 = new vn1(sm1Var6, c4aVar6, c4aVar8, c4aVar9, c4aVar10, m7aVar2, (byte) 1);
                                    uu5Var3.t0(objT25);
                                }
                                gt5Var6 = (gt5) objT25;
                                qi8Var2 = qi8Var;
                                zI9 = uu5Var3.i(qi8Var2);
                                objT26 = uu5Var3.T();
                                if (!zI9 || objT26 == jy1Var) {
                                    z9 = false;
                                    final ?? r3 = 0 == true ? 1 : 0;
                                    objT26 = new et5() { // from class: me2
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b9 = r3;
                                            woi woiVar = woi.a;
                                            qi8 qi8Var4 = qi8Var2;
                                            switch (b9) {
                                                case 0:
                                                    qi8Var4.e(lh8.a);
                                                    break;
                                                default:
                                                    qi8Var4.e(ih8.a);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    };
                                    uu5Var3.t0(objT26);
                                } else {
                                    z9 = false;
                                }
                                et5Var = (et5) objT26;
                                zI10 = uu5Var3.i(qi8Var2);
                                objT27 = uu5Var3.T();
                                if (zI10 || objT27 == jy1Var) {
                                    final byte b9 = 1;
                                    objT27 = new et5() { // from class: me2
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b10 = b9;
                                            woi woiVar = woi.a;
                                            qi8 qi8Var4 = qi8Var2;
                                            switch (b10) {
                                                case 0:
                                                    qi8Var4.e(lh8.a);
                                                    break;
                                                default:
                                                    qi8Var4.e(ih8.a);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    };
                                    uu5Var3.t0(objT27);
                                }
                                et5Var2 = (et5) objT27;
                                zeVar = ((ki8) e4aVar7.getValue()).d;
                                if (zeVar == null) {
                                    uu5Var3.i0(1146582675);
                                    uu5Var3.r(z9);
                                    r6 = z9;
                                    jy1Var = jy1Var;
                                    et5Var3 = null;
                                } else {
                                    uu5Var3.i0(1146582676);
                                    zI11 = uu5Var3.i(a6aVar2) | uu5Var3.i(zeVar) | uu5Var3.g(gt5Var10);
                                    objT28 = uu5Var3.T();
                                    if (zI11 || objT28 == jy1Var) {
                                        objT28 = new ma0(a6aVar2, zeVar, gt5Var10, (byte) 2);
                                        uu5Var3.t0(objT28);
                                    }
                                    r6 = 0;
                                    uu5Var3.r(false);
                                    et5Var3 = (et5) objT28;
                                }
                                pr9Var2 = pr9.q;
                                if (z12) {
                                    uu5Var3.i0(1146747751);
                                    hz1.g(sm1Var6, gt5Var6, ao1Var2.a(pr9Var2, xe8.x), uu5Var3, r6);
                                    jy1Var2 = jy1Var;
                                    o62.a(((ki8) e4aVar7.getValue()).d, et5Var, et5Var2, et5Var3, leg.J0(ao1Var2.a(pr9Var2, rg1Var2), 80.0f, 0.0f, 0.0f, 0.0f, 14), uu5Var3, 0);
                                    uu5Var2 = uu5Var3;
                                    uu5Var2.r(false);
                                    ea6Var2 = ea6Var5;
                                    rg1Var = rg1Var2;
                                    ao1Var = ao1Var2;
                                    gt5Var7 = gt5Var10;
                                    e4aVar3 = e4aVar7;
                                    e4aVar4 = e4aVar5;
                                } else {
                                    jy1Var2 = jy1Var;
                                    uu5Var3.i0(1147551581);
                                    String str = ((ki8) e4aVar7.getValue()).i;
                                    String str2 = ((ki8) e4aVar7.getValue()).j;
                                    z10 = ((ki8) e4aVar7.getValue()).k;
                                    if (z8) {
                                        z11 = z10;
                                        if (v2Var.b() > 1) {
                                            uu5Var3.i0(1147954209);
                                            zI13 = uu5Var3.i(c4aVar7);
                                            objT31 = uu5Var3.T();
                                            if (zI13 || objT31 == jy1Var2) {
                                                objT31 = new d2(c4aVar7, (byte) 7);
                                                uu5Var3.t0(objT31);
                                            }
                                            gt5Var13 = (gt5) objT31;
                                            uu5Var3.r(false);
                                        }
                                        ze zeVar2 = ((ki8) e4aVar7.getValue()).d;
                                        zG2 = uu5Var3.g(e4aVar5);
                                        objT29 = uu5Var3.T();
                                        if (zG2 || objT29 == jy1Var2) {
                                            objT29 = new sl1(e4aVar5, (byte) 2);
                                            uu5Var3.t0(objT29);
                                        }
                                        et5 et5Var4 = (et5) objT29;
                                        bchVar2 = bchVar;
                                        boolean zI15 = uu5Var3.i(bchVar2);
                                        x01Var2 = x01Var;
                                        zI12 = zI15 | uu5Var3.i(x01Var2);
                                        objT30 = uu5Var3.T();
                                        if (zI12 || objT30 == jy1Var2) {
                                            objT30 = new tt(bchVar2, x01Var2, (byte) 6);
                                            uu5Var3.t0(objT30);
                                        }
                                        e4aVar3 = e4aVar7;
                                        rg1Var = rg1Var2;
                                        ao1Var = ao1Var2;
                                        gt5Var7 = gt5Var10;
                                        e4aVar4 = e4aVar5;
                                        dm1.a(sm1Var6, gt5Var6, em1Var2, r11, str, str2, z11, gt5Var13, v2Var, sh9Var3, zeVar2, et5Var, et5Var2, et5Var3, et5Var4, (et5) objT30, 0.0f, ao1Var2.a(pr9Var2, rg1Var2), uu5Var3, 3072, 0, 65536);
                                        ea6Var2 = r11;
                                        uu5Var2 = uu5Var3;
                                        uu5Var2.r(false);
                                    } else {
                                        z11 = z10;
                                    }
                                    uu5Var3.i0(1148049937);
                                    uu5Var3.r(false);
                                    ze zeVar3 = ((ki8) e4aVar7.getValue()).d;
                                    zG2 = uu5Var3.g(e4aVar5);
                                    objT29 = uu5Var3.T();
                                    if (zG2) {
                                        objT29 = new sl1(e4aVar5, (byte) 2);
                                        uu5Var3.t0(objT29);
                                    } else {
                                        objT29 = new sl1(e4aVar5, (byte) 2);
                                        uu5Var3.t0(objT29);
                                    }
                                    et5 et5Var5 = (et5) objT29;
                                    bchVar2 = bchVar;
                                    boolean zI16 = uu5Var3.i(bchVar2);
                                    x01Var2 = x01Var;
                                    zI12 = zI16 | uu5Var3.i(x01Var2);
                                    objT30 = uu5Var3.T();
                                    if (zI12) {
                                        objT30 = new tt(bchVar2, x01Var2, (byte) 6);
                                        uu5Var3.t0(objT30);
                                    } else {
                                        objT30 = new tt(bchVar2, x01Var2, (byte) 6);
                                        uu5Var3.t0(objT30);
                                    }
                                    e4aVar3 = e4aVar7;
                                    rg1Var = rg1Var2;
                                    ao1Var = ao1Var2;
                                    gt5Var7 = gt5Var10;
                                    e4aVar4 = e4aVar5;
                                    dm1.a(sm1Var6, gt5Var6, em1Var2, r11, str, str2, z11, gt5Var13, v2Var, sh9Var3, zeVar3, et5Var, et5Var2, et5Var3, et5Var5, (et5) objT30, 0.0f, ao1Var2.a(pr9Var2, rg1Var2), uu5Var3, 3072, 0, 65536);
                                    ea6Var2 = r11;
                                    uu5Var2 = uu5Var3;
                                    uu5Var2.r(false);
                                }
                                i01 i01Var = (i01) zsk.B(qi8Var2.i, uu5Var2).getValue();
                                zI14 = uu5Var2.i(qi8Var2);
                                objT32 = uu5Var2.T();
                                if (!zI14 || objT32 == jy1Var2) {
                                    objT32 = new b0(1, qi8Var2, qi8.class, "onBackendSwitchShown", "onBackendSwitchShown(Lcom/cinopsys/movieshows/ui/screens/syncbackup/BackendSwitch;)V", 0, (byte) 2);
                                    qi8Var3 = qi8Var2;
                                    uu5Var2.t0(objT32);
                                } else {
                                    qi8Var3 = qi8Var2;
                                }
                                gt5 gt5Var14 = (gt5) ((fu5) objT32);
                                sr9 sr9VarA = ao1Var.a(pr9Var2, rg1Var);
                                WeakHashMap weakHashMap = mak.w;
                                float fA = nal.c(e9e.j(uu5Var2).e, uu5Var2).a();
                                if (z12) {
                                    f3 = 16.0f;
                                } else {
                                    f3 = cf2.a;
                                }
                                ayc.c(i01Var, gt5Var14, ea6Var2, leg.J0(sr9VarA, 0.0f, 0.0f, 0.0f, fA + f3 + 0.0f, 7), uu5Var2, 384);
                                if (((Boolean) e4aVar4.getValue()).booleanValue()) {
                                    uu5Var2.i0(1149354448);
                                    ea6Var3 = ea6Var4;
                                    ick.c(n86.f.a(ea6Var3), ul8.N(-1484188425, new oa0(e4aVar4, gt5Var7, (byte) 5), uu5Var2), uu5Var2, 56);
                                    uu5Var2.r(false);
                                } else {
                                    ea6Var3 = ea6Var4;
                                    uu5Var2.i0(1149643709);
                                    uu5Var2.r(false);
                                }
                                ze zeVar4 = ((ki8) e4aVar3.getValue()).d;
                                if (((ki8) e4aVar3.getValue()).f || zeVar4 == null) {
                                    uu5Var2.i0(1150266685);
                                    uu5Var2.r(false);
                                } else {
                                    uu5Var2.i0(1149783302);
                                    ick.c(n86.f.a(ea6Var3), ul8.N(679113784, new oa0(zeVar4, qi8Var3, (byte) 4), uu5Var2), uu5Var2, 56);
                                    uu5Var2.r(false);
                                }
                            }
                            mx6 mx6Var = ((ki8) e4aVar7.getValue()).g;
                            ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                            Iterator it = mx6Var.iterator();
                            while (it.hasNext()) {
                                int iOrdinal2 = ((x73) it.next()).ordinal();
                                Iterator it2 = it;
                                if (iOrdinal2 == 0) {
                                    sh9Var = sh9Var3;
                                } else if (iOrdinal2 == 1) {
                                    sh9Var = sh9.t;
                                } else {
                                    if (iOrdinal2 != 2) {
                                        qp3.c();
                                        return null;
                                    }
                                    sh9Var = sh9.u;
                                }
                                arrayList.add(sh9Var);
                                it = it2;
                            }
                            objT34 = ayc.k0(arrayList);
                            uu5Var3.t0(objT34);
                            v2Var = (v2) objT34;
                            sh9Var2 = (sh9) e4aVar6.getValue();
                            if (sh9Var2 == null) {
                                sh9Var3 = sh9Var2;
                            } else {
                                sh9Var3 = sh9Var2;
                            }
                            if (sm1Var6 != sm1.q) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            zE2 = uu5Var3.e(sm1Var6.ordinal()) | uu5Var3.i(c4aVar6) | uu5Var3.i(c4aVar8) | uu5Var3.i(c4aVar9) | uu5Var3.i(c4aVar10) | uu5Var3.i(m7aVar2);
                            objT25 = uu5Var3.T();
                            if (zE2) {
                                objT25 = new vn1(sm1Var6, c4aVar6, c4aVar8, c4aVar9, c4aVar10, m7aVar2, (byte) 1);
                                uu5Var3.t0(objT25);
                            } else {
                                objT25 = new vn1(sm1Var6, c4aVar6, c4aVar8, c4aVar9, c4aVar10, m7aVar2, (byte) 1);
                                uu5Var3.t0(objT25);
                            }
                            gt5Var6 = (gt5) objT25;
                            qi8Var2 = qi8Var;
                            zI9 = uu5Var3.i(qi8Var2);
                            objT26 = uu5Var3.T();
                            if (zI9) {
                                z9 = false;
                                final byte r4 = 0 == true ? 1 : 0;
                                objT26 = new et5() { // from class: me2
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b10 = r4;
                                        woi woiVar = woi.a;
                                        qi8 qi8Var4 = qi8Var2;
                                        switch (b10) {
                                            case 0:
                                                qi8Var4.e(lh8.a);
                                                break;
                                            default:
                                                qi8Var4.e(ih8.a);
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var3.t0(objT26);
                            } else {
                                z9 = false;
                                final byte r5 = 0 == true ? 1 : 0;
                                objT26 = new et5() { // from class: me2
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b10 = r5;
                                        woi woiVar = woi.a;
                                        qi8 qi8Var4 = qi8Var2;
                                        switch (b10) {
                                            case 0:
                                                qi8Var4.e(lh8.a);
                                                break;
                                            default:
                                                qi8Var4.e(ih8.a);
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var3.t0(objT26);
                            }
                            et5Var = (et5) objT26;
                            zI10 = uu5Var3.i(qi8Var2);
                            objT27 = uu5Var3.T();
                            if (zI10) {
                                final byte b10 = 1;
                                objT27 = new et5() { // from class: me2
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b11 = b10;
                                        woi woiVar = woi.a;
                                        qi8 qi8Var4 = qi8Var2;
                                        switch (b11) {
                                            case 0:
                                                qi8Var4.e(lh8.a);
                                                break;
                                            default:
                                                qi8Var4.e(ih8.a);
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var3.t0(objT27);
                            } else {
                                final byte b11 = 1;
                                objT27 = new et5() { // from class: me2
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b12 = b11;
                                        woi woiVar = woi.a;
                                        qi8 qi8Var4 = qi8Var2;
                                        switch (b12) {
                                            case 0:
                                                qi8Var4.e(lh8.a);
                                                break;
                                            default:
                                                qi8Var4.e(ih8.a);
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var3.t0(objT27);
                            }
                            et5Var2 = (et5) objT27;
                            zeVar = ((ki8) e4aVar7.getValue()).d;
                            if (zeVar == null) {
                                uu5Var3.i0(1146582675);
                                uu5Var3.r(z9);
                                r6 = z9;
                                jy1Var = jy1Var;
                                et5Var3 = null;
                            } else {
                                uu5Var3.i0(1146582676);
                                zI11 = uu5Var3.i(a6aVar2) | uu5Var3.i(zeVar) | uu5Var3.g(gt5Var10);
                                objT28 = uu5Var3.T();
                                if (zI11) {
                                    objT28 = new ma0(a6aVar2, zeVar, gt5Var10, (byte) 2);
                                    uu5Var3.t0(objT28);
                                } else {
                                    objT28 = new ma0(a6aVar2, zeVar, gt5Var10, (byte) 2);
                                    uu5Var3.t0(objT28);
                                }
                                r6 = 0;
                                uu5Var3.r(false);
                                et5Var3 = (et5) objT28;
                            }
                            pr9Var2 = pr9.q;
                            if (z12) {
                                uu5Var3.i0(1146747751);
                                hz1.g(sm1Var6, gt5Var6, ao1Var2.a(pr9Var2, xe8.x), uu5Var3, r6);
                                jy1Var2 = jy1Var;
                                o62.a(((ki8) e4aVar7.getValue()).d, et5Var, et5Var2, et5Var3, leg.J0(ao1Var2.a(pr9Var2, rg1Var2), 80.0f, 0.0f, 0.0f, 0.0f, 14), uu5Var3, 0);
                                uu5Var2 = uu5Var3;
                                uu5Var2.r(false);
                                ea6Var2 = ea6Var5;
                                rg1Var = rg1Var2;
                                ao1Var = ao1Var2;
                                gt5Var7 = gt5Var10;
                                e4aVar3 = e4aVar7;
                                e4aVar4 = e4aVar5;
                            } else {
                                jy1Var2 = jy1Var;
                                uu5Var3.i0(1147551581);
                                String str3 = ((ki8) e4aVar7.getValue()).i;
                                String str4 = ((ki8) e4aVar7.getValue()).j;
                                z10 = ((ki8) e4aVar7.getValue()).k;
                                if (z8) {
                                    z11 = z10;
                                    if (v2Var.b() > 1) {
                                        uu5Var3.i0(1147954209);
                                        zI13 = uu5Var3.i(c4aVar7);
                                        objT31 = uu5Var3.T();
                                        if (zI13) {
                                            objT31 = new d2(c4aVar7, (byte) 7);
                                            uu5Var3.t0(objT31);
                                        } else {
                                            objT31 = new d2(c4aVar7, (byte) 7);
                                            uu5Var3.t0(objT31);
                                        }
                                        gt5Var13 = (gt5) objT31;
                                        uu5Var3.r(false);
                                    }
                                    ze zeVar5 = ((ki8) e4aVar7.getValue()).d;
                                    zG2 = uu5Var3.g(e4aVar5);
                                    objT29 = uu5Var3.T();
                                    if (zG2) {
                                        objT29 = new sl1(e4aVar5, (byte) 2);
                                        uu5Var3.t0(objT29);
                                    } else {
                                        objT29 = new sl1(e4aVar5, (byte) 2);
                                        uu5Var3.t0(objT29);
                                    }
                                    et5 et5Var6 = (et5) objT29;
                                    bchVar2 = bchVar;
                                    boolean zI17 = uu5Var3.i(bchVar2);
                                    x01Var2 = x01Var;
                                    zI12 = zI17 | uu5Var3.i(x01Var2);
                                    objT30 = uu5Var3.T();
                                    if (zI12) {
                                        objT30 = new tt(bchVar2, x01Var2, (byte) 6);
                                        uu5Var3.t0(objT30);
                                    } else {
                                        objT30 = new tt(bchVar2, x01Var2, (byte) 6);
                                        uu5Var3.t0(objT30);
                                    }
                                    e4aVar3 = e4aVar7;
                                    rg1Var = rg1Var2;
                                    ao1Var = ao1Var2;
                                    gt5Var7 = gt5Var10;
                                    e4aVar4 = e4aVar5;
                                    dm1.a(sm1Var6, gt5Var6, em1Var2, r11, str3, str4, z11, gt5Var13, v2Var, sh9Var3, zeVar5, et5Var, et5Var2, et5Var3, et5Var6, (et5) objT30, 0.0f, ao1Var2.a(pr9Var2, rg1Var2), uu5Var3, 3072, 0, 65536);
                                    ea6Var2 = r11;
                                    uu5Var2 = uu5Var3;
                                    uu5Var2.r(false);
                                } else {
                                    z11 = z10;
                                }
                                uu5Var3.i0(1148049937);
                                uu5Var3.r(false);
                                ze zeVar6 = ((ki8) e4aVar7.getValue()).d;
                                zG2 = uu5Var3.g(e4aVar5);
                                objT29 = uu5Var3.T();
                                if (zG2) {
                                    objT29 = new sl1(e4aVar5, (byte) 2);
                                    uu5Var3.t0(objT29);
                                } else {
                                    objT29 = new sl1(e4aVar5, (byte) 2);
                                    uu5Var3.t0(objT29);
                                }
                                et5 et5Var7 = (et5) objT29;
                                bchVar2 = bchVar;
                                boolean zI18 = uu5Var3.i(bchVar2);
                                x01Var2 = x01Var;
                                zI12 = zI18 | uu5Var3.i(x01Var2);
                                objT30 = uu5Var3.T();
                                if (zI12) {
                                    objT30 = new tt(bchVar2, x01Var2, (byte) 6);
                                    uu5Var3.t0(objT30);
                                } else {
                                    objT30 = new tt(bchVar2, x01Var2, (byte) 6);
                                    uu5Var3.t0(objT30);
                                }
                                e4aVar3 = e4aVar7;
                                rg1Var = rg1Var2;
                                ao1Var = ao1Var2;
                                gt5Var7 = gt5Var10;
                                e4aVar4 = e4aVar5;
                                dm1.a(sm1Var6, gt5Var6, em1Var2, r11, str3, str4, z11, gt5Var13, v2Var, sh9Var3, zeVar6, et5Var, et5Var2, et5Var3, et5Var7, (et5) objT30, 0.0f, ao1Var2.a(pr9Var2, rg1Var2), uu5Var3, 3072, 0, 65536);
                                ea6Var2 = r11;
                                uu5Var2 = uu5Var3;
                                uu5Var2.r(false);
                            }
                            i01 i01Var2 = (i01) zsk.B(qi8Var2.i, uu5Var2).getValue();
                            zI14 = uu5Var2.i(qi8Var2);
                            objT32 = uu5Var2.T();
                            if (zI14) {
                                objT32 = new b0(1, qi8Var2, qi8.class, "onBackendSwitchShown", "onBackendSwitchShown(Lcom/cinopsys/movieshows/ui/screens/syncbackup/BackendSwitch;)V", 0, (byte) 2);
                                qi8Var3 = qi8Var2;
                                uu5Var2.t0(objT32);
                            } else {
                                objT32 = new b0(1, qi8Var2, qi8.class, "onBackendSwitchShown", "onBackendSwitchShown(Lcom/cinopsys/movieshows/ui/screens/syncbackup/BackendSwitch;)V", 0, (byte) 2);
                                qi8Var3 = qi8Var2;
                                uu5Var2.t0(objT32);
                            }
                            gt5 gt5Var15 = (gt5) ((fu5) objT32);
                            sr9 sr9VarA2 = ao1Var.a(pr9Var2, rg1Var);
                            WeakHashMap weakHashMap2 = mak.w;
                            float fA2 = nal.c(e9e.j(uu5Var2).e, uu5Var2).a();
                            if (z12) {
                                f3 = 16.0f;
                            } else {
                                f3 = cf2.a;
                            }
                            ayc.c(i01Var2, gt5Var15, ea6Var2, leg.J0(sr9VarA2, 0.0f, 0.0f, 0.0f, fA2 + f3 + 0.0f, 7), uu5Var2, 384);
                            if (((Boolean) e4aVar4.getValue()).booleanValue()) {
                                uu5Var2.i0(1149354448);
                                ea6Var3 = ea6Var4;
                                ick.c(n86.f.a(ea6Var3), ul8.N(-1484188425, new oa0(e4aVar4, gt5Var7, (byte) 5), uu5Var2), uu5Var2, 56);
                                uu5Var2.r(false);
                            } else {
                                ea6Var3 = ea6Var4;
                                uu5Var2.i0(1149643709);
                                uu5Var2.r(false);
                            }
                            ze zeVar7 = ((ki8) e4aVar3.getValue()).d;
                            if (((ki8) e4aVar3.getValue()).f) {
                                uu5Var2.i0(1150266685);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(1150266685);
                                uu5Var2.r(false);
                            }
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 3072, 6);
            } else {
                uu5Var.i0(-1714389723);
                tn1.a(0, uu5Var, v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.n, qt.e));
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b9 = 1;
                ut5Var = new ut5() { // from class: xe2
                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        byte b10 = b9;
                        woi woiVar = woi.a;
                        int i6 = i;
                        switch (b10) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iK = nal.K(i6 | 1);
                                cf2.b(ondVar, m7aVar, a6aVar, gt5Var, (uu5) obj3, iK);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iK2 = nal.K(i6 | 1);
                                cf2.b(ondVar, m7aVar, a6aVar, gt5Var, (uu5) obj3, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b10 = 0;
            ut5Var = new ut5() { // from class: xe2
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    byte b11 = b10;
                    woi woiVar = woi.a;
                    int i6 = i;
                    switch (b11) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iK = nal.K(i6 | 1);
                            cf2.b(ondVar, m7aVar, a6aVar, gt5Var, (uu5) obj3, iK);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iK2 = nal.K(i6 | 1);
                            cf2.b(ondVar, m7aVar, a6aVar, gt5Var, (uu5) obj3, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }
}
