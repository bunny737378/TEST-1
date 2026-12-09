package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class avc {
    public static final z3g a = new z3g(16.0f, 16.0f, 16.0f, 16.0f);

    public static final void a(Integer num, boolean z, Integer num2, String str, String str2, Integer num3, tdb tdbVar, sr9 sr9Var, Integer num4, Double d, uu5 uu5Var, int i) {
        boolean z2;
        String str3;
        sr9 sr9Var2;
        uu5Var.k0(-1631269594);
        int i2 = (uu5Var.g(num) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= uu5Var.h(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        int i3 = i2 | (uu5Var.g(num2) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            str3 = str2;
            i3 |= uu5Var.g(str3) ? 16384 : 8192;
        } else {
            str3 = str2;
        }
        int i4 = i3 | (uu5Var.g(num3) ? 131072 : 65536) | (uu5Var.g(tdbVar) ? 1048576 : 524288) | 12582912 | (uu5Var.g(num4) ? 67108864 : 33554432) | (uu5Var.g(d) ? 536870912 : 268435456);
        if (uu5Var.Y(i4 & 1, (306783379 & i4) != 306783378)) {
            long jG = qf2.g(((pl8) uu5Var.k(sl8.a)).a.G, uu5Var);
            pr9 pr9Var = pr9.q;
            gjg.a(ttf.f(pr9Var, 1.0f), a, jG, 0L, 0.0f, 0.0f, null, ul8.N(588343915, new fk7(tdbVar, num4, num, z2, num2, str, str3, num3, d), uu5Var), uu5Var, 12582960, 120);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new v14(num, z, num2, str, str2, num3, tdbVar, sr9Var2, num4, d, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(Integer num, boolean z, Integer num2, String str, String str2, Integer num3, tdb tdbVar, sr9 sr9Var, uu5 uu5Var, int i) {
        e00 e00Var;
        za7 za7Var;
        e00 e00Var2;
        boolean z2;
        e00 e00Var3;
        pr9 pr9Var;
        e00 e00Var4;
        Integer numValueOf;
        String str3;
        long jE;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1367860180);
        int i2 = i | (uu5Var2.g(num) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.g(num2) ? 256 : 128) | (uu5Var2.g(str) ? 2048 : 1024) | (uu5Var2.g(str2) ? 16384 : 8192) | (uu5Var2.g(num3) ? 131072 : 65536) | (uu5Var2.g(tdbVar) ? 1048576 : 524288) | (uu5Var2.g(sr9Var) ? 8388608 : 4194304);
        if (uu5Var2.Y(i2 & 1, (i2 & 4793491) != 4793490)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, bo2VarA);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF0);
            pr9 pr9Var2 = pr9.q;
            if (str != null) {
                uu5Var2.i0(-696540101);
                xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var2, 0);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var2);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var5, uu5Var2, xhdVarA);
                tl8.P(e00Var6, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var7, uu5Var2);
                tl8.P(e00Var8, uu5Var2, sr9VarF1);
                zk4 zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.e;
                po5 po5Var = po5.A;
                long j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                yk6 yk6Var = ym.a;
                e00Var = e00Var6;
                e00Var2 = e00Var7;
                z2 = false;
                e00Var4 = e00Var5;
                za7Var = za7Var2;
                e00Var3 = e00Var8;
                pr9Var = pr9Var2;
                r4h.b(str, new rbk(yk6Var), j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, ((i2 >> 9) & 14) | 1572864, 0, 131000);
                uu5Var2 = uu5Var;
                if (str2 == null) {
                    uu5Var2.i0(1842734200);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1842734201);
                    r4h.b(str2, leg.J0(new rbk(yk6Var), 2.0f, 0.0f, 0.0f, 0.0f, 14), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var, 0, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                e00Var = e00Var6;
                za7Var = za7Var2;
                e00Var2 = e00Var7;
                z2 = false;
                e00Var3 = e00Var8;
                pr9Var = pr9Var2;
                e00Var4 = e00Var5;
                uu5Var2.i0(-695701148);
                uu5Var2.r(false);
            }
            qg1 qg1Var = xe8.E;
            ee0 ee0Var = new ee0(6.0f, true, new ds());
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new ysc((byte) 3);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarB = a8e.b(pr9Var, true, (gt5) objT);
            xhd xhdVarA2 = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarB);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, xhdVarA2);
            tl8.P(e00Var, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var3, uu5Var2, sr9VarF2);
            if (num != null) {
                uu5Var2.i0(-1168384666);
                h3b h3bVarO = ck7.O(num.intValue(), i2 & 14, uu5Var2);
                if (num2 == null) {
                    uu5Var2.i0(-1168263891);
                    uu5Var2.r(z2);
                    str3 = null;
                } else {
                    uu5Var2.i0(-1168263890);
                    String strD0 = ual.d0(num2.intValue(), uu5Var2);
                    uu5Var2.r(z2);
                    str3 = strD0;
                }
                sr9 sr9VarH = ttf.h(pr9Var, 18.0f);
                if (z) {
                    uu5Var2.i0(-37680831);
                    jE = ((wl2) uu5Var2.k(a73.a)).a;
                    uu5Var2.r(z2);
                } else {
                    uu5Var2.i0(-37680219);
                    uu5Var2.r(z2);
                    jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                }
                rs6.b(h3bVarO, str3, sr9VarH, jE, uu5Var2, 8);
                uu5Var2.r(z2);
            } else {
                uu5Var2.i0(-1168044472);
                uu5Var2.r(z2);
            }
            if (num3 == null) {
                int iP1 = ql2.p1(((l2) tdbVar).d());
                numValueOf = Integer.valueOf(iP1);
                if (iP1 <= 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = num3;
            }
            if (numValueOf == null) {
                uu5Var2.i0(-1167863805);
                uu5Var2.r(z2);
            } else {
                uu5Var2.i0(-1167863804);
                int iIntValue = numValueOf.intValue();
                String strV = ual.V(R.plurals.rating_votes_count, iIntValue, new Object[]{hoe.C(iIntValue)}, uu5Var2);
                zk4 zk4Var2 = sl8.a;
                r4h.b(strV, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.n, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(z2);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zr3(num, z, num2, str, str2, num3, tdbVar, sr9Var, i);
        }
    }

    public static final void c(wtc wtcVar, uu5 uu5Var, int i) {
        uu5Var.k0(-7187680);
        byte b = 2;
        int i2 = i | (uu5Var.g(wtcVar) ? 4 : 2);
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) uu5Var.k(st.b);
            boolean z = wtcVar.g != null;
            long jG = qf2.g(((pl8) uu5Var.k(sl8.a)).a.G, uu5Var);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            boolean zI = ((i2 & 14) == 4) | uu5Var.i(context);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new ptc(wtcVar, context, (byte) 1);
                uu5Var.t0(objT);
            }
            gjg.c((et5) objT, sr9VarF, z, a, jG, 0L, 0.0f, 0.0f, null, null, ul8.N(-1377158987, new qtc(wtcVar, b), uu5Var), uu5Var, 3120, 992);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qtc(wtcVar, i, (byte) 3);
        }
    }

    public static final void d(final ArrayList arrayList, et5 et5Var, final tdb tdbVar, final Integer num, final Double d, final Integer num2, final tdb tdbVar2, final Integer num3, final boolean z, final Integer num4, Integer num5, Double d2, uu5 uu5Var, int i, int i2) {
        Integer num6;
        int i3;
        Double d3;
        et5Var.getClass();
        uu5Var.k0(1107604416);
        int i4 = i | (uu5Var.g(arrayList) ? 4 : 2) | (uu5Var.g(tdbVar) ? 256 : 128) | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.g(d) ? 16384 : 8192) | (uu5Var.g(num2) ? 131072 : 65536) | (uu5Var.g(tdbVar2) ? 1048576 : 524288) | (uu5Var.g(num3) ? 8388608 : 4194304) | (uu5Var.h(z) ? 67108864 : 33554432) | (uu5Var.g(num4) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            num6 = num5;
            i3 = i2 | (uu5Var.g(num6) ? 4 : 2);
        } else {
            num6 = num5;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            d3 = d2;
            i3 |= uu5Var.g(d3) ? 32 : 16;
        } else {
            d3 = d2;
        }
        if (uu5Var.Y(i4 & 1, ((306783379 & i4) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            final Double d4 = d3;
            final Integer num7 = num6;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1059246887, new vt5() { // from class: vuc
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    Object obj4;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    int i5 = 0;
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        final tdb tdbVar3 = tdbVar;
                        boolean z2 = tdbVar3 == 0 || ((l2) tdbVar3).isEmpty();
                        final boolean z3 = !z2;
                        ArrayList arrayList2 = arrayList;
                        int size = arrayList2.size();
                        int i6 = 0;
                        do {
                            if (i6 >= size) {
                                obj4 = null;
                                break;
                            }
                            obj4 = arrayList2.get(i6);
                            i6++;
                        } while (((wtc) obj4).a != xtc.v);
                        final wtc wtcVar = (wtc) obj4;
                        if (!z2) {
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            while (i5 < size2) {
                                Object obj5 = arrayList2.get(i5);
                                i5++;
                                if (((wtc) obj5).a != xtc.v) {
                                    arrayList3.add(obj5);
                                }
                            }
                            arrayList2 = arrayList3;
                        }
                        v56 v56Var = new v56(3);
                        ee0 ee0Var = new ee0(12.0f, true, new ds());
                        ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                        s1b s1bVarM = leg.M(20.0f, 0.0f, 20.0f, 32.0f, 2);
                        sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                        boolean zH = uu5Var2.h(z3);
                        final Integer num8 = num3;
                        boolean zG = zH | uu5Var2.g(num8);
                        final boolean z4 = z;
                        boolean zH2 = zG | uu5Var2.h(z4);
                        final Integer num9 = num4;
                        boolean zG2 = zH2 | uu5Var2.g(num9) | uu5Var2.i(wtcVar);
                        final Integer num10 = num;
                        boolean zG3 = zG2 | uu5Var2.g(num10) | uu5Var2.g(tdbVar3);
                        final Integer num11 = num7;
                        boolean zG4 = zG3 | uu5Var2.g(num11);
                        final Double d5 = d4;
                        boolean zG5 = zG4 | uu5Var2.g(d5);
                        final tdb tdbVar4 = tdbVar2;
                        boolean zG6 = zG5 | uu5Var2.g(tdbVar4);
                        final Double d6 = d;
                        boolean zG7 = zG6 | uu5Var2.g(d6);
                        final Integer num12 = num2;
                        boolean zG8 = zG7 | uu5Var2.g(num12) | uu5Var2.i(arrayList2);
                        Object objT = uu5Var2.T();
                        if (zG8 || objT == a13.a) {
                            final ArrayList arrayList4 = arrayList2;
                            Object obj6 = new gt5() { // from class: yuc
                                @Override // defpackage.gt5
                                public final Object j(Object obj7) {
                                    Integer num13;
                                    Double d7;
                                    nk7 nk7Var = (nk7) obj7;
                                    nk7Var.getClass();
                                    nk7.s0(nk7Var, "title", new ysc((byte) 4), ihk.C, 4);
                                    boolean z5 = z3;
                                    Integer num14 = num11;
                                    Double d8 = d5;
                                    if (z5) {
                                        num13 = num14;
                                        d7 = d8;
                                        nk7.s0(nk7Var, "primaryCard", new ysc((byte) 5), new cz2(-1586014265, true, new u14(num8, z4, num9, wtcVar, num10, tdbVar3, num13, d7)), 4);
                                    } else {
                                        num13 = num14;
                                        d7 = d8;
                                    }
                                    Map map = tdbVar4;
                                    if (map != null && !((l2) map).isEmpty()) {
                                        nk7.s0(nk7Var, "traktCard", new ysc((byte) 6), new cz2(890726142, true, new tg0(d6, num12, map, num13, d7, (byte) 15)), 4);
                                    }
                                    ysc yscVar = new ysc((byte) 7);
                                    ArrayList arrayList5 = arrayList4;
                                    nk7Var.t0(arrayList5.size(), new dbc(yscVar, arrayList5, (byte) 11), null, new vw(arrayList5, (byte) 5), new cz2(-1117249557, true, new zuc(arrayList5, (byte) 0)));
                                    return woi.a;
                                }
                            };
                            uu5Var2.t0(obj6);
                            objT = obj6;
                        }
                        jn4.n(v56Var, sr9VarF, null, s1bVarM, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var2, 1772592, 1940);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xuc(arrayList, et5Var, tdbVar, num, d, num2, tdbVar2, num3, z, num4, num5, d2, i, i2);
        }
    }

    public static final void e(int i, Double d, uu5 uu5Var, int i2) {
        uu5Var.k0(478077214);
        int i3 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.g(d) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            final double dDoubleValue = (d == null ? Double.valueOf(i) : d).doubleValue();
            gjg.a(null, new z3g(8.0f, 8.0f, 8.0f, 8.0f), ((pl8) uu5Var.k(sl8.a)).a.l, 0L, 0.0f, 0.0f, null, ul8.N(-184362567, new ut5() { // from class: wuc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        String strE0 = ual.e0(R.string.chart_your_rating, new Object[]{x7g.i(dDoubleValue)}, uu5Var2);
                        zk4 zk4Var = sl8.a;
                        t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.n;
                        r4h.b(strE0, leg.G0(pr9.q, 8.0f, 4.0f), ((pl8) uu5Var2.k(zk4Var)).a.m, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 1572912, 0, 131000);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 121);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new owb(i, d, i2, (byte) 1);
        }
    }

    public static final void f(tdb tdbVar, Integer num, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        sr9 sr9Var2;
        int iIntValue;
        long j;
        po5 po5Var;
        long j2;
        long jC;
        int iIntValue2;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var3.k0(1682355078);
        int i2 = i | (uu5Var3.g(tdbVar) ? 4 : 2) | (uu5Var3.g(num) ? 32 : 16) | 384;
        if (uu5Var3.Y(i2 & 1, (i2 & 147) != 146)) {
            u47 u47Var = new u47(1, 10, 1);
            ArrayList arrayList = new ArrayList(rl2.t0(u47Var, 10));
            Iterator it = u47Var.iterator();
            while (true) {
                t47 t47Var = (t47) it;
                if (!t47Var.u) {
                    break;
                }
                Integer num2 = (Integer) tdbVar.get(Integer.valueOf(t47Var.nextInt()));
                arrayList.add(Integer.valueOf(num2 != null ? num2.intValue() : 0));
            }
            Integer num3 = (Integer) ql2.U0(arrayList);
            if (num3 == null || (iIntValue = num3.intValue()) < 1) {
                iIntValue = 1;
            }
            zk4 zk4Var = sl8.a;
            long j3 = ((pl8) uu5Var3.k(zk4Var)).a.a;
            long j4 = ((pl8) uu5Var3.k(zk4Var)).a.j;
            Integer num4 = (num == null || 1 > (iIntValue2 = num.intValue()) || iIntValue2 >= 11) ? null : num;
            pr9 pr9Var = pr9.q;
            long j5 = j4;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var3, 6);
            long j6 = j3;
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, bo2VarA);
            tl8.P(e00Var3, uu5Var3, scbVarM);
            tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF0);
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 72.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.F, uu5Var3, 54);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarH);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA);
            tl8.P(e00Var3, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF1);
            uu5Var3.i0(1743483923);
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                int i5 = i4 + 1;
                int i6 = i3 + 1;
                if (i3 < 0) {
                    bn1.b0();
                    throw null;
                }
                int iIntValue3 = ((Number) obj).intValue();
                float f = iIntValue3 / iIntValue;
                float f2 = iIntValue3 > 0 ? 0.04f : 0.0f;
                if (f < f2) {
                    f = f2;
                }
                boolean z2 = num4 != null && num4.intValue() == i6;
                int i7 = size;
                int i8 = iIntValue;
                sr9 sr9VarC = ttf.c(new xj7(1.0f, true), 1.0f);
                ArrayList arrayList2 = arrayList;
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.H, uu5Var3, 48);
                int iHashCode3 = Long.hashCode(uu5Var3.U);
                scb scbVarM3 = uu5Var3.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarC);
                u03.d.getClass();
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var4, uu5Var3, bo2VarA2);
                tl8.P(e00Var3, uu5Var3, scbVarM3);
                tb2.x(iHashCode3, uu5Var3, e00Var2, uu5Var3);
                tl8.P(e00Var, uu5Var3, sr9VarF2);
                float f3 = 1.0f - f;
                if (f3 < 0.001f) {
                    f3 = 0.001f;
                }
                if (f3 <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                if (f3 > Float.MAX_VALUE) {
                    f3 = Float.MAX_VALUE;
                }
                ayc.k(uu5Var3, new xj7(f3, true));
                sr9 sr9VarF3 = ttf.f(pr9Var, 1.0f);
                if (f < 0.001f) {
                    f = 0.001f;
                }
                if (f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                sr9 sr9VarG = dtk.g(sr9VarF3.K(new xj7(f > r12 ? Float.MAX_VALUE : f, true)), khd.c(3.0f, 3.0f));
                if (z2) {
                    jC = j5;
                    j2 = j6;
                } else {
                    float f4 = iIntValue3 > 0 ? 0.8f : 0.25f;
                    j2 = j6;
                    jC = wl2.c(f4, j2);
                }
                ayc.k(uu5Var3, v76.w(sr9VarG, jC, qt.e));
                uu5Var3.r(true);
                j6 = j2;
                i3 = i6;
                iIntValue = i8;
                size = i7;
                arrayList = arrayList2;
                i4 = i5;
            }
            uu5Var3.r(false);
            uu5Var3.r(true);
            sr9 sr9VarF4 = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), xe8.D, uu5Var3, 6);
            int iHashCode4 = Long.hashCode(uu5Var3.U);
            scb scbVarM4 = uu5Var3.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var3, sr9VarF4);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA2);
            tl8.P(e00Var3, uu5Var3, scbVarM4);
            tb2.x(iHashCode4, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF5);
            uu5Var3.i0(578833277);
            int i9 = 1;
            int i10 = 11;
            while (i9 < i10) {
                boolean z3 = num4 != null && i9 == num4.intValue();
                int i11 = i10;
                String strValueOf = String.valueOf(i9);
                zk4 zk4Var2 = sl8.a;
                t5h t5hVar = ((pl8) uu5Var3.k(zk4Var2)).b.o;
                if (z3) {
                    po5 po5Var2 = po5.A;
                    uu5Var3.i0(578843136);
                    uu5Var3.r(false);
                    po5Var = po5Var2;
                    j = j5;
                } else {
                    uu5Var3.i0(578844455);
                    j = ((pl8) uu5Var3.k(zk4Var2)).a.s;
                    uu5Var3.r(false);
                    po5Var = null;
                }
                uu5 uu5Var4 = uu5Var3;
                r4h.b(strValueOf, new xj7(1.0f, true), j, null, 0L, null, po5Var, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, t5hVar, uu5Var4, 0, 24576, 113592);
                i9++;
                uu5Var3 = uu5Var4;
                i10 = i11;
                pr9Var = pr9Var;
                j5 = j5;
            }
            uu5Var2 = uu5Var3;
            sr9Var2 = pr9Var;
            lra.x(uu5Var2, false, true, true);
        } else {
            uu5Var2 = uu5Var3;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) tdbVar, (Object) num, (Object) sr9Var2, i, (byte) 25);
        }
    }
}
