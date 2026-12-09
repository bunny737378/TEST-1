package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qw4 {
    public static final List a = bn1.O(new k3b(Double.valueOf(5.0d), new wl2(-46696009723543552L)), new k3b(Double.valueOf(6.0d), new wl2(-26398956355321856L)), new k3b(Double.valueOf(7.0d), new wl2(-13684281201131520L)), new k3b(Double.valueOf(7.6d), new wl2(-9963546737639424L)), new k3b(Double.valueOf(8.2d), new wl2(-24260328929886208L)), new k3b(Double.valueOf(8.8d), new wl2(-45087999737724928L)), new k3b(Double.valueOf(9.4d), new wl2(-21123886112309248L)));
    public static final long b = -67536316325167104L;
    public static final float c = 44.0f;
    public static final float d = 112.0f;
    public static final float e = 36.0f;
    public static final float f = 34.0f;
    public static final float g = 4.0f;
    public static final float h = 56.0f;
    public static final float i = 150.0f;
    public static final float j = 44.0f;

    public static final void a(v2 v2Var, sr9 sr9Var, v2 v2Var2, boolean z, String str, Integer num, boolean z2, tdb tdbVar, cn cnVar, ut5 ut5Var, String str2, String str3, gt5 gt5Var, gt5 gt5Var2, boolean z3, uu5 uu5Var, int i2) {
        int i3;
        dw4 dw4Var;
        e4a e4aVar;
        ut5 ut5Var2;
        uu5 uu5Var2 = uu5Var;
        v2Var.getClass();
        uu5Var2.k0(1546576659);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(v2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.g(v2Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var2.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var2.g(str) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i3 |= uu5Var2.g(num) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= uu5Var2.h(z2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= uu5Var2.g(tdbVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= uu5Var2.i(cnVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= uu5Var2.i(ut5Var) ? 536870912 : 268435456;
        }
        int i4 = i3;
        int i5 = (uu5Var2.g(str2) ? 4 : 2) | (uu5Var2.g(str3) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128) | (uu5Var2.i(gt5Var2) ? 2048 : 1024) | (uu5Var2.h(z3) ? 16384 : 8192);
        if (uu5Var2.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 9363) == 9362) ? false : true)) {
            Object[] objArr = new Object[0];
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new ee4((byte) 8);
                uu5Var2.t0(objT);
            }
            e4a e4aVar2 = (e4a) bf3.W(objArr, (et5) objT, uu5Var2, 48);
            if (z3) {
                dw4Var = dw4.q;
            } else {
                dw4Var = v2Var.b() >= 2 ? dw4.t : dw4.u;
            }
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new fw4((byte) 0);
                uu5Var2.t0(objT2);
            }
            rn3.b(dw4Var, null, (gt5) objT2, null, "episodeRatingsRow", null, ul8.N(-530517698, new b6(sr9Var, e4aVar2, (byte) 2), uu5Var2), uu5Var2, 1597824, 42);
            if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                uu5Var2.i0(1953061688);
                if (ut5Var == null) {
                    uu5Var2.i0(1953578860);
                    uu5Var2.r(false);
                    ut5Var2 = null;
                    e4aVar = e4aVar2;
                } else {
                    uu5Var2.i0(1953578861);
                    e4aVar = e4aVar2;
                    boolean zG = uu5Var2.g(e4aVar) | uu5Var2.g(ut5Var);
                    Object objT3 = uu5Var2.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new qm4(ut5Var, e4aVar, (byte) 1);
                        uu5Var2.t0(objT3);
                    }
                    ut5Var2 = (ut5) objT3;
                    uu5Var2.r(false);
                }
                ut5 ut5Var3 = ut5Var2;
                boolean zG2 = uu5Var2.g(e4aVar);
                Object objT4 = uu5Var2.T();
                if (zG2 || objT4 == jy1Var) {
                    objT4 = new l94(e4aVar, (byte) 19);
                    uu5Var2.t0(objT4);
                }
                d(v2Var, (et5) objT4, v2Var2, z, str, num, z2, tdbVar, cnVar, ut5Var3, str2, str3, gt5Var, gt5Var2, uu5Var2, i4 & 268435342, i5 & 8190);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1953797039);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ow4(v2Var, sr9Var, v2Var2, z, str, num, z2, tdbVar, cnVar, ut5Var, str2, str3, gt5Var, gt5Var2, z3, i2);
        }
    }

    public static final void b(int i2, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(1923950803);
        int i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(leg.H0(ttf.f(sr9Var, 1.0f), 16.0f, 0.0f, 2), j))));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i2, (byte) 5);
        }
    }

    public static final void c(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1369230359);
        int i3 = i2 | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            gjg.c(et5Var, leg.H0(ttf.f(sr9Var, 1.0f), 16.0f, 0.0f, 2), false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.r), 0L, 0.0f, 0.0f, null, null, lyb.s, uu5Var, i3 & 14, 996);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xf(et5Var, sr9Var, i2, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:241:0x0448  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r67v0, types: [uu5] */
    public static final void d(final v2 v2Var, final et5 et5Var, final v2 v2Var2, final boolean z, final String str, final Integer num, final boolean z2, final tdb tdbVar, final cn cnVar, final ut5 ut5Var, final String str2, final String str3, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        int i5;
        gt5 gt5Var3;
        gt5 gt5Var4;
        boolean z3;
        ?? arrayList;
        Integer num2;
        gvc gvcVar;
        String strL;
        boolean z4;
        boolean z5;
        vtc vtcVar;
        Object mxcVar;
        int i6;
        int i7;
        et5Var.getClass();
        uu5Var.k0(-403733033);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(v2Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.g(v2Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.g(str) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= uu5Var.g(num) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var.h(z2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.g(tdbVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= uu5Var.i(cnVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= uu5Var.i(ut5Var) ? 536870912 : 268435456;
        }
        int i8 = i4;
        if ((i3 & 6) == 0) {
            i5 = (uu5Var.g(str2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= uu5Var.g(str3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= uu5Var.i(gt5Var2) ? 2048 : 1024;
        }
        int i9 = i5;
        if (uu5Var.Y(i8 & 1, ((i8 & 306783379) == 306783378 && (i9 & 1171) == 1170) ? false : true)) {
            int i10 = i8 & 14;
            boolean z6 = i10 == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z6 || objT == obj) {
                if (!v2Var.isEmpty()) {
                    Iterator it = v2Var.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z3 = false;
                            break;
                        } else if (((gvc) it.next()).d != null) {
                            z3 = true;
                            break;
                        }
                    }
                } else {
                    z3 = false;
                    break;
                }
                objT = Boolean.valueOf(z3);
                uu5Var.t0(objT);
            }
            boolean zBooleanValue = ((Boolean) objT).booleanValue();
            Object[] objArr = new Object[0];
            boolean z7 = (i9 & 14) == 4;
            Object objT2 = uu5Var.T();
            if (z7 || objT2 == obj) {
                objT2 = new om4(str2, (byte) 3);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT2, uu5Var, 0);
            Object[] objArr2 = new Object[0];
            boolean z8 = (i9 & 112) == 32;
            Object objT3 = uu5Var.T();
            if (z8 || objT3 == obj) {
                objT3 = new om4(str3, (byte) 4);
                uu5Var.t0(objT3);
            }
            e4a e4aVar2 = (e4a) bf3.W(objArr2, (et5) objT3, uu5Var, 0);
            Object[] objArr3 = new Object[0];
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = new ee4((byte) 9);
                uu5Var.t0(objT4);
            }
            e4a e4aVar3 = (e4a) bf3.W(objArr3, (et5) objT4, uu5Var, 48);
            vtc vtcVar2 = (vtc) e4aVar.getValue();
            boolean z9 = cnVar != null;
            vtcVar2.getClass();
            vtc vtcVar3 = vtc.u;
            vtc vtcVar4 = vtc.q;
            vtc vtcVar5 = vtc.t;
            if ((vtcVar2 == vtcVar5 && !z9) || (vtcVar2 == vtcVar3 && !zBooleanValue)) {
                vtcVar2 = vtcVar4;
            }
            boolean zE = uu5Var.e(vtcVar2.ordinal()) | uu5Var.i(cnVar);
            Object objT5 = uu5Var.T();
            if (zE || objT5 == obj) {
                objT5 = new p6((byte) 18, null, vtcVar2, cnVar);
                uu5Var.t0(objT5);
            }
            jn4.h((ut5) objT5, uu5Var, vtcVar2);
            boolean zE2 = (i10 == 4) | uu5Var.e(vtcVar2.ordinal()) | uu5Var.g(cnVar != null ? cnVar.c : null);
            Object objT6 = uu5Var.T();
            if (zE2 || objT6 == obj) {
                tdb tdbVar2 = cnVar != null ? cnVar.c : null;
                int iOrdinal = vtcVar2.ordinal();
                if (iOrdinal == 0) {
                    arrayList = v2Var;
                } else if (iOrdinal == 1) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = v2Var.iterator();
                    while (it2.hasNext()) {
                        tdb tdbVar3 = tdbVar2;
                        gvc gvcVar2 = (gvc) it2.next();
                        Iterator it3 = it2;
                        Integer num3 = gvcVar2.e;
                        k3b k3bVar = (num3 == null || (num2 = gvcVar2.f) == null) ? null : new k3b(new k3b(num3, num2), gvcVar2);
                        if (k3bVar != null) {
                            arrayList2.add(k3bVar);
                        }
                        it2 = it3;
                        tdbVar2 = tdbVar3;
                    }
                    tdb tdbVar4 = tdbVar2;
                    Map mapB0 = jk8.b0(arrayList2);
                    List listN1 = ql2.n1((tdbVar4 == null ? np4.q : tdbVar4).entrySet(), v76.y(new ysc((byte) 11), new ysc((byte) 12)));
                    ArrayList arrayList3 = new ArrayList(rl2.t0(listN1, 10));
                    Iterator it4 = listN1.iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry = (Map.Entry) it4.next();
                        k3b k3bVar2 = (k3b) entry.getKey();
                        bw4 bw4Var = (bw4) entry.getValue();
                        Iterator it5 = it4;
                        Object obj2 = k3bVar2.q;
                        Integer num4 = (Integer) k3bVar2.t;
                        String strX = lt4.x(((Integer) obj2).intValue(), num4.intValue());
                        double d2 = bw4Var.a;
                        Integer num5 = bw4Var.b;
                        gvc gvcVar3 = (gvc) mapB0.get(k3bVar2);
                        Double d3 = gvcVar3 != null ? gvcVar3.d : null;
                        Integer num6 = (Integer) k3bVar2.q;
                        gvc gvcVar4 = (gvc) mapB0.get(k3bVar2);
                        arrayList3.add(new gvc(strX, d2, num5, d3, num6, num4, gvcVar4 != null ? gvcVar4.g : null));
                        it4 = it5;
                    }
                    arrayList = arrayList3;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return;
                    }
                    arrayList = new ArrayList();
                    Iterator it6 = v2Var.iterator();
                    while (it6.hasNext()) {
                        gvc gvcVar5 = (gvc) it6.next();
                        Iterator it7 = it6;
                        Double d4 = gvcVar5.d;
                        if (d4 != null) {
                            double dDoubleValue = d4.doubleValue();
                            String str4 = gvcVar5.a;
                            Integer num7 = gvcVar5.e;
                            Integer num8 = gvcVar5.f;
                            String str5 = gvcVar5.g;
                            str4.getClass();
                            gvcVar = new gvc(str4, dDoubleValue, null, null, num7, num8, str5);
                        } else {
                            gvcVar = null;
                        }
                        if (gvcVar != null) {
                            arrayList.add(gvcVar);
                        }
                        it6 = it7;
                    }
                }
                objT6 = ayc.k0(arrayList);
                uu5Var.t0(objT6);
            }
            v2 v2Var3 = (v2) objT6;
            uu5Var.i0(-1913927956);
            pw7 pw7VarW = bn1.w();
            if (str == null) {
                strL = cg5.l(uu5Var, -34042900, R.string.chart_legend_community, uu5Var, false);
            } else {
                uu5Var.i0(-34043396);
                uu5Var.r(false);
                strL = str;
            }
            pw7VarW.add(new w1g(vtcVar4, strL, num, z2, null, 16));
            if (cnVar != null) {
                pw7VarW.add(new w1g(vtcVar5, cnVar.a, cnVar.b, false, null, 16));
            }
            if (zBooleanValue) {
                uu5Var.i0(-1055074830);
                pw7VarW.add(new w1g(vtcVar3, ual.d0(R.string.chart_legend_you, uu5Var), null, false, p7b.W(), 12));
                z4 = false;
                uu5Var.r(false);
            } else {
                z4 = false;
                uu5Var.i0(-1054872059);
                uu5Var.r(false);
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            uu5Var.r(z4);
            if (vtcVar2 != vtcVar5) {
                z5 = false;
            } else {
                if ((cnVar != null ? cnVar.c : null) == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            boolean zG = uu5Var.g(v2Var3) | (i10 == 4) | uu5Var.h(z5);
            Object objT7 = uu5Var.T();
            if (zG || objT7 == obj) {
                v2 v2Var4 = z5 ? v2Var : v2Var3;
                ArrayList arrayList4 = new ArrayList();
                Iterator it8 = v2Var4.iterator();
                while (it8.hasNext()) {
                    Integer num9 = ((gvc) it8.next()).e;
                    if (num9 != null) {
                        arrayList4.add(num9);
                    }
                }
                objT7 = Integer.valueOf(ql2.y1(ql2.C1(arrayList4)).size());
                uu5Var.t0(objT7);
            }
            int iIntValue = ((Number) objT7).intValue();
            boolean z10 = iIntValue > 1;
            boolean zG2 = uu5Var.g(v2Var3);
            Object objT8 = uu5Var.T();
            if (zG2 || objT8 == obj) {
                objT8 = tl8.B(null);
                uu5Var.t0(objT8);
            }
            e4a e4aVar4 = (e4a) objT8;
            boolean zG3 = uu5Var.g(v2Var3) | uu5Var.e(vtcVar2.ordinal()) | uu5Var.g(cnVar) | uu5Var.h(z10) | uu5Var.e(iIntValue) | uu5Var.e(((rxc) e4aVar2.getValue()).ordinal());
            Object objT9 = uu5Var.T();
            if (zG3 || objT9 == obj) {
                vtcVar = vtcVar2;
                i6 = 2048;
                i7 = 256;
                mxcVar = new mxc(v2Var3, vtcVar, cnVar, z10, iIntValue, (rxc) e4aVar2.getValue());
                uu5Var.t0(mxcVar);
            } else {
                vtcVar = vtcVar2;
                i6 = 2048;
                mxcVar = objT9;
                i7 = 256;
            }
            s10 s10Var = new s10(pw7VarN, vtcVar, z10, e4aVar3, z, v2Var, (mxc) mxcVar, v2Var2, tdbVar, e4aVar4, ut5Var);
            vtc vtcVar6 = vtcVar;
            boolean z11 = z10;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-792929936, s10Var, uu5Var), uu5Var, ((i8 >> 3) & 14) | 12582912, 126);
            if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                uu5Var.i0(-1698159839);
                boolean zG4 = uu5Var.g(e4aVar) | ((i9 & 896) == i7);
                Object objT10 = uu5Var.T();
                if (zG4 || objT10 == obj) {
                    gt5Var3 = gt5Var;
                    objT10 = new fp2(gt5Var3, e4aVar, (byte) 8);
                    uu5Var.t0(objT10);
                } else {
                    gt5Var3 = gt5Var;
                }
                gt5 gt5Var5 = (gt5) objT10;
                rxc rxcVar = (rxc) e4aVar2.getValue();
                boolean zG5 = uu5Var.g(e4aVar2) | ((i9 & 7168) == i6);
                Object objT11 = uu5Var.T();
                if (zG5 || objT11 == obj) {
                    gt5Var4 = gt5Var2;
                    objT11 = new fp2(gt5Var4, e4aVar2, (byte) 9);
                    uu5Var.t0(objT11);
                } else {
                    gt5Var4 = gt5Var2;
                }
                gt5 gt5Var6 = (gt5) objT11;
                boolean zG6 = uu5Var.g(e4aVar3);
                Object objT12 = uu5Var.T();
                if (zG6 || objT12 == obj) {
                    objT12 = new l94(e4aVar3, (byte) 16);
                    uu5Var.t0(objT12);
                }
                k(pw7VarN, vtcVar6, gt5Var5, z11, rxcVar, gt5Var6, (et5) objT12, uu5Var, 0);
                uu5Var.r(false);
            } else {
                gt5Var3 = gt5Var;
                gt5Var4 = gt5Var2;
                uu5Var.i0(-1697719701);
                uu5Var.r(false);
            }
        } else {
            gt5Var3 = gt5Var;
            gt5Var4 = gt5Var2;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final gt5 gt5Var7 = gt5Var4;
            final gt5 gt5Var8 = gt5Var3;
            f0dVarW.d = new ut5() { // from class: pw4
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    qw4.d(v2Var, et5Var, v2Var2, z, str, num, z2, tdbVar, cnVar, ut5Var, str2, str3, gt5Var8, gt5Var7, (uu5) obj3, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(int i2, gvc gvcVar, boolean z, sr9 sr9Var, et5 et5Var, uu5 uu5Var, int i3) {
        int i4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1741404328);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var2.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var2.g(gvcVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var2.h(z) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var2.g(sr9Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= uu5Var2.i(et5Var) ? 16384 : 8192;
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            double dQ = ((double) ul8.Q(gvcVar.b * 10.0d)) / 10.0d;
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, sr9Var);
            zk4 zk4Var = sl8.a;
            long jG = qf2.g(wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.r), uu5Var2);
            dl6 dl6Var = qt.e;
            sr9 sr9VarG0 = leg.G0(ayc.q(v76.w(sr9VarH, jG, dl6Var), false, null, null, et5Var, 15), 12.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var2, 54);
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
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            tn1.a(0, uu5Var2, v76.w(dtk.g(ttf.p(pr9.q, 10.0f), khd.a), v(dQ), dl6Var));
            r4h.b(ual.d0(i2, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 0, 0, 131066);
            r4h.b(cg5.m(gvcVar.a, " ", z ? String.valueOf((int) dQ) : String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dQ)}, 1))), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 1572864, 24960, 110526);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c50(i2, gvcVar, z, sr9Var, et5Var, i3);
        }
    }

    public static final void f(gvc gvcVar, gvc gvcVar2, boolean z, gt5 gt5Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(248363420);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(gvcVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(gvcVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 2048 : 1024;
        }
        int i4 = i3;
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            int i5 = i4 & 7168;
            boolean z2 = (i5 == 2048) | ((i4 & 14) == 4);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new mw4(gt5Var, gvcVar, (byte) 0);
                uu5Var.t0(objT);
            }
            e(R.string.chart_best, gvcVar, z, xj7Var, (et5) objT, uu5Var, ((i4 << 3) & 112) | (i4 & 896));
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var2 = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            boolean z3 = (i5 == 2048) | ((i4 & 112) == 32);
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == jy1Var) {
                objT2 = new mw4(gt5Var, gvcVar2, (byte) 1);
                uu5Var.t0(objT2);
            }
            e(R.string.chart_worst, gvcVar2, z, xj7Var2, (et5) objT2, uu5Var, i4 & 1008);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2(gvcVar, gvcVar2, z, gt5Var, i2, (byte) 2);
        }
    }

    public static final void g(String str, lqd lqdVar, cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        uu5Var.k0(1693662812);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(lqdVar) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            zk4 zk4Var = sl8.a;
            r4h.b(str, ttf.t(pr9Var, f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, (i3 & 14) | 48, 0, 131064);
            uu5Var2 = uu5Var;
            sr9 sr9VarC0 = bf3.c0(pr9Var, lqdVar, false);
            xhd xhdVarA2 = uhd.a(new ee0(g, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarC0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            bjb.v(6, cz2Var, uu5Var2, true, true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(str, lqdVar, cz2Var, i2, (byte) 11);
        }
    }

    public static final void h(int i2, int i3, uu5 uu5Var) {
        uu5Var.k0(-941758436);
        int i4 = (uu5Var.e(i2) ? 4 : 2) | i3;
        if (uu5Var.Y(i4 & 1, (i4 & 3) != 2)) {
            String strD0 = ual.d0(i2, uu5Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, leg.J0(pr9.q, 4.0f, 0.0f, 0.0f, 8.0f, 6), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.m, uu5Var, 0, 0, 131064);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tk(i2, i3, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0205  */
    public static final void i(final gvc gvcVar, final float f2, final boolean z, final boolean z2, final boolean z3, final et5 et5Var, uu5 uu5Var, final int i2) {
        uu5 uu5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        long jC;
        long j2;
        Object obj;
        long j3;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        rg1 rg1Var = xe8.y;
        uu5Var.k0(-1614002755);
        int i3 = i2 | (uu5Var.g(gvcVar) ? 4 : 2) | (uu5Var.d(f2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            float f3 = 8.0f;
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            sr9 sr9VarD = pr9.q;
            za7 za7Var = ci7.l0;
            float f4 = e;
            if (gvcVar == null) {
                uu5Var.i0(-596943515);
                sr9 sr9VarH = ttf.h(ttf.t(sr9VarD, f2), f4);
                zk4 zk4Var = sl8.a;
                sr9 sr9VarR = bv3.r(sr9VarH, new ud4(wl2.c(0.3f, ((pl8) uu5Var.k(zk4Var)).a.s), f3, (byte) 1));
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarR);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, wa9VarC);
                tl8.P(e00Var3, uu5Var, scbVarM);
                tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF0);
                r4h.b("–", null, wl2.c(0.4f, ((pl8) uu5Var.k(zk4Var)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 6, 0, 131066);
                uu5Var.r(true);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(gvcVar, f2, z, z2, z3, et5Var, i2, b2) { // from class: nw4
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ gvc t;
                    public final /* synthetic */ float u;
                    public final /* synthetic */ boolean v;
                    public final /* synthetic */ boolean w;
                    public final /* synthetic */ boolean x;
                    public final /* synthetic */ et5 y;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iK = nal.K(1);
                                qw4.i(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj2, iK);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iK2 = nal.K(1);
                                qw4.i(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj2, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(-596359227);
                uu5Var.r(false);
                double dQ = ((double) ul8.Q(gvcVar.b * 10.0d)) / 10.0d;
                long jV = v(dQ);
                String strValueOf = z ? String.valueOf((int) dQ) : String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dQ)}, 1));
                zk4 zk4Var2 = sl8.a;
                String str = strValueOf;
                long j4 = ((pl8) uu5Var.k(zk4Var2)).a.q;
                sr9 sr9VarG = dtk.g(ttf.h(ttf.t(sr9VarD, f2), f4), z3gVar);
                if (z2) {
                    jC = wl2.c(0.45f, jV);
                    j2 = jV;
                } else {
                    jC = jV;
                    j2 = jC;
                }
                sr9 sr9VarW = v76.w(sr9VarG, jC, qt.e);
                if (z3) {
                    sr9VarD = ual.d(sr9VarD, 2.0f, j4, z3gVar);
                }
                sr9 sr9VarQ = ayc.q(sr9VarW.K(sr9VarD), false, null, null, et5Var, 15);
                boolean zG = ((i3 & 14) == 4) | uu5Var.g(str);
                Object objT = uu5Var.T();
                if (zG) {
                    zh1 zh1Var = new zh1(gvcVar, str, (byte) 21);
                    uu5Var.t0(zh1Var);
                    obj = zh1Var;
                } else {
                    obj = objT;
                    if (objT == a13.a) {
                        zh1 zh1Var2 = new zh1(gvcVar, str, (byte) 21);
                        uu5Var.t0(zh1Var2);
                        obj = zh1Var2;
                    }
                }
                sr9 sr9VarB = a8e.b(sr9VarQ, false, (gt5) obj);
                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarB);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, wa9VarC2);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                if (z2) {
                    uu5Var.i0(272966604);
                    j3 = ((pl8) uu5Var.k(zk4Var2)).a.q;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(272967087);
                    uu5Var.r(false);
                    j3 = rn3.I(j2) > 0.22f ? b : -4294967296L;
                }
                r4h.b(str, null, j3, null, qt.D(13), new fo5(z2 ? 1 : 0), po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 1597440, 0, 262026);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2 = uu5Var;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(gvcVar, f2, z, z2, z3, et5Var, i2, b3) { // from class: nw4
                public final /* synthetic */ byte q;
                public final /* synthetic */ gvc t;
                public final /* synthetic */ float u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ et5 y;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iK = nal.K(1);
                            qw4.i(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj2, iK);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iK2 = nal.K(1);
                            qw4.i(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj2, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void j(mxc mxcVar, v2 v2Var, tdb tdbVar, k3b k3bVar, gt5 gt5Var, d5g d5gVar, ut5 ut5Var, uu5 uu5Var, int i2) {
        pr9 pr9Var;
        vtc vtcVar;
        boolean z;
        Object obj;
        cn cnVar;
        uu5Var.k0(-213765841);
        int i3 = i2 | (uu5Var.g(mxcVar) ? 4 : 2) | (uu5Var.g(v2Var) ? 32 : 16) | (uu5Var.g(tdbVar) ? 256 : 128) | (uu5Var.g(k3bVar) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(ut5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            boolean z2 = mxcVar.d;
            v2 v2Var2 = mxcVar.a;
            vtc vtcVar2 = mxcVar.b;
            rxc rxcVar = mxcVar.f;
            boolean z3 = (z2 && rxcVar == rxc.t) ? false : true;
            boolean z4 = z2 && rxcVar != rxc.u;
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var2);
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
            if (z3) {
                uu5Var.i0(-1085181496);
                int i4 = i3 << 9;
                pr9Var = pr9Var2;
                vtcVar = vtcVar2;
                z = false;
                aab.e(v2Var2, null, null, vtcVar2 == vtc.q ? v2Var : dvf.t, false, false, k3bVar, gt5Var, uu5Var, (3670016 & i4) | 196656 | (i4 & 29360128), 20);
                uu5Var.r(false);
            } else {
                pr9Var = pr9Var2;
                vtcVar = vtcVar2;
                z = false;
                uu5Var.i0(-1084780759);
                uu5Var.r(false);
            }
            Iterator<E> it = v2Var2.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                gvc gvcVar = (gvc) next;
                if (e77.i(gvcVar.e, k3bVar != null ? (Integer) k3bVar.q : null)) {
                    if (e77.i(gvcVar.f, k3bVar != null ? (Integer) k3bVar.t : null)) {
                        obj = next;
                        break;
                    }
                }
            }
            q((gvc) obj, ut5Var, uu5Var, (i3 >> 15) & 112);
            if (z4) {
                bvc.p(8.0f, -1084545190, uu5Var, uu5Var, pr9Var);
                boolean z5 = vtcVar == vtc.u ? true : z;
                byte b2 = 25;
                if (vtcVar == vtc.t && (cnVar = mxcVar.c) != null) {
                    b2 = cnVar.e;
                }
                int i5 = i3 << 3;
                l(v2Var2, tdbVar, z5, b2, k3bVar, gt5Var, d5gVar, ttf.f(pr9Var, 1.0f), uu5Var, ((i3 >> 3) & 112) | 12582912 | (57344 & i5) | (i5 & 458752) | 1572864);
                uu5Var.r(z);
            } else {
                uu5Var.i0(-1083792727);
                uu5Var.r(z);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gw4(mxcVar, v2Var, tdbVar, k3bVar, gt5Var, d5gVar, ut5Var, i2, (byte) 1);
        }
    }

    public static final void k(pw7 pw7Var, vtc vtcVar, gt5 gt5Var, boolean z, rxc rxcVar, gt5 gt5Var2, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-469419418);
        int i3 = i2 | (uu5Var.g(pw7Var) ? 4 : 2) | (uu5Var.e(vtcVar.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.e(rxcVar.ordinal()) ? 16384 : 8192) | (uu5Var.i(gt5Var2) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-190110273, new ld0(pw7Var, z, vtcVar, gt5Var, rxcVar, gt5Var2), uu5Var), uu5Var, ((i3 >> 18) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pt0(pw7Var, vtcVar, gt5Var, z, rxcVar, gt5Var2, et5Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x02de  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:163:0x0303  */
    /* JADX WARN: Code duplicated, block: B:165:0x0318  */
    /* JADX WARN: Code duplicated, block: B:169:0x0326  */
    /* JADX WARN: Code duplicated, block: B:172:0x0334  */
    /* JADX WARN: Code duplicated, block: B:173:0x0339  */
    /* JADX WARN: Code duplicated, block: B:175:0x0343  */
    /* JADX WARN: Code duplicated, block: B:176:0x0346  */
    /* JADX WARN: Code duplicated, block: B:179:0x0361  */
    /* JADX WARN: Code duplicated, block: B:185:0x0378  */
    /* JADX WARN: Code duplicated, block: B:186:0x037b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0385  */
    /* JADX WARN: Code duplicated, block: B:191:0x039e  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ae A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:206:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:207:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:211:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:218:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:226:0x042f  */
    /* JADX WARN: Code duplicated, block: B:228:0x043e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0440  */
    /* JADX WARN: Code duplicated, block: B:233:0x0459  */
    /* JADX WARN: Code duplicated, block: B:234:0x045b  */
    /* JADX WARN: Code duplicated, block: B:238:0x0464  */
    /* JADX WARN: Code duplicated, block: B:241:0x0499  */
    /* JADX WARN: Code duplicated, block: B:242:0x049f  */
    /* JADX WARN: Code duplicated, block: B:245:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:246:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:248:0x0522 A[LOOP:2: B:189:0x038b->B:248:0x0522, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:249:0x052a A[LOOP:3: B:177:0x034c->B:249:0x052a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[LOOP:0: B:216:0x03f3->B:257:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x03a9 A[EDGE_INSN: B:261:0x03a9->B:195:0x03a9 BREAK  A[LOOP:2: B:189:0x038b->B:248:0x0522], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x036a A[EDGE_INSN: B:262:0x036a->B:182:0x036a BREAK  A[LOOP:3: B:177:0x034c->B:249:0x052a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x015d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(v2 v2Var, tdb tdbVar, boolean z, int i2, k3b k3bVar, gt5 gt5Var, d5g d5gVar, sr9 sr9Var, uu5 uu5Var, int i3) {
        boolean z2;
        Throwable th;
        k3b k3bVar2;
        jy1 jy1Var;
        jy1 jy1Var2;
        gt5 gt5Var2;
        boolean z3;
        boolean z4;
        Object objT;
        Collection collectionValues;
        ArrayList arrayList;
        Map map;
        boolean zIsEmpty;
        List listY1;
        Iterator it;
        Object next;
        Object obj;
        double d2;
        List list;
        Object next2;
        Iterator it2;
        List list2;
        double d3;
        List list3;
        gvc gvcVar;
        Iterator it3;
        Object next3;
        Object obj2;
        double d4;
        Object next4;
        Iterator it4;
        Object obj3;
        double d5;
        Object k3bVar3;
        k3b k3bVar4;
        boolean z5;
        boolean z6;
        Object objT2;
        Collection collectionValues2;
        Iterator it5;
        boolean z7;
        boolean zG;
        Object objT3;
        boolean z8;
        boolean z9;
        Object objT4;
        gt5 gt5Var3;
        int i4;
        gt5 gt5Var4;
        uu5 uu5Var2;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-678826916);
        int i5 = i3 | (uu5Var3.g(v2Var) ? 4 : 2) | (uu5Var3.g(tdbVar) ? 32 : 16) | (uu5Var3.h(z) ? 256 : 128) | (uu5Var3.e(i2) ? 2048 : 1024) | (uu5Var3.g(k3bVar) ? 16384 : 8192) | (uu5Var3.i(gt5Var) ? 131072 : 65536);
        int i6 = 1;
        if (uu5Var3.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            int i7 = i5 & 14;
            boolean z10 = i7 == 4;
            Object objT5 = uu5Var3.T();
            jy1 jy1Var3 = a13.a;
            if (z10 || objT5 == jy1Var3) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<E> it6 = v2Var.iterator();
                while (it6.hasNext()) {
                    Integer num = ((gvc) it6.next()).e;
                    if (num != null) {
                        arrayList2.add(num);
                    }
                }
                objT5 = ql2.m1(ql2.y1(ql2.C1(arrayList2)));
                uu5Var3.t0(objT5);
            }
            List list4 = (List) objT5;
            int i8 = i5 & 112;
            boolean z11 = i8 == 32;
            Object objT6 = uu5Var3.T();
            if (z11 || objT6 == jy1Var3) {
                Collection collectionD = ((l2) tdbVar).d();
                if (collectionD.isEmpty()) {
                    z2 = false;
                    break;
                }
                Iterator it7 = collectionD.iterator();
                while (true) {
                    if (it7.hasNext()) {
                        if (((Number) it7.next()).intValue() > 1) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
                objT6 = Boolean.valueOf(z2);
                uu5Var3.t0(objT6);
            }
            boolean zBooleanValue = ((Boolean) objT6).booleanValue();
            boolean z12 = (i7 == 4) | (i8 == 32);
            Object objT7 = uu5Var3.T();
            if (z12 || objT7 == jy1Var3) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<E> it8 = v2Var.iterator();
                while (it8.hasNext()) {
                    gvc gvcVar2 = (gvc) it8.next();
                    Integer num2 = gvcVar2.e;
                    if (num2 != null) {
                        int i9 = i6;
                        Integer num3 = gvcVar2.f;
                        if (num3 != null) {
                            int iIntValue = num3.intValue();
                            Integer num4 = (Integer) tdbVar.get(num2);
                            int iIntValue2 = (iIntValue - (num4 != null ? num4.intValue() : i9)) + 1;
                            if (iIntValue2 < i9) {
                                iIntValue2 = i9;
                            }
                            k3bVar2 = new k3b(new k3b(num2, Integer.valueOf(iIntValue2)), gvcVar2);
                        } else {
                            k3bVar2 = null;
                        }
                    } else {
                        k3bVar2 = null;
                    }
                    if (k3bVar2 != null) {
                        arrayList3.add(k3bVar2);
                    }
                    i6 = 1;
                }
                th = null;
                objT7 = jk8.b0(arrayList3);
                uu5Var3.t0(objT7);
            } else {
                th = null;
            }
            Map map2 = (Map) objT7;
            boolean zG2 = uu5Var3.g(map2);
            Object objT8 = uu5Var3.T();
            if (zG2 || objT8 == jy1Var3) {
                Set setKeySet = map2.keySet();
                ArrayList arrayList4 = new ArrayList(rl2.t0(setKeySet, 10));
                Iterator it9 = setKeySet.iterator();
                while (it9.hasNext()) {
                    arrayList4.add(Integer.valueOf(((Number) ((k3b) it9.next()).t).intValue()));
                }
                objT8 = ql2.m1(ql2.y1(ql2.C1(arrayList4)));
                uu5Var3.t0(objT8);
            }
            List list5 = (List) objT8;
            boolean z13 = i7 == 4;
            Object objT9 = uu5Var3.T();
            if (z13 || objT9 == jy1Var3) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : v2Var) {
                    if (((gvc) obj4).e != null) {
                        arrayList5.add(obj4);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList5.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj5 = arrayList5.get(i10);
                    i10++;
                    Integer num5 = ((gvc) obj5).e;
                    num5.getClass();
                    Object objV = linkedHashMap.get(num5);
                    if (objV == null) {
                        objV = cg5.v(linkedHashMap, num5);
                    }
                    ((List) objV).add(obj5);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
                Iterator it10 = linkedHashMap.entrySet().iterator();
                while (it10.hasNext()) {
                    Map.Entry entry = (Map.Entry) it10.next();
                    Object key = entry.getKey();
                    List list6 = (List) entry.getValue();
                    ArrayList arrayList6 = new ArrayList(rl2.t0(list6, 10));
                    Iterator it11 = list6.iterator();
                    while (it11.hasNext()) {
                        arrayList6.add(Double.valueOf(((gvc) it11.next()).b));
                        jy1Var3 = jy1Var3;
                    }
                    jy1 jy1Var4 = jy1Var3;
                    int size2 = arrayList6.size();
                    double dDoubleValue = 0.0d;
                    Iterator it12 = it10;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < size2) {
                        Object obj6 = arrayList6.get(i11);
                        i11++;
                        dDoubleValue = ((Number) obj6).doubleValue() + dDoubleValue;
                        i12++;
                        if (i12 < 0) {
                            bn1.a0();
                            throw th;
                        }
                    }
                    linkedHashMap2.put(key, Double.valueOf(i12 == 0 ? Double.NaN : dDoubleValue / ((double) i12)));
                    jy1Var3 = jy1Var4;
                    it10 = it12;
                }
                jy1Var = jy1Var3;
                uu5Var3.t0(linkedHashMap2);
                objT9 = linkedHashMap2;
            } else {
                jy1Var = jy1Var3;
            }
            Map map3 = (Map) objT9;
            int i13 = i5 & 7168;
            boolean z14 = i13 == 2048;
            Object objT10 = uu5Var3.T();
            if (z14) {
                jy1Var2 = jy1Var;
            } else {
                jy1Var2 = jy1Var;
                if (objT10 == jy1Var2) {
                }
                gt5Var2 = (gt5) objT10;
                boolean zG3 = uu5Var3.g(map2);
                if (i13 == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zG3 | z3;
                objT = uu5Var3.T();
                if (!z4 || objT == jy1Var2) {
                    collectionValues = map2.values();
                    arrayList = new ArrayList();
                    for (Object obj7 : collectionValues) {
                        Map map4 = map3;
                        if (!((Boolean) gt5Var2.j((gvc) obj7)).booleanValue()) {
                            arrayList.add(obj7);
                        }
                        map3 = map4;
                    }
                    map = map3;
                    zIsEmpty = arrayList.isEmpty();
                    listY1 = arrayList;
                    if (zIsEmpty) {
                        listY1 = ql2.y1(collectionValues);
                    }
                    it = listY1.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            obj = next;
                            d2 = ((gvc) next).b;
                            list = listY1;
                            while (true) {
                                next2 = it.next();
                                it2 = it;
                                list2 = list;
                                d3 = ((gvc) next2).b;
                                if (Double.compare(d2, d3) < 0) {
                                    d2 = d3;
                                    obj = next2;
                                }
                                if (!it2.hasNext()) {
                                    break;
                                }
                                list5 = list5;
                                it = it2;
                                list4 = list4;
                                list = list2;
                            }
                            next = obj;
                            list3 = list2;
                        } else {
                            list3 = listY1;
                        }
                    } else {
                        list3 = listY1;
                        next = th;
                    }
                    gvcVar = (gvc) next;
                    it3 = list3.iterator();
                    if (it3.hasNext()) {
                        next3 = it3.next();
                        if (it3.hasNext()) {
                            obj2 = next3;
                            d4 = ((gvc) next3).b;
                            while (true) {
                                next4 = it3.next();
                                it4 = it3;
                                obj3 = obj2;
                                d5 = ((gvc) next4).b;
                                if (Double.compare(d4, d5) > 0) {
                                    d4 = d5;
                                    obj2 = next4;
                                } else {
                                    obj2 = obj3;
                                }
                                if (!it4.hasNext()) {
                                    break;
                                }
                                list5 = list5;
                                list4 = list4;
                                it3 = it4;
                            }
                            next3 = obj2;
                        }
                    } else {
                        next3 = th;
                    }
                    gvc gvcVar3 = (gvc) next3;
                    if (gvcVar != null || gvcVar3 == null || gvcVar.b == gvcVar3.b) {
                        k3bVar3 = th;
                    } else {
                        k3bVar3 = new k3b(gvcVar, gvcVar3);
                    }
                    uu5Var3.t0(k3bVar3);
                    objT = k3bVar3;
                } else {
                    map = map3;
                }
                k3bVar4 = (k3b) objT;
                boolean zG4 = uu5Var3.g(map2);
                if (i13 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zG4 | z5;
                objT2 = uu5Var3.T();
                if (z6 || objT2 == jy1Var2) {
                    collectionValues2 = map2.values();
                    if (!(collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
                        z7 = false;
                        break;
                    }
                    it5 = collectionValues2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (((Boolean) gt5Var2.j(it5.next())).booleanValue()) {
                                z7 = true;
                                break;
                            }
                        } else {
                            z7 = false;
                            break;
                        }
                    }
                    objT2 = Boolean.valueOf(z7);
                    uu5Var3.t0(objT2);
                }
                boolean zBooleanValue2 = ((Boolean) objT2).booleanValue();
                zG = uu5Var3.g(map2) | uu5Var3.g(list4) | uu5Var3.g(list5);
                objT3 = uu5Var3.T();
                if (zG || objT3 == jy1Var2) {
                    if (map2.size() < list5.size() * list4.size()) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objT3 = Boolean.valueOf(z8);
                    uu5Var3.t0(objT3);
                }
                boolean zBooleanValue3 = ((Boolean) objT3).booleanValue();
                lqd lqdVarA0 = bf3.a0(uu5Var3);
                if ((458752 & i5) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objT4 = uu5Var3.T();
                if (z9 || objT4 == jy1Var2) {
                    objT4 = new ln(gt5Var, (byte) 29);
                    uu5Var3.t0(objT4);
                }
                gt5Var3 = (gt5) objT4;
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                int iHashCode = Long.hashCode(uu5Var3.U);
                scb scbVarM = uu5Var3.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9Var);
                u03.d.getClass();
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(ci7.l0);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(akd.y, uu5Var3, bo2VarA);
                tl8.P(akd.x, uu5Var3, scbVarM);
                tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                tl8.K(uu5Var3);
                tl8.P(akd.w, uu5Var3, sr9VarF0);
                if (k3bVar4 == null) {
                    uu5Var3.i0(-953554322);
                    i4 = 0;
                    uu5Var3.r(false);
                    uu5Var2 = uu5Var3;
                    gt5Var4 = gt5Var3;
                } else {
                    i4 = 0;
                    uu5Var3.i0(-953554321);
                    gt5Var4 = gt5Var3;
                    f((gvc) k3bVar4.q, (gvc) k3bVar4.t, z, gt5Var4, uu5Var3, i5 & 896);
                    uu5Var2 = uu5Var3;
                    uu5Var2.r(false);
                }
                sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                cz2 cz2VarN = ul8.N(1398119952, new s10(list4, d5gVar, map, lqdVarA0, list5, zBooleanValue, map2, z, gt5Var2, k3bVar, gt5Var4), uu5Var2);
                uu5Var3 = uu5Var2;
                qt.a(sr9VarF, null, cz2VarN, uu5Var3, 3078, 6);
                m(zBooleanValue2, zBooleanValue3, uu5Var3, i4);
                uu5Var3.r(true);
            }
            objT10 = new jw4(i2, (byte) 0);
            uu5Var3.t0(objT10);
            gt5Var2 = (gt5) objT10;
            boolean zG5 = uu5Var3.g(map2);
            if (i13 == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zG5 | z3;
            objT = uu5Var3.T();
            if (z4) {
                collectionValues = map2.values();
                arrayList = new ArrayList();
                while (r12.hasNext()) {
                    Map map5 = map3;
                    if (!((Boolean) gt5Var2.j((gvc) obj7)).booleanValue()) {
                        arrayList.add(obj7);
                    }
                    map3 = map5;
                }
                map = map3;
                zIsEmpty = arrayList.isEmpty();
                listY1 = arrayList;
                if (zIsEmpty) {
                    listY1 = ql2.y1(collectionValues);
                }
                it = listY1.iterator();
                if (it.hasNext()) {
                    list3 = listY1;
                    next = th;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        list3 = listY1;
                    } else {
                        obj = next;
                        d2 = ((gvc) next).b;
                        list = listY1;
                        while (true) {
                            next2 = it.next();
                            it2 = it;
                            list2 = list;
                            d3 = ((gvc) next2).b;
                            if (Double.compare(d2, d3) < 0) {
                                d2 = d3;
                                obj = next2;
                            }
                            if (!it2.hasNext()) {
                                break;
                                break;
                            }
                            list5 = list5;
                            it = it2;
                            list4 = list4;
                            list = list2;
                        }
                        next = obj;
                        list3 = list2;
                    }
                }
                gvcVar = (gvc) next;
                it3 = list3.iterator();
                if (it3.hasNext()) {
                    next3 = th;
                } else {
                    next3 = it3.next();
                    if (it3.hasNext()) {
                        obj2 = next3;
                        d4 = ((gvc) next3).b;
                        while (true) {
                            next4 = it3.next();
                            it4 = it3;
                            obj3 = obj2;
                            d5 = ((gvc) next4).b;
                            if (Double.compare(d4, d5) > 0) {
                                d4 = d5;
                                obj2 = next4;
                            } else {
                                obj2 = obj3;
                            }
                            if (!it4.hasNext()) {
                                break;
                                break;
                            } else {
                                list5 = list5;
                                list4 = list4;
                                it3 = it4;
                            }
                        }
                        next3 = obj2;
                    }
                }
                gvc gvcVar4 = (gvc) next3;
                if (gvcVar != null) {
                    k3bVar3 = th;
                } else {
                    k3bVar3 = th;
                }
                uu5Var3.t0(k3bVar3);
                objT = k3bVar3;
            } else {
                collectionValues = map2.values();
                arrayList = new ArrayList();
                while (r12.hasNext()) {
                    Map map6 = map3;
                    if (!((Boolean) gt5Var2.j((gvc) obj7)).booleanValue()) {
                        arrayList.add(obj7);
                    }
                    map3 = map6;
                }
                map = map3;
                zIsEmpty = arrayList.isEmpty();
                listY1 = arrayList;
                if (zIsEmpty) {
                    listY1 = ql2.y1(collectionValues);
                }
                it = listY1.iterator();
                if (it.hasNext()) {
                    list3 = listY1;
                    next = th;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        list3 = listY1;
                    } else {
                        obj = next;
                        d2 = ((gvc) next).b;
                        list = listY1;
                        while (true) {
                            next2 = it.next();
                            it2 = it;
                            list2 = list;
                            d3 = ((gvc) next2).b;
                            if (Double.compare(d2, d3) < 0) {
                                d2 = d3;
                                obj = next2;
                            }
                            if (!it2.hasNext()) {
                                break;
                                break;
                            }
                            list5 = list5;
                            it = it2;
                            list4 = list4;
                            list = list2;
                        }
                        next = obj;
                        list3 = list2;
                    }
                }
                gvcVar = (gvc) next;
                it3 = list3.iterator();
                if (it3.hasNext()) {
                    next3 = th;
                } else {
                    next3 = it3.next();
                    if (it3.hasNext()) {
                        obj2 = next3;
                        d4 = ((gvc) next3).b;
                        while (true) {
                            next4 = it3.next();
                            it4 = it3;
                            obj3 = obj2;
                            d5 = ((gvc) next4).b;
                            if (Double.compare(d4, d5) > 0) {
                                d4 = d5;
                                obj2 = next4;
                            } else {
                                obj2 = obj3;
                            }
                            if (!it4.hasNext()) {
                                break;
                                break;
                            } else {
                                list5 = list5;
                                list4 = list4;
                                it3 = it4;
                            }
                        }
                        next3 = obj2;
                    }
                }
                gvc gvcVar5 = (gvc) next3;
                if (gvcVar != null) {
                    k3bVar3 = th;
                } else {
                    k3bVar3 = th;
                }
                uu5Var3.t0(k3bVar3);
                objT = k3bVar3;
            }
            k3bVar4 = (k3b) objT;
            boolean zG6 = uu5Var3.g(map2);
            if (i13 == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zG6 | z5;
            objT2 = uu5Var3.T();
            if (z6) {
                collectionValues2 = map2.values();
                if (!(collectionValues2 instanceof Collection)) {
                    it5 = collectionValues2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (((Boolean) gt5Var2.j(it5.next())).booleanValue()) {
                                z7 = true;
                                break;
                            }
                        } else {
                            z7 = false;
                            break;
                        }
                    }
                } else {
                    it5 = collectionValues2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (((Boolean) gt5Var2.j(it5.next())).booleanValue()) {
                                z7 = true;
                                break;
                            }
                        } else {
                            z7 = false;
                            break;
                        }
                    }
                }
                objT2 = Boolean.valueOf(z7);
                uu5Var3.t0(objT2);
            } else {
                collectionValues2 = map2.values();
                if (!(collectionValues2 instanceof Collection)) {
                    it5 = collectionValues2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (((Boolean) gt5Var2.j(it5.next())).booleanValue()) {
                                z7 = true;
                                break;
                            }
                        } else {
                            z7 = false;
                            break;
                        }
                    }
                } else {
                    it5 = collectionValues2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (((Boolean) gt5Var2.j(it5.next())).booleanValue()) {
                                z7 = true;
                                break;
                            }
                        } else {
                            z7 = false;
                            break;
                        }
                    }
                }
                objT2 = Boolean.valueOf(z7);
                uu5Var3.t0(objT2);
            }
            boolean zBooleanValue4 = ((Boolean) objT2).booleanValue();
            zG = uu5Var3.g(map2) | uu5Var3.g(list4) | uu5Var3.g(list5);
            objT3 = uu5Var3.T();
            if (zG) {
                if (map2.size() < list5.size() * list4.size()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objT3 = Boolean.valueOf(z8);
                uu5Var3.t0(objT3);
            } else {
                if (map2.size() < list5.size() * list4.size()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objT3 = Boolean.valueOf(z8);
                uu5Var3.t0(objT3);
            }
            boolean zBooleanValue5 = ((Boolean) objT3).booleanValue();
            lqd lqdVarA1 = bf3.a0(uu5Var3);
            if ((458752 & i5) == 131072) {
                z9 = true;
            } else {
                z9 = false;
            }
            objT4 = uu5Var3.T();
            if (z9) {
                objT4 = new ln(gt5Var, (byte) 29);
                uu5Var3.t0(objT4);
            } else {
                objT4 = new ln(gt5Var, (byte) 29);
                uu5Var3.t0(objT4);
            }
            gt5Var3 = (gt5) objT4;
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9Var);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(ci7.l0);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, bo2VarA2);
            tl8.P(akd.x, uu5Var3, scbVarM2);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF1);
            if (k3bVar4 == null) {
                uu5Var3.i0(-953554322);
                i4 = 0;
                uu5Var3.r(false);
                uu5Var2 = uu5Var3;
                gt5Var4 = gt5Var3;
            } else {
                i4 = 0;
                uu5Var3.i0(-953554321);
                gt5Var4 = gt5Var3;
                f((gvc) k3bVar4.q, (gvc) k3bVar4.t, z, gt5Var4, uu5Var3, i5 & 896);
                uu5Var2 = uu5Var3;
                uu5Var2.r(false);
            }
            sr9 sr9VarF2 = ttf.f(pr9.q, 1.0f);
            cz2 cz2VarN2 = ul8.N(1398119952, new s10(list4, d5gVar, map, lqdVarA1, list5, zBooleanValue, map2, z, gt5Var2, k3bVar, gt5Var4), uu5Var2);
            uu5Var3 = uu5Var2;
            qt.a(sr9VarF2, null, cz2VarN2, uu5Var3, 3078, 6);
            m(zBooleanValue4, zBooleanValue5, uu5Var3, i4);
            uu5Var3.r(true);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kw4(v2Var, tdbVar, z, i2, k3bVar, gt5Var, d5gVar, sr9Var, i3);
        }
    }

    public static final void m(boolean z, boolean z2, uu5 uu5Var, int i2) {
        byte b2;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var2.k0(1016031171);
        int i3 = i2 | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.h(z2) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            long jC = wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.s);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2), 0.0f, 12.0f, 0.0f, 0.0f, 13);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, xhdVarA);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF0);
            sr9 sr9VarT = ttf.t(pr9Var, 120.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarT);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF1);
            sr9 sr9VarG = dtk.g(ttf.h(ttf.f(pr9Var, 1.0f), 8.0f), khd.a);
            List<k3b> list = a;
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            for (k3b k3bVar : list) {
                arrayList.add(new k3b(Float.valueOf((float) ((((Number) k3bVar.q).doubleValue() - 5.0d) / 4.4d)), k3bVar.t));
                jC = jC;
            }
            long j2 = jC;
            boolean z4 = false;
            k3b[] k3bVarArr = (k3b[]) arrayList.toArray(new k3b[0]);
            tn1.a(0, uu5Var2, v76.v(sr9VarG, pp6.q((k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length)), null, 6));
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA2 = uhd.a(jn4.g, xe8.D, uu5Var2, 6);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, xhdVarA2);
            tl8.P(e00Var3, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF2);
            uu5Var2.i0(-173251400);
            for (String str : bn1.O("5", "6", "7", "8", "9", "10")) {
                zk4 zk4Var = sl8.a;
                r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 0, 131066);
                z4 = z4;
                uu5Var2 = uu5Var;
                pr9Var = pr9Var;
                j2 = j2;
            }
            pr9 pr9Var2 = pr9Var;
            boolean z5 = z4;
            long j3 = j2;
            lra.x(uu5Var2, z5, true, true);
            if (z) {
                b3.r(8.0f, 1409394258, uu5Var2, uu5Var2, pr9Var2);
                tn1.a(z5 ? 1 : 0, uu5Var2, v76.w(dtk.g(ttf.p(pr9Var2, 10.0f), khd.a), wl2.c(0.45f, v(8.0d)), qt.e));
                String strD0 = ual.d0(R.string.chart_few_votes, uu5Var2);
                zk4 zk4Var2 = sl8.a;
                r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.o, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(z5);
            } else {
                uu5Var2.i0(1409894939);
                uu5Var2.r(z5);
            }
            if (z2) {
                uu5Var2.i0(1409929380);
                tn1.a(z5 ? 1 : 0, uu5Var2, bv3.r(ttf.p(pr9Var2, 10.0f), new ud4(j3, 3.0f, (byte) 1)));
                String strD1 = ual.d0(R.string.chart_not_rated, uu5Var2);
                zk4 zk4Var3 = sl8.a;
                uu5 uu5Var3 = uu5Var2;
                r4h.b(strD1, null, ((pl8) uu5Var2.k(zk4Var3)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var3)).b.o, uu5Var3, 0, 0, 131066);
                uu5Var2 = uu5Var3;
                uu5Var2.r(z5);
            } else {
                uu5Var2.i0(1410228251);
                uu5Var2.r(z5);
            }
            b2 = 1;
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xg0(z, z2, i2, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf  */
    public static final void n(mxc mxcVar, v2 v2Var, tdb tdbVar, k3b k3bVar, gt5 gt5Var, d5g d5gVar, ut5 ut5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-41814953);
        int i3 = i2 | (uu5Var.g(mxcVar) ? 4 : 2) | (uu5Var.g(v2Var) ? 32 : 16) | (uu5Var.g(tdbVar) ? 256 : 128) | (uu5Var.g(k3bVar) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(ut5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            cn cnVar = mxcVar.c;
            boolean z = mxcVar.b == vtc.t;
            if (z && cnVar != null && cnVar.d) {
                uu5Var.i0(-1529445122);
                t(R.string.chart_source_failed, cnVar.f, uu5Var, 0, 0);
                uu5Var.r(false);
            } else if (z) {
                if ((cnVar != null ? cnVar.c : null) == null) {
                    uu5Var.i0(-1529440636);
                    u(mxcVar.e, mxcVar.d, ttf.f(pr9.q, 1.0f), uu5Var, 384);
                    uu5Var.r(false);
                } else if (mxcVar.a.b() < 2) {
                    uu5Var.i0(-1529434111);
                    t(R.string.chart_source_empty, null, uu5Var, 0, 2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1529432144);
                    j(mxcVar, v2Var, tdbVar, k3bVar, gt5Var, d5gVar, ut5Var, uu5Var, i3 & 4194302);
                    uu5Var.r(false);
                }
            } else if (mxcVar.a.b() < 2) {
                uu5Var.i0(-1529434111);
                t(R.string.chart_source_empty, null, uu5Var, 0, 2);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1529432144);
                j(mxcVar, v2Var, tdbVar, k3bVar, gt5Var, d5gVar, ut5Var, uu5Var, i3 & 4194302);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gw4(mxcVar, v2Var, tdbVar, k3bVar, gt5Var, d5gVar, ut5Var, i2, (byte) 0);
        }
    }

    public static final void o(pw7 pw7Var, vtc vtcVar, boolean z, et5 et5Var, uu5 uu5Var, int i2) {
        vtc vtcVar2;
        uu5 uu5Var2;
        Object next;
        uu5Var.k0(-2071823524);
        int i3 = i2 | (uu5Var.g(pw7Var) ? 4 : 2) | (uu5Var.e(vtcVar.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 12.0f, 7);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            r4h.b(ual.d0(R.string.community_ratings, uu5Var), new xj7(1.0f, true), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.h, uu5Var, 1572864, 0, 131004);
            uu5Var2 = uu5Var;
            if (pw7Var.b() > 1 || z) {
                uu5Var2.i0(1271602100);
                ListIterator listIterator = pw7Var.listIterator(0);
                do {
                    ow7 ow7Var = (ow7) listIterator;
                    if (!ow7Var.hasNext()) {
                        vtcVar2 = vtcVar;
                        next = null;
                        break;
                    } else {
                        next = ow7Var.next();
                        vtcVar2 = vtcVar;
                    }
                } while (((w1g) next).a != vtcVar2);
                w1g w1gVar = (w1g) next;
                if (w1gVar == null) {
                    w1gVar = (w1g) ql2.K0(pw7Var);
                }
                r(w1gVar, et5Var, uu5Var2, (i3 >> 6) & 112);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1271777002);
                uu5Var2.r(false);
                vtcVar2 = vtcVar;
            }
            uu5Var2.r(true);
        } else {
            vtcVar2 = vtcVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) pw7Var, (Object) vtcVar2, z, (Object) et5Var, i2, (byte) 13);
        }
    }

    public static final void p(List list, Map map, float f2, lqd lqdVar, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        boolean z;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var3.k0(1751289055);
        int i3 = i2 | (uu5Var3.g(list) ? 4 : 2) | (uu5Var3.g(map) ? 32 : 16) | (uu5Var3.d(f2) ? 256 : 128) | (uu5Var3.g(lqdVar) ? 2048 : 1024);
        boolean z2 = true;
        if (uu5Var3.Y(i3 & 1, (i3 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarC0 = bf3.c0(pr9Var, lqdVar, false);
            xhd xhdVarA = uhd.a(new ee0(g, true, new ds()), xe8.D, uu5Var3, 6);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarC0);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z3 = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA);
            tl8.P(e00Var3, uu5Var3, scbVarM);
            tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
            Iterator itP = b3.p(uu5Var3, sr9VarF0, e00Var, 1731570449, list);
            while (itP.hasNext()) {
                int iIntValue = ((Number) itP.next()).intValue();
                sr9 sr9VarT = ttf.t(pr9Var, f2);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var3, 48);
                int iHashCode2 = Long.hashCode(uu5Var3.U);
                scb scbVarM2 = uu5Var3.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarT);
                u03.d.getClass();
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var4, uu5Var3, bo2VarA);
                tl8.P(e00Var3, uu5Var3, scbVarM2);
                tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
                tl8.P(e00Var, uu5Var3, sr9VarF1);
                String strE0 = ual.e0(R.string.chart_point_season, new Object[]{Integer.valueOf(iIntValue)}, uu5Var3);
                zk4 zk4Var = sl8.a;
                e00 e00Var5 = e00Var2;
                pr9 pr9Var2 = pr9Var;
                e00 e00Var6 = e00Var;
                za7 za7Var2 = za7Var;
                e00 e00Var7 = e00Var3;
                e00 e00Var8 = e00Var4;
                uu5 uu5Var4 = uu5Var3;
                r4h.b(strE0, null, ((pl8) uu5Var3.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.n, uu5Var4, 0, 0, 131066);
                uu5 uu5Var5 = uu5Var4;
                Double d2 = (Double) map.get(Integer.valueOf(iIntValue));
                if (d2 == null) {
                    uu5Var5.i0(-1486777260);
                    uu5Var5.r(false);
                    z = true;
                } else {
                    uu5Var5.i0(-1486777259);
                    z = true;
                    r4h.b(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2.doubleValue())}, 1)), null, ((pl8) uu5Var5.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var)).b.n, uu5Var, 1572864, 0, 131002);
                    uu5Var5 = uu5Var;
                    uu5Var5.r(false);
                }
                uu5Var5.r(z);
                z2 = z;
                uu5Var3 = uu5Var5;
                e00Var2 = e00Var5;
                pr9Var = pr9Var2;
                e00Var = e00Var6;
                za7Var = za7Var2;
                e00Var3 = e00Var7;
                e00Var4 = e00Var8;
            }
            uu5Var2 = uu5Var3;
            uu5Var2.r(false);
            uu5Var2.r(z2);
        } else {
            uu5Var2 = uu5Var3;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new da(list, map, f2, lqdVar, i2, (byte) 1);
        }
    }

    public static final void q(gvc gvcVar, ut5 ut5Var, uu5 uu5Var, int i2) {
        Integer num;
        Integer num2;
        uu5Var.k0(-197202488);
        int i3 = (uu5Var.g(gvcVar) ? 4 : 2) | i2 | (uu5Var.i(ut5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (gvcVar != null) {
                Integer num3 = gvcVar.e;
                num2 = gvcVar.f;
                num = num3;
            } else {
                num = null;
                num2 = null;
            }
            ul8.d((gvcVar == null || num == null || num2 == null || ut5Var == null) ? false : true, null, null, null, null, ul8.N(-1956546064, new vh((Object) gvcVar, (Object) num, (Object) num2, (Object) ut5Var, (byte) 12), uu5Var), uu5Var, 196608, 30);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(gvcVar, ut5Var, i2, (byte) 3);
        }
    }

    public static final void r(w1g w1gVar, et5 et5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        uu5Var.k0(269788883);
        int i3 = i2 | (uu5Var.g(w1gVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, ual.d0(R.string.chart_settings_title, uu5Var), new hgd(0), et5Var, 9), 8.0f);
            xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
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
            tl8.P(akd.w, uu5Var, sr9VarF1);
            s(w1gVar, uu5Var, i3 & 14);
            String str = w1gVar.b;
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.m, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            jw6 jw6VarB = xuh.a;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Filled.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(3.0f, 17.0f);
                q6bVar.o(2.0f);
                q6bVar.g(6.0f);
                q6bVar.o(-2.0f);
                tb2.y(q6bVar, 3.0f, 17.0f, 3.0f, 5.0f);
                q6bVar.o(2.0f);
                q6bVar.g(10.0f);
                q6bVar.h(13.0f, 5.0f);
                tb2.y(q6bVar, 3.0f, 5.0f, 13.0f, 21.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(8.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(-8.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(6.0f);
                q6bVar.g(2.0f);
                q6bVar.c();
                q6bVar.j(7.0f, 9.0f);
                q6bVar.o(2.0f);
                q6bVar.h(3.0f, 11.0f);
                q6bVar.o(2.0f);
                q6bVar.g(4.0f);
                q6bVar.o(2.0f);
                q6bVar.g(2.0f);
                cg5.x(q6bVar, 9.0f, 9.0f, 7.0f, 9.0f);
                q6bVar.j(21.0f, 13.0f);
                q6bVar.o(-2.0f);
                q6bVar.h(11.0f, 11.0f);
                q6bVar.o(2.0f);
                q6bVar.g(10.0f);
                q6bVar.c();
                q6bVar.j(15.0f, 9.0f);
                q6bVar.g(2.0f);
                q6bVar.h(17.0f, 7.0f);
                q6bVar.g(4.0f);
                q6bVar.h(21.0f, 5.0f);
                q6bVar.g(-4.0f);
                tb2.C(q6bVar, 17.0f, 3.0f, -2.0f, 6.0f);
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                xuh.a = jw6VarB;
            }
            rs6.a(jw6VarB, ual.d0(R.string.chart_settings_title, uu5Var2), ttf.p(pr9Var, 20.0f), ((pl8) uu5Var2.k(zk4Var)).a.q, uu5Var2, 0, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(w1gVar, et5Var, i2, (byte) 2);
        }
    }

    public static final void s(w1g w1gVar, uu5 uu5Var, int i2) {
        yi1 yi1Var;
        uu5Var.k0(-651945516);
        int i3 = (uu5Var.g(w1gVar) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            Integer num = w1gVar.c;
            pr9 pr9Var = pr9.q;
            if (num != null) {
                uu5Var.i0(-266664835);
                h3b h3bVarO = ck7.O(w1gVar.c.intValue(), 0, uu5Var);
                if (w1gVar.d) {
                    uu5Var.i0(545592275);
                    yi1Var = new yi1(5, ((wl2) uu5Var.k(a73.a)).a);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-266472791);
                    uu5Var.r(false);
                    yi1Var = null;
                }
                dq4.d(h3bVarO, null, ttf.p(pr9Var, 14.0f), null, null, 0.0f, yi1Var, uu5Var, 56, 56);
                uu5Var.r(false);
            } else if (w1gVar.e != null) {
                uu5Var.i0(545597005);
                rs6.a(w1gVar.e, null, ttf.p(pr9Var, 14.0f), 0L, uu5Var, 48, 8);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-266209042);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hw4(w1gVar, i2);
        }
    }

    public static final void t(int i2, et5 et5Var, uu5 uu5Var, int i3, int i4) {
        et5 et5Var2;
        int i5;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(710756291);
        int i6 = i3 | (uu5Var2.e(i2) ? 4 : 2);
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 = i6 | 48;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            i5 = i6 | (uu5Var2.i(et5Var2) ? 32 : 16);
        }
        if (uu5Var2.Y(i5 & 1, (i5 & 19) != 18)) {
            et5 et5Var3 = i7 != 0 ? null : et5Var2;
            sr9 sr9VarQ = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.f(sr9VarQ, 1.0f), (e * 4.0f) + 0.0f);
            if (et5Var3 != null) {
                uu5Var2.i0(137002938);
                boolean z = (i5 & 112) == 32;
                Object objT = uu5Var2.T();
                if (z || objT == a13.a) {
                    objT = new ga(et5Var3, (byte) 12);
                    uu5Var2.t0(objT);
                }
                sr9VarQ = ayc.q(sr9VarQ, false, null, null, (et5) objT, 15);
            } else {
                uu5Var2.i0(137003851);
            }
            uu5Var2.r(false);
            sr9 sr9VarK = sr9VarH.K(sr9VarQ);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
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
            String strD0 = ual.d0(i2, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            et5Var2 = et5Var3;
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new iw4(i2, et5Var2, i3, i4);
        }
    }

    public static final void u(int i2, boolean z, sr9 sr9Var, uu5 uu5Var, int i3) {
        boolean z2;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(-1526398820);
        int i4 = (uu5Var.e(i2) ? 4 : 2) | i3 | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            sr9 sr9VarH0 = leg.H0(sr9Var, 16.0f, 0.0f, 2);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(358900220);
            pr9 pr9Var = pr9.q;
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(ttf.f(pr9Var, 1.0f), i))));
            if (z) {
                ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
                ds dsVar = new ds();
                float f2 = g;
                bo2 bo2VarA2 = zn2.a(new ee0(f2, true, dsVar), pg1Var, uu5Var, 6);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, bo2VarA2);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                uu5Var.i0(598062788);
                int i5 = 0;
                while (i5 < 6) {
                    xhd xhdVarA = uhd.a(new ee0(f2, true, new ds()), xe8.D, uu5Var, 6);
                    int i6 = i5;
                    int iHashCode3 = Long.hashCode(uu5Var.U);
                    scb scbVarM3 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, xhdVarA);
                    tl8.P(e00Var3, uu5Var, scbVarM3);
                    tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF2);
                    ayc.k(uu5Var, ttf.t(pr9Var, f));
                    uu5Var.i0(590879601);
                    int iU = zsk.u(i2, 1, 6);
                    for (int i7 = 0; i7 < iU; i7++) {
                        tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(ttf.t(pr9Var, h), e))));
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                    i5 = i6 + 1;
                }
                z2 = true;
                lra.x(uu5Var, false, true, false);
            } else {
                uu5Var.r(false);
                z2 = true;
            }
            uu5Var.r(z2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a50(i2, z, sr9Var, i3);
        }
    }

    public static final long v(double d2) {
        List list = a;
        if (d2 <= ((Number) ((k3b) ql2.K0(list)).q).doubleValue()) {
            return ((wl2) ((k3b) ql2.K0(list)).t).a;
        }
        if (d2 >= ((Number) ((k3b) ql2.S0(list)).q).doubleValue()) {
            return ((wl2) ((k3b) ql2.S0(list)).t).a;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((Number) ((k3b) it.next()).q).doubleValue() >= d2) {
                k3b k3bVar = (k3b) list.get(i2 - 1);
                double dDoubleValue = ((Number) k3bVar.q).doubleValue();
                long j2 = ((wl2) k3bVar.t).a;
                k3b k3bVar2 = (k3b) list.get(i2);
                return rn3.G(j2, ((wl2) k3bVar2.t).a, (float) ((d2 - dDoubleValue) / (((Number) k3bVar2.q).doubleValue() - dDoubleValue)));
            }
            i2++;
        }
        i2 = -1;
        k3b k3bVar3 = (k3b) list.get(i2 - 1);
        double dDoubleValue2 = ((Number) k3bVar3.q).doubleValue();
        long j3 = ((wl2) k3bVar3.t).a;
        k3b k3bVar4 = (k3b) list.get(i2);
        return rn3.G(j3, ((wl2) k3bVar4.t).a, (float) ((d2 - dDoubleValue2) / (((Number) k3bVar4.q).doubleValue() - dDoubleValue2)));
    }
}
