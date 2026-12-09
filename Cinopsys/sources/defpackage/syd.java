package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class syd {
    public static final zk4 a = new zk4(new noc((byte) 27), (byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A(tdb tdbVar, int i, gt5 gt5Var, uu5 uu5Var, int i2) {
        Integer num;
        Object ts3Var;
        do7 do7Var;
        uu5Var.k0(1334357714);
        int i3 = i2 | (uu5Var.g(tdbVar) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        byte b = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z || objT == obj) {
                objT = ql2.n1(((l2) tdbVar).d(), new fvc((byte) 13));
                uu5Var.t0(objT);
            }
            List list = (List) objT;
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else if (((h0e) it.next()).a == i) {
                    break;
                } else {
                    i4++;
                }
            }
            Integer numValueOf = Integer.valueOf(i4);
            Integer numValueOf2 = Integer.valueOf(list.size());
            boolean zE = uu5Var.e(i4) | uu5Var.g(do7VarA) | uu5Var.h(zBooleanValue);
            Object objT3 = uu5Var.T();
            if (zE || objT3 == obj) {
                num = numValueOf2;
                do7Var = do7VarA;
                ts3Var = new ts3(i4, do7Var, zBooleanValue, e4aVar, (ja3) null);
                uu5Var.t0(ts3Var);
            } else {
                ts3Var = objT3;
                num = numValueOf2;
                do7Var = do7VarA;
            }
            jn4.i(numValueOf, num, (ut5) ts3Var, uu5Var);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            s1b s1bVar = new s1b(16.0f, 4.0f, 16.0f, 4.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            boolean zI = uu5Var.i(list) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objT4 = uu5Var.T();
            if (zI || objT4 == obj) {
                objT4 = new cu6(list, i, gt5Var, b);
                uu5Var.t0(objT4);
            }
            gk7.d(sr9VarF, do7Var, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT4, uu5Var, 24966, 0, 1000);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) tdbVar, i, (Object) gt5Var, i2, (byte) 21);
        }
    }

    public static final void B(final sr9 sr9Var, final String str, final boolean z, final int i, final boolean z2, final String str2, final int i2, final String str3, final String str4, final wt5 wt5Var, uu5 uu5Var, final int i3) {
        uu5Var.k0(-914031354);
        int i4 = i3 | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.g(str2) ? 131072 : 65536) | (uu5Var.e(i2) ? 1048576 : 524288) | (uu5Var.g(str3) ? 8388608 : 4194304) | (uu5Var.g(str4) ? 67108864 : 33554432) | (uu5Var.i(wt5Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i4 & 1, (306783379 & i4) != 306783378)) {
            final String strX = m20.x(2, uu5Var, str);
            ul8.d(z && strX != null, sr9Var, qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2).a(qr4.h(null, 0.9f, 5)), qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2).a(qr4.i(null, 0.9f, 5)), null, ul8.N(1562936110, new vt5() { // from class: ixd
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((u20) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        String str5 = strX;
                        if (str5 == null) {
                            uu5Var2.i0(-310749822);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-310749821);
                            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                            wa9 wa9VarC = tn1.c(xe8.y, false);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
                            wt5 wt5Var2 = wt5Var;
                            boolean z3 = wt5Var2 != null;
                            boolean zG = uu5Var2.g(wt5Var2);
                            String str6 = str2;
                            boolean zG2 = zG | uu5Var2.g(str6);
                            int i5 = i2;
                            boolean zE = zG2 | uu5Var2.e(i5);
                            String str7 = str3;
                            boolean zG3 = zE | uu5Var2.g(str7);
                            String str8 = str4;
                            boolean zG4 = zG3 | uu5Var2.g(str8);
                            Object objT = uu5Var2.T();
                            if (zG4 || objT == a13.a) {
                                koc kocVar = new koc(wt5Var2, str6, i5, str7, str8);
                                uu5Var2.t0(kocVar);
                                objT = kocVar;
                            }
                            m20.j(str5, i, z3, (et5) objT, z2, null, uu5Var2, 0, 32);
                            uu5Var2.r(true);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i4 << 3) & 112) | 196608, 16);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, z, i, z2, str2, i2, str3, str4, wt5Var, i3) { // from class: jxd
                public final /* synthetic */ String A;
                public final /* synthetic */ wt5 B;
                public final /* synthetic */ String t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ int v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ String x;
                public final /* synthetic */ int y;
                public final /* synthetic */ String z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    syd.B(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void C(String str, String str2, String str3, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        boolean z;
        uu5Var.k0(1868428103);
        int i2 = i | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.g(str3) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarK = sr9VarJ0.K(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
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
            if (gt5Var == null || xcg.X0(str2)) {
                uu5Var2 = uu5Var;
                z = true;
                uu5Var2.i0(-1465170095);
                uu5Var2.r(false);
            } else {
                uu5Var.i0(-1465505794);
                t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.n;
                long j = ((hc2) uu5Var.k(p6h.g)).i;
                boolean z2 = ((57344 & i2) == 16384) | ((i2 & 7168) == 2048);
                Object objT = uu5Var.T();
                if (z2 || objT == a13.a) {
                    objT = new hn4((byte) 8, gt5Var, str3);
                    uu5Var.t0(objT);
                }
                z = true;
                r4h.b(str2, ayc.q(pr9Var, false, null, null, (et5) objT, 15), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, (i2 >> 6) & 14, 24960, 110584);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.g, uu5Var2, ((i2 >> 3) & 14) | 1572864, 24960, 110522);
            uu5Var2.r(z);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 3, i, str, str2, str3, gt5Var, false);
        }
    }

    public static final void D(final boolean z, final boolean z2, final int i, final boolean z3, final sud sudVar, final gt5 gt5Var, uu5 uu5Var, final int i2) {
        jy1 jy1Var;
        boolean z4;
        boolean z5;
        String strL;
        boolean z6;
        uu5Var.k0(1336777526);
        int i3 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.i(sudVar) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            jy1 jy1Var2 = a13.a;
            if (z) {
                uu5Var.i0(1002911866);
                if (!z2) {
                    uu5Var.i0(-1090447831);
                    uu5Var.r(false);
                    strL = "This will add all episodes of this season to history";
                } else if (i > 0) {
                    uu5Var.i0(447998552);
                    strL = ual.V(R.plurals.mark_remaining_episodes_note, i, new Object[]{Integer.valueOf(i)}, uu5Var);
                    uu5Var.r(false);
                } else {
                    strL = cg5.l(uu5Var, 448002323, R.string.mark_remaining_episodes_note_unknown, uu5Var, false);
                }
                ea8 ea8Var = sudVar.i;
                String string = ea8Var != null ? ea8Var.toString() : null;
                int i4 = i3 & 458752;
                boolean z7 = i4 == 131072;
                Object objT = uu5Var.T();
                if (z7 || objT == jy1Var2) {
                    objT = new t9c(gt5Var, (byte) 24);
                    uu5Var.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean z8 = ((i3 & 112) == 32) | (i4 == 131072);
                Object objT2 = uu5Var.T();
                if (z8 || objT2 == jy1Var2) {
                    z6 = true;
                    objT2 = new qy9((byte) 1, gt5Var, z2);
                    uu5Var.t0(objT2);
                } else {
                    z6 = true;
                }
                z5 = z6;
                jy1Var = jy1Var2;
                z4 = false;
                c2i.i(string, et5Var, (vt5) objT2, strL, true, null, uu5Var, 24576, 32);
                uu5Var.r(false);
            } else {
                jy1Var = jy1Var2;
                z4 = false;
                z5 = true;
                uu5Var.i0(1003851724);
                uu5Var.r(false);
            }
            if (z3) {
                uu5Var.i0(1003892675);
                ea8 ea8Var2 = sudVar.i;
                String string2 = ea8Var2 != null ? ea8Var2.toString() : null;
                int i5 = i3 & 458752;
                boolean z9 = i5 == 131072 ? z5 : z4;
                Object objT3 = uu5Var.T();
                if (z9 || objT3 == jy1Var) {
                    objT3 = new t9c(gt5Var, (byte) 25);
                    uu5Var.t0(objT3);
                }
                et5 et5Var2 = (et5) objT3;
                boolean z10 = i5 == 131072 ? z5 : z4;
                Object objT4 = uu5Var.T();
                if (z10 || objT4 == jy1Var) {
                    objT4 = new ve2(gt5Var, (byte) 4);
                    uu5Var.t0(objT4);
                }
                c2i.i(string2, et5Var2, (vt5) objT4, "This will add another watch to all watched episodes", true, null, uu5Var, 27648, 32);
                uu5Var.r(z4);
            } else {
                uu5Var.i0(1004301100);
                uu5Var.r(z4);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, i, z3, sudVar, gt5Var, i2) { // from class: byd
                public final /* synthetic */ boolean q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ int u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ sud w;
                public final /* synthetic */ gt5 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    syd.D(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final oj8 E(do7 do7Var, v2 v2Var, tdb tdbVar, gt5 gt5Var, uu5 uu5Var, int i) {
        Object objT = uu5Var.T();
        ja3 ja3Var = null;
        Object obj = a13.a;
        if (objT == obj) {
            objT = tl8.B(null);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        Object objT2 = uu5Var.T();
        if (objT2 == obj) {
            objT2 = new c4b(0);
            uu5Var.t0(objT2);
        }
        c4b c4bVar = (c4b) objT2;
        boolean z = (((i & 7168) ^ 3072) > 2048 && uu5Var.g(gt5Var)) || (i & 3072) == 2048;
        Object objT3 = uu5Var.T();
        if (z || objT3 == obj) {
            objT3 = new qxb((Object) gt5Var, (Object) e4aVar, (Object) c4bVar, (byte) 13);
            uu5Var.t0(objT3);
        }
        gt5 gt5Var2 = (gt5) objT3;
        boolean zG = uu5Var.g(tdbVar);
        Object objT4 = uu5Var.T();
        if (zG || objT4 == obj) {
            if (((Boolean) e4aVar.getValue()) == null) {
                objT4 = null;
            } else {
                syf syfVarR = xw2.r();
                gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                syf syfVarU = xw2.u(syfVarR);
                try {
                    int iQ = kk8.Q(rl2.t0(v2Var, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                    Iterator<E> it = v2Var.iterator();
                    while (it.hasNext()) {
                        nx4 nx4Var = (nx4) it.next();
                        linkedHashMap.put(nx4Var.f, Integer.valueOf(nx4Var.a));
                    }
                    List list = do7Var.h().n;
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) linkedHashMap.get(((xn7) it2.next()).k);
                        if (num != null) {
                            arrayList.add(num);
                        }
                    }
                    nz6 nz6VarE1 = ql2.E1(arrayList);
                    int iQ2 = kk8.Q(rl2.t0(nz6VarE1, 10));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                    Iterator it3 = nz6VarE1.iterator();
                    while (((oz6) it3).u.hasNext()) {
                        mz6 mz6Var = (mz6) ((oz6) it3).next();
                        linkedHashMap2.put(Integer.valueOf(((Number) mz6Var.b).intValue()), Integer.valueOf(mz6Var.a));
                    }
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    objT4 = linkedHashMap2;
                } catch (Throwable th) {
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    throw th;
                }
            }
            uu5Var.t0(objT4);
        }
        Map map = (Map) objT4;
        Object obj2 = (l76) uu5Var.k(x13.h);
        boolean zI = uu5Var.i(map) | uu5Var.i(obj2);
        Object objT5 = uu5Var.T();
        if (zI || objT5 == obj) {
            objT5 = new ryd(map, obj2, e4aVar, ja3Var, (byte) 0);
            uu5Var.t0(objT5);
        }
        jn4.h((ut5) objT5, uu5Var, tdbVar);
        Integer numValueOf = Integer.valueOf(c4bVar.h());
        Object objT6 = uu5Var.T();
        if (objT6 == obj) {
            objT6 = new wd(e4aVar, ja3Var, (byte) 3);
            uu5Var.t0(objT6);
        }
        jn4.h((ut5) objT6, uu5Var, numValueOf);
        return new oj8(gt5Var2, map);
    }

    public static final sr9 F(rl7 rl7Var, boolean z) {
        pr9 pr9Var = pr9.q;
        return z ? rl7Var.a(pr9Var, ayc.o0(200, 0, null, 6), null, ayc.o0(150, 0, null, 6)) : pr9Var;
    }

    public static final void a(final boolean z, final Integer num, final v2 v2Var, final tdb tdbVar, final boolean z2, final boolean z3, final int i, final gt5 gt5Var, uu5 uu5Var, final int i2) {
        int i3;
        f0d f0dVarW;
        ut5 ut5Var;
        Object next;
        uu5Var.k0(-2029345422);
        int i4 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(num) ? 32 : 16) | (uu5Var.i(v2Var) ? 256 : 128) | (uu5Var.g(tdbVar) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.h(z3) ? 131072 : 65536);
        if ((i2 & 1572864) == 0) {
            i3 = i;
            i4 |= uu5Var.e(i3) ? 1048576 : 524288;
        } else {
            i3 = i;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i4 & 1, (4793491 & i4) != 4793490)) {
            if (!z || num == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5() { // from class: nyd
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        int i5 = i2;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i5 | 1);
                                syd.a(z, num, v2Var, tdbVar, z2, z3, i, gt5Var, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i5 | 1);
                                syd.a(z, num, v2Var, tdbVar, z2, z3, i, gt5Var, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                Iterator<E> it = v2Var.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((nx4) next).a != num.intValue());
                nx4 nx4Var = (nx4) next;
                String str = (String) tdbVar.get(num);
                boolean z4 = str == null || xcg.X0(str);
                String strD0 = ual.d0(R.string.my_note, uu5Var);
                String strE0 = nx4Var != null ? nx4Var.b : null;
                if (strE0 == null) {
                    uu5Var.i0(-285778448);
                    strE0 = ual.e0(R.string.episode_fallback_title, new Object[]{num}, uu5Var);
                } else {
                    uu5Var.i0(-285779006);
                }
                uu5Var.r(false);
                String str2 = strE0;
                int i5 = 29360128 & i4;
                boolean z5 = i5 == 8388608;
                Object objT = uu5Var.T();
                int i6 = i4;
                jy1 jy1Var = a13.a;
                if (z5 || objT == jy1Var) {
                    objT = new gyd(gt5Var, (byte) 12);
                    uu5Var.t0(objT);
                }
                et5 et5Var = (et5) objT;
                int i7 = i6 & 112;
                boolean z6 = (i5 == 8388608) | (i7 == 32);
                Object objT2 = uu5Var.T();
                if (z6 || objT2 == jy1Var) {
                    objT2 = new jvc(gt5Var, num, (byte) 1);
                    uu5Var.t0(objT2);
                }
                gt5 gt5Var2 = (gt5) objT2;
                boolean z7 = (i5 == 8388608) | (i7 == 32);
                Object objT3 = uu5Var.T();
                if (z7 || objT3 == jy1Var) {
                    objT3 = new s7a(gt5Var, num, (byte) 1);
                    uu5Var.t0(objT3);
                }
                yg7.k(strD0, str2, str, z2, z3, i3, et5Var, gt5Var2, !z4 ? (et5) objT3 : null, uu5Var, (i6 >> 3) & 523264, 0);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            ut5Var = new ut5() { // from class: nyd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    int i8 = i2;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i8 | 1);
                            syd.a(z, num, v2Var, tdbVar, z2, z3, i, gt5Var, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i8 | 1);
                            syd.a(z, num, v2Var, tdbVar, z2, z3, i, gt5Var, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f3  */
    public static final void b(nx4 nx4Var, boolean z, int i, Double d, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, uu5 uu5Var, int i2) {
        boolean z2;
        sr9 sr9Var;
        ea8 ea8Var;
        boolean z3;
        sr9 sr9VarQ;
        Integer numValueOf;
        boolean z4;
        boolean z5;
        uu5Var.k0(-197786304);
        int i3 = i2 | (uu5Var.i(nx4Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.g(d) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536) | (uu5Var.i(et5Var3) ? 1048576 : 524288) | (uu5Var.i(et5Var4) ? 8388608 : 4194304);
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            a3g a3gVar = (a3g) uu5Var.k(zc8.a);
            boolean z6 = a3gVar.a && !z;
            boolean z7 = a3gVar.b && !z;
            boolean z8 = a3gVar.c && !z;
            String str = nx4Var.d;
            ea8 ea8Var2 = nx4Var.c;
            int i4 = nx4Var.a;
            String string = ea8Var2 != null ? ea8Var2.toString() : null;
            if (string != null) {
                gu3 gu3Var = gu3.a;
                o37 o37VarE = gu3.E(string);
                if (o37VarE == null || rn3.b0(o37VarE, gu3.J()).a().compareTo(gu3.N()) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            l76 l76Var = (l76) uu5Var.k(x13.h);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            if (et5Var4 != null) {
                ea8Var = ea8Var2;
                z3 = true;
                sr9Var = sr9VarF;
                sr9VarQ = ayc.s(pr9Var, false, null, null, null, new vg0(l76Var, et5Var4, (byte) 18), et5Var, 239);
            } else {
                sr9Var = sr9VarF;
                ea8Var = ea8Var2;
                z3 = true;
                sr9VarQ = ayc.q(pr9Var, false, null, null, et5Var, 15);
            }
            sr9 sr9VarG0 = leg.G0(h8e.k(sr9Var.K(sr9VarQ), z2 ? 1.0f : 0.5f), 16.0f, 8.0f);
            ee0 ee0Var = new ee0(12.0f, z3, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z9 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z9) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarF2 = d26.f(1.7777778f, ttf.t(pr9Var, 120.0f), false);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF2);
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
            gjg.a(ttf.d(pr9Var, 1.0f), new z3g(8.0f, 8.0f, 8.0f, 8.0f), akd.n(uu5Var).r, 0L, 0.0f, 0.0f, null, ul8.N(-855368123, new kd0(str, z8, nx4Var), uu5Var), uu5Var, 12582918, 120);
            rg1 rg1Var = xe8.C;
            yn1 yn1Var = yn1.a;
            sr9 sr9VarG1 = leg.G0(v76.w(ttf.z(leg.F0(yn1Var.a(pr9Var, rg1Var), 4.0f), 3), wl2.c(0.7f, -72057594037927936L), khd.a), 4.0f, 2.0f);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarG1);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            r4h.b(String.valueOf(i4), null, -4294967296L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 1573248, 0, 131002);
            uu5Var.r(true);
            of9 of9Var = (of9) uu5Var.k(pf9.a);
            String strJ0 = qgl.j0(nx4Var.e, i4, (String) uu5Var.k(a));
            boolean zContainsKey = of9Var.m.containsKey(strJ0);
            boolean z10 = of9Var.l.containsKey(nx4Var.f) || of9Var.n.containsKey(strJ0);
            if (d != null) {
                int iQ = ul8.Q(d.doubleValue());
                numValueOf = Integer.valueOf(iQ);
                if (iQ <= 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            r9g.c(jsh.q, false, tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), false, zContainsKey, z10, false, numValueOf, (d == null || d.doubleValue() % 1.0d == 0.0d) ? null : d, null, uu5Var, 54, 584);
            uu5Var.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            String strE0 = nx4Var.b;
            if (strE0 == null) {
                uu5Var.i0(-1416428928);
                strE0 = ual.e0(R.string.episode_fallback_title, new Object[]{Integer.valueOf(i4)}, uu5Var);
                z4 = false;
            } else {
                z4 = false;
                uu5Var.i0(-1416429455);
            }
            uu5Var.r(z4);
            a7e.j0(strE0, z6, null, t5h.a(akd.o(uu5Var).k, 0L, 0L, po5.y, null, 0L, null, 0L, null, null, 0, 16777211), akd.n(uu5Var).q, 1, 2, uu5Var, 1769472, 4);
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF5);
            uu5Var.i0(-1484628697);
            StringBuilder sb = new StringBuilder();
            Integer num = nx4Var.g;
            if (num == null || num.intValue() <= 0) {
                num = null;
            }
            if (num == null) {
                uu5Var.i0(-106196251);
                z5 = false;
            } else {
                z5 = false;
                uu5Var.i0(-106196250);
                sb.append(lyb.t(num.intValue(), 2, 0, uu5Var, true));
            }
            uu5Var.r(z5);
            if (ea8Var != null) {
                String string2 = ea8Var.toString();
                if (sb.length() > 0) {
                    sb.append(" · ");
                }
                sb.append(dq4.m(string2));
            }
            String string3 = sb.toString();
            uu5Var.r(false);
            if (string3.length() > 0) {
                uu5Var.i0(-420710882);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                r4h.b(string3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), wl2.c(0.6f, akd.n(uu5Var).q), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, 0, 24960, 110584);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-420318236);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            String str2 = nx4Var.h;
            String str3 = (str2 == null || str2.length() <= 0) ? null : str2;
            if (str3 == null) {
                uu5Var.i0(-958482387);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-958482386);
                a7e.j0(str3, z7, null, akd.o(uu5Var).l, wl2.c(0.6f, akd.n(uu5Var).q), 1, 2, uu5Var, 1769472, 4);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            m20.a(z, et5Var2, null, et5Var3, i, false, uu5Var, ((i3 >> 3) & 14) | ((i3 >> 12) & 112) | ((i3 >> 9) & 7168) | ((i3 << 9) & 458752), 84);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d7a(nx4Var, z, i, d, et5Var, et5Var2, et5Var3, et5Var4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r27v0, types: [uu5] */
    public static final void c(boolean z, final Integer num, boolean z2, final Integer num2, v2 v2Var, nk8 nk8Var, final gt5 gt5Var, uu5 uu5Var, int i) {
        Object obj;
        ?? r1;
        Object next;
        String strP;
        String str;
        ea8 ea8Var;
        Object next2;
        String strP2;
        final byte b;
        String str2;
        ea8 ea8Var2;
        uu5Var.k0(-717388093);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(num) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.g(num2) ? 2048 : 1024) | (uu5Var.i(v2Var) ? 16384 : 8192) | (uu5Var.i(nk8Var) ? 131072 : 65536) | (uu5Var.i(gt5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            Object obj2 = a13.a;
            String string = null;
            if (!z || num == null) {
                obj = obj2;
                r1 = 0;
                uu5Var.i0(49985055);
                uu5Var.r(false);
            } else {
                uu5Var.i0(49050002);
                Iterator it = v2Var.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (((nx4) next2).a != num.intValue());
                nx4 nx4Var = (nx4) next2;
                String string2 = (nx4Var == null || (ea8Var2 = nx4Var.c) == null) ? null : ea8Var2.toString();
                if (nx4Var == null || (str2 = nx4Var.b) == null) {
                    strP2 = "Mark Episode " + num + " as watched";
                } else {
                    strP2 = lra.p("Mark \"", str2, "\" as watched");
                }
                int i3 = i2 & 3670016;
                boolean z3 = i3 == 1048576;
                Object objT = uu5Var.T();
                if (z3 || objT == obj2) {
                    objT = new t9c(gt5Var, (byte) 27);
                    uu5Var.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean z4 = (i3 == 1048576) | ((i2 & 112) == 32);
                Object objT2 = uu5Var.T();
                if (z4 || objT2 == obj2) {
                    b = 0;
                    objT2 = new vt5() { // from class: fyd
                        @Override // defpackage.vt5
                        public final Object g(Object obj3, Object obj4, Object obj5) {
                            byte b2 = b;
                            woi woiVar = woi.a;
                            Integer num3 = num;
                            gt5 gt5Var2 = gt5Var;
                            String str3 = (String) obj3;
                            Boolean bool = (Boolean) obj4;
                            switch (b2) {
                                case 0:
                                    str3.getClass();
                                    gt5Var2.j(new xud(num3.intValue(), str3, bool.booleanValue(), (qk8) obj5));
                                    break;
                                default:
                                    bool.getClass();
                                    str3.getClass();
                                    gt5Var2.j(new bwd(num3.intValue(), str3));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var.t0(objT2);
                } else {
                    b = 0;
                }
                obj = obj2;
                ?? r2 = b;
                c2i.i(string2, et5Var, (vt5) objT2, strP2, false, nk8Var, uu5Var, (458752 & i2) | 24576, 0);
                uu5Var.r(r2);
                r1 = r2;
            }
            if (!z2 || num2 == null) {
                uu5Var.i0(50672511);
                uu5Var.r(r1);
            } else {
                uu5Var.i0(50077652);
                Iterator it2 = v2Var.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((nx4) next).a != num2.intValue());
                nx4 nx4Var2 = (nx4) next;
                if (nx4Var2 != null && (ea8Var = nx4Var2.c) != null) {
                    string = ea8Var.toString();
                }
                String str3 = string;
                int i4 = i2 & 3670016;
                ?? r12 = i4 == 1048576 ? 1 : r1;
                Object objT3 = uu5Var.T();
                if (r12 != 0 || objT3 == obj) {
                    objT3 = new t9c(gt5Var, (byte) 28);
                    uu5Var.t0(objT3);
                }
                et5 et5Var2 = (et5) objT3;
                int i5 = (i4 == 1048576 ? 1 : r1) | ((i2 & 7168) == 2048 ? 1 : r1);
                Object objT4 = uu5Var.T();
                if (i5 != 0 || objT4 == obj) {
                    final byte b2 = 1;
                    objT4 = new vt5() { // from class: fyd
                        @Override // defpackage.vt5
                        public final Object g(Object obj3, Object obj4, Object obj5) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            Integer num3 = num2;
                            gt5 gt5Var2 = gt5Var;
                            String str4 = (String) obj3;
                            Boolean bool = (Boolean) obj4;
                            switch (b3) {
                                case 0:
                                    str4.getClass();
                                    gt5Var2.j(new xud(num3.intValue(), str4, bool.booleanValue(), (qk8) obj5));
                                    break;
                                default:
                                    bool.getClass();
                                    str4.getClass();
                                    gt5Var2.j(new bwd(num3.intValue(), str4));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var.t0(objT4);
                }
                vt5 vt5Var = (vt5) objT4;
                if (nx4Var2 == null || (str = nx4Var2.b) == null) {
                    strP = "Add another viewing of Episode " + num2;
                } else {
                    strP = lra.p("Add another viewing of \"", str, "\"");
                }
                c2i.i(str3, et5Var2, vt5Var, strP, false, null, uu5Var, 0, 48);
                uu5Var.r(r1);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(z, num, z2, num2, v2Var, nk8Var, gt5Var, i);
        }
    }

    public static final void d(final sr9 sr9Var, final boolean z, final boolean z2, final Double d, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final boolean z7, final Integer num, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final String str, final String str2, final int i, final wv0 wv0Var, final et5 et5Var, final et5 et5Var2, final ut5 ut5Var, final et5 et5Var3, final gt5 gt5Var, final ypa ypaVar, final boolean z15, final boolean z16, final boolean z17, final wt5 wt5Var, uu5 uu5Var, final int i2) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1490064927);
        int i3 = i2 | (uu5Var2.g(sr9Var) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.h(z2) ? 256 : 128) | (uu5Var2.g(d) ? 2048 : 1024) | (uu5Var2.h(z3) ? 16384 : 8192) | (uu5Var2.h(z4) ? 131072 : 65536) | (uu5Var2.h(z5) ? 1048576 : 524288) | (uu5Var2.h(z6) ? 8388608 : 4194304) | (uu5Var2.h(z7) ? 67108864 : 33554432) | (uu5Var2.g(num) ? 536870912 : 268435456);
        int i4 = (uu5Var2.h(z8) ? (char) 4 : (char) 2) | (uu5Var2.h(z9) ? ' ' : (char) 16) | (uu5Var2.h(z10) ? 256 : 128) | (uu5Var2.h(z11) ? 2048 : 1024) | (uu5Var2.h(z12) ? 16384 : 8192) | (uu5Var2.h(z13) ? 131072 : 65536) | (uu5Var2.h(z14) ? 1048576 : 524288) | (uu5Var2.g(str) ? 8388608 : 4194304) | (uu5Var2.g(str2) ? 67108864 : 33554432) | (uu5Var2.e(i) ? 536870912 : 268435456);
        int i5 = 48 | (uu5Var2.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var2.i(et5Var2) ? 256 : 128) | (uu5Var2.i(ut5Var) ? 2048 : 1024) | (uu5Var2.i(et5Var3) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536) | (uu5Var2.i(ypaVar) ? 1048576 : 524288) | (uu5Var2.h(z15) ? 8388608 : 4194304) | (uu5Var2.h(z16) ? 67108864 : 33554432) | (uu5Var2.h(z17) ? 536870912 : 268435456);
        byte b = 3;
        if (uu5Var2.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && ((uu5Var2.g(wt5Var) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(sr9Var, 1.0f), 16.0f, 0.0f, 2), 0.0f, 16.0f, 0.0f, 16.0f, 5);
            bo2 bo2VarA = zn2.a(new ee0(16.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
            int i6 = i5 & 458752;
            boolean z18 = i6 == 131072;
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z18 || objT == jy1Var) {
                objT = new t9c(gt5Var, (byte) 19);
                uu5Var2.t0(objT);
            }
            et5 et5Var4 = (et5) objT;
            if (!z8) {
                et5Var4 = null;
            }
            et5 et5Var5 = z9 ? et5Var : null;
            boolean z19 = i6 == 131072;
            Object objT2 = uu5Var2.T();
            if (z19 || objT2 == jy1Var) {
                objT2 = new t9c(gt5Var, (byte) 20);
                uu5Var2.t0(objT2);
            }
            et5 et5Var6 = (et5) objT2;
            if (!z10) {
                et5Var6 = null;
            }
            boolean z20 = yy1.q0(wv0Var) || z11;
            et5 et5Var7 = et5Var6;
            boolean z21 = ((i5 & 7168) == 2048) | ((i4 & 234881024) == 67108864) | ((i4 & 1879048192) == 536870912);
            Object objT3 = uu5Var2.T();
            if (z21 || objT3 == jy1Var) {
                objT3 = new mm6(ut5Var, str2, i, b);
                uu5Var2.t0(objT3);
            }
            et5 et5Var8 = (et5) objT3;
            if (!z20) {
                et5Var8 = null;
            }
            boolean z22 = (i6 == 131072) | ((i3 & 458752) == 131072);
            Object objT4 = uu5Var2.T();
            if (z22 || objT4 == jy1Var) {
                objT4 = new sk((byte) 7, gt5Var, z4);
                uu5Var2.t0(objT4);
            }
            et5 et5Var9 = (et5) objT4;
            if (!z12) {
                et5Var9 = null;
            }
            et5 et5Var10 = (!z13 || str == null) ? null : et5Var2;
            boolean z23 = i6 == 131072;
            et5 et5Var11 = et5Var9;
            Object objT5 = uu5Var2.T();
            if (z23 || objT5 == jy1Var) {
                objT5 = new t9c(gt5Var, (byte) 21);
                uu5Var2.t0(objT5);
            }
            et5 et5Var12 = (et5) objT5;
            if (!z14) {
                et5Var12 = null;
            }
            et5 et5Var13 = et5Var12;
            boolean z24 = (i6 == 131072) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objT6 = uu5Var2.T();
            if (z24 || objT6 == jy1Var) {
                objT6 = new et5() { // from class: oxd
                    @Override // defpackage.et5
                    public final Object b() {
                        Object obj;
                        if (z) {
                            obj = kwd.a;
                        } else {
                            obj = z2 ? owd.a : nwd.a;
                        }
                        gt5Var.j(obj);
                        return woi.a;
                    }
                };
                uu5Var2.t0(objT6);
            }
            m20.i(z, z2, d, z3, z4, z5, (et5) objT6, et5Var4, et5Var5, et5Var7, et5Var8, et5Var11, et5Var10, z6, z7, et5Var13, num, et5Var3, null, uu5Var2, (i3 >> 3) & 524286, 262144);
            k2a.l(ypaVar, z15, z16, (wt5Var == null || !z17) ? null : wt5Var, null, 0.0f, uu5Var, (i5 >> 18) & 1022, 48);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, d, z3, z4, z5, z6, z7, num, z8, z9, z10, z11, z12, z13, z14, str, str2, i, wv0Var, et5Var, et5Var2, ut5Var, et5Var3, gt5Var, ypaVar, z15, z16, z17, wt5Var, i2) { // from class: pxd
                public final /* synthetic */ boolean A;
                public final /* synthetic */ Integer B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ boolean F;
                public final /* synthetic */ boolean G;
                public final /* synthetic */ boolean H;
                public final /* synthetic */ boolean I;
                public final /* synthetic */ String J;
                public final /* synthetic */ String K;
                public final /* synthetic */ int L;
                public final /* synthetic */ wv0 M;
                public final /* synthetic */ et5 N;
                public final /* synthetic */ et5 O;
                public final /* synthetic */ ut5 P;
                public final /* synthetic */ et5 Q;
                public final /* synthetic */ gt5 R;
                public final /* synthetic */ ypa S;
                public final /* synthetic */ boolean T;
                public final /* synthetic */ boolean U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ wt5 W;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ Double v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    syd.d(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(int i, et5 et5Var, uu5 uu5Var, boolean z) {
        uu5Var.k0(141478214);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            if (z) {
                uu5Var.i0(1414727795);
                ayc.k(uu5Var, ttf.p(leg.F0(pr9Var, 8.0f), 48.0f));
                uu5Var.r(false);
            } else {
                uu5Var.i0(1414856073);
                sr9 sr9VarP = ttf.p(leg.F0(pr9Var, 8.0f), 48.0f);
                jhd jhdVar = khd.a;
                zk4 zk4Var = sl8.a;
                gjg.c(et5Var, sr9VarP, false, jhdVar, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r), ((pl8) uu5Var.k(zk4Var)).a.q, 0.0f, 0.0f, null, null, lyb.G, uu5Var, (i2 >> 3) & 14, 964);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(z, et5Var, i, (byte) 11);
        }
    }

    public static final void f(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(-2039724119);
        int i3 = i2 & 1;
        int i4 = i3 != 0 ? i | 6 : (uu5Var.g(sr9Var) ? 4 : 2) | i;
        if (uu5Var.Y(i4 & 1, (i4 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            if (i3 != 0) {
                sr9Var = pr9Var;
            }
            sr9 sr9VarH0 = leg.H0(ttf.f(sr9Var, 1.0f), 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.h(ttf.f(pr9Var, 1.0f), 52.0f))));
            ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
            uu5Var.i0(-1340386201);
            for (int i5 = 0; i5 < 6; i5++) {
                tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(ttf.f(pr9Var, 1.0f), 64.0f))));
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gu((byte) 7, i, i2, sr9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    public static final void g(final boolean z, final Integer num, final v2 v2Var, final String str, final int i, final yd9 yd9Var, final boolean z2, final gt5 gt5Var, uu5 uu5Var, final int i2) {
        int i3;
        yd9 yd9Var2;
        gt5 gt5Var2;
        String str2;
        String str3;
        String strP;
        Object next;
        uu5Var.k0(-422758866);
        int i4 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(num) ? 32 : 16) | (uu5Var.i(v2Var) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | (uu5Var.e(i) ? 16384 : 8192) | (uu5Var.g(yd9Var) ? 131072 : 65536) | (uu5Var.h(z2) ? 1048576 : 524288);
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 8388608 : 4194304;
        }
        if (!uu5Var.Y(i4 & 1, (4793491 & i4) != 4793490)) {
            i3 = i;
            yd9Var2 = yd9Var;
            gt5Var2 = gt5Var;
            str2 = str;
            uu5Var.b0();
        } else {
            if (!z) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b = 0;
                    f0dVarW.d = new ut5() { // from class: zxd
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b2 = b;
                            woi woiVar = woi.a;
                            int i5 = i2;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i5 | 1);
                                    syd.g(z, num, v2Var, str, i, yd9Var, z2, gt5Var, (uu5) obj, iK);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i5 | 1);
                                    syd.g(z, num, v2Var, str, i, yd9Var, z2, gt5Var, (uu5) obj, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            i3 = i;
            yd9Var2 = yd9Var;
            gt5Var2 = gt5Var;
            str2 = str;
            String strT = null;
            if (num != null) {
                int iIntValue = num.intValue();
                Iterator<E> it = v2Var.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((nx4) next).a != iIntValue);
                nx4 nx4Var = (nx4) next;
                if (nx4Var != null) {
                    str3 = nx4Var.b;
                } else {
                    str3 = null;
                }
            } else {
                str3 = null;
            }
            if (str3 != null) {
                strP = bjb.q(str2, " - ", lt4.x(i3, num.intValue()), ": ", str3);
            } else {
                strP = lra.p(str2, " - ", lt4.x(i3, num != null ? num.intValue() : 0));
            }
            int i5 = 29360128 & i4;
            boolean z3 = i5 == 8388608;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                objT = new t9c(gt5Var2, (byte) 22);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean z4 = i5 == 8388608;
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new t9c(gt5Var2, (byte) 23);
                uu5Var.t0(objT2);
            }
            et5 et5Var2 = (et5) objT2;
            if (yd9Var2 == null) {
                uu5Var.i0(-1564321183);
            } else {
                uu5Var.i0(1750653344);
                strT = ck7.T(yd9Var2, uu5Var);
            }
            uu5Var.r(false);
            k2g.l(strP, et5Var, et5Var2, strT, z2, uu5Var, (i4 >> 6) & 57344, 0);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b2 = 1;
            final String str4 = str2;
            final int i6 = i3;
            final yd9 yd9Var3 = yd9Var2;
            final gt5 gt5Var3 = gt5Var2;
            f0dVarW2.d = new ut5() { // from class: zxd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    int i7 = i2;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i7 | 1);
                            syd.g(z, num, v2Var, str4, i6, yd9Var3, z2, gt5Var3, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i7 | 1);
                            syd.g(z, num, v2Var, str4, i6, yd9Var3, z2, gt5Var3, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void h(final boolean z, final Integer num, final boolean z2, final String str, final String str2, final String str3, final boolean z3, final yd9 yd9Var, final v2 v2Var, final String str4, final int i, final String str5, final Integer num2, final String str6, final gt5 gt5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        boolean z4;
        Object next;
        String str7;
        uu5Var.k0(163847129);
        int i5 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(num) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | (uu5Var.g(str2) ? 16384 : 8192) | (uu5Var.g(str3) ? 131072 : 65536) | (uu5Var.h(z3) ? 1048576 : 524288) | (uu5Var.g(yd9Var) ? 8388608 : 4194304) | (uu5Var.i(v2Var) ? 67108864 : 33554432) | (uu5Var.g(str4) ? 536870912 : 268435456);
        int i6 = i3 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.g(str5) ? 32 : 16) | (uu5Var.g(num2) ? 256 : 128) | (uu5Var.g(str6) ? 2048 : 1024);
        if ((i3 & 24576) == 0) {
            i6 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        int i7 = i6;
        if (uu5Var.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i7 & 9363) == 9362) ? false : true)) {
            String strT = null;
            jy1 jy1Var = a13.a;
            if (!z || num == null) {
                i4 = i7;
                uu5Var.i0(2088399273);
                uu5Var.r(false);
            } else {
                uu5Var.i0(2087591072);
                Iterator<E> it = v2Var.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i4 = i7;
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        i4 = i7;
                        if (((nx4) next).a == num.intValue()) {
                            break;
                        } else {
                            i7 = i4;
                        }
                    }
                }
                nx4 nx4Var = (nx4) next;
                String strP = lra.p(str4, " - ", lt4.x(i, num.intValue()));
                Integer num3 = nx4Var != null ? nx4Var.g : null;
                int i8 = i4 & 57344;
                boolean z5 = i8 == 16384;
                Object objT = uu5Var.T();
                if (z5 || objT == jy1Var) {
                    objT = new n9c(gt5Var, (byte) 14);
                    uu5Var.t0(objT);
                }
                gt5 gt5Var2 = (gt5) objT;
                boolean z6 = i8 == 16384;
                Object objT2 = uu5Var.T();
                if (z6 || objT2 == jy1Var) {
                    objT2 = new gyd(gt5Var, (byte) 8);
                    uu5Var.t0(objT2);
                }
                et5 et5Var = (et5) objT2;
                boolean z7 = i8 == 16384;
                Object objT3 = uu5Var.T();
                if (z7 || objT3 == jy1Var) {
                    objT3 = new gyd(gt5Var, (byte) 9);
                    uu5Var.t0(objT3);
                }
                et5 et5Var2 = (et5) objT3;
                wh9 wh9Var = wh9.u;
                if (yd9Var == null) {
                    uu5Var.i0(2088366102);
                    uu5Var.r(false);
                    str7 = null;
                } else {
                    uu5Var.i0(-1456654005);
                    String strT2 = ck7.T(yd9Var, uu5Var);
                    uu5Var.r(false);
                    str7 = strT2;
                }
                jz1.b(strP, str5, null, num3, str3, gt5Var2, z3, et5Var, et5Var2, wh9Var, num2, str6, str7, uu5Var, (i4 & 112) | 805306752 | ((i5 >> 3) & 57344) | (3670016 & i5));
                uu5Var.r(false);
            }
            if (!z2 || str == null) {
                uu5Var.i0(2088880393);
                uu5Var.r(false);
            } else {
                uu5Var.i0(2088479656);
                String str8 = str2 == null ? "" : str2;
                int i9 = i4 & 57344;
                boolean z8 = i9 == 16384;
                Object objT4 = uu5Var.T();
                if (z8 || objT4 == jy1Var) {
                    objT4 = new gyd(gt5Var, (byte) 10);
                    uu5Var.t0(objT4);
                }
                et5 et5Var3 = (et5) objT4;
                boolean z9 = i9 == 16384;
                Object objT5 = uu5Var.T();
                if (z9 || objT5 == jy1Var) {
                    objT5 = new gyd(gt5Var, (byte) 11);
                    uu5Var.t0(objT5);
                }
                et5 et5Var4 = (et5) objT5;
                if (yd9Var == null) {
                    uu5Var.i0(2088847222);
                    z4 = false;
                } else {
                    z4 = false;
                    uu5Var.i0(-1456638485);
                    strT = ck7.T(yd9Var, uu5Var);
                }
                uu5Var.r(z4);
                ry1.c(str, str8, z3, et5Var3, et5Var4, strT, uu5Var, ((i5 >> 9) & 14) | ((i5 >> 12) & 896));
                uu5Var.r(z4);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, num, z2, str, str2, str3, z3, yd9Var, v2Var, str4, i, str5, num2, str6, gt5Var, i2, i3) { // from class: iyd
                public final /* synthetic */ v2 A;
                public final /* synthetic */ String B;
                public final /* synthetic */ int C;
                public final /* synthetic */ String D;
                public final /* synthetic */ Integer E;
                public final /* synthetic */ String F;
                public final /* synthetic */ gt5 G;
                public final /* synthetic */ char H;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ Integer t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ String v;
                public final /* synthetic */ String w;
                public final /* synthetic */ String x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ yd9 z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.H = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    int iK2 = nal.K(this.H);
                    syd.h(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final void i(v2 v2Var, tdb tdbVar, tdb tdbVar2, int i, sr9 sr9Var, uu5 uu5Var, int i2) {
        double d;
        boolean z;
        boolean z2;
        String strE0;
        uu5Var.k0(-1706262882);
        int i3 = i2 | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.g(tdbVar) ? 32 : 16) | (uu5Var.g(tdbVar2) ? 256 : 128) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.g(sr9Var) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            Resources resources = (Resources) uu5Var.k(st.c);
            boolean zG = uu5Var.g(v2Var) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                v2Var.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj : v2Var) {
                    Double d2 = ((nx4) obj).i;
                    if ((d2 != null ? d2.doubleValue() : 0.0d) > 0.0d) {
                        arrayList.add(obj);
                    }
                }
                d = 0.0d;
                List<nx4> listN1 = ql2.n1(arrayList, new mcc((byte) 28));
                ArrayList arrayList2 = new ArrayList(rl2.t0(listN1, 10));
                for (nx4 nx4Var : listN1) {
                    int i4 = nx4Var.a;
                    String string = resources.getString(R.string.chart_point_episode, Integer.valueOf(i4));
                    string.getClass();
                    Double d3 = nx4Var.i;
                    d3.getClass();
                    arrayList2.add(new gvc(string, d3.doubleValue(), nx4Var.j, (Double) tdbVar.get(Integer.valueOf(i4)), Integer.valueOf(i), Integer.valueOf(i4), nx4Var.b));
                }
                objT = ayc.k0(arrayList2);
                uu5Var.t0(objT);
            } else {
                d = 0.0d;
            }
            v2 v2Var2 = (v2) objT;
            a3g a3gVar = (a3g) uu5Var.k(zc8.a);
            boolean zG2 = uu5Var.g(v2Var) | ((i3 & 896) == 256);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                v2Var.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : v2Var) {
                    Double d4 = ((nx4) obj2).i;
                    if ((d4 != null ? d4.doubleValue() : d) > d) {
                        arrayList3.add(obj2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    z = false;
                    break;
                }
                int size = arrayList3.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        z = false;
                        break;
                    }
                    Object obj3 = arrayList3.get(i5);
                    i5++;
                    if (!e77.i(tdbVar2.get(Integer.valueOf(((nx4) obj3).a)), Boolean.TRUE)) {
                        z = true;
                        break;
                    }
                }
                objT2 = Boolean.valueOf(z);
                uu5Var.t0(objT2);
            }
            boolean zBooleanValue = ((Boolean) objT2).booleanValue();
            if (i == 0) {
                z2 = false;
                strE0 = cg5.l(uu5Var, -338475324, R.string.season_specials, uu5Var, false);
            } else {
                z2 = false;
                uu5Var.i0(-338405326);
                strE0 = ual.e0(R.string.season_number_label, new Object[]{Integer.valueOf(i)}, uu5Var);
                uu5Var.r(false);
            }
            aab.e(v2Var2, strE0, sr9Var, null, (a3gVar.d && zBooleanValue) ? true : z2, false, null, null, uu5Var, (i3 >> 6) & 896, 232);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm(v2Var, tdbVar, tdbVar2, i, sr9Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:708:0x0d61  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v159 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r224v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49, types: [int] */
    /* JADX WARN: Type inference failed for: r2v59 */
    public static final void j(final sud sudVar, final boolean z, final v2 v2Var, final boolean z2, final String str, final int i, final String str2, final String str3, final Integer num, final boolean z3, final Double d, final tdb tdbVar, final tdb tdbVar2, final tdb tdbVar3, final tdb tdbVar4, final tdb tdbVar5, final gt5 gt5Var, final boolean z4, final boolean z5, final boolean z6, final String str4, final int i2, final String str5, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final int i3, final Integer num2, final boolean z15, final Integer num3, final tx4 tx4Var, final nk8 nk8Var, final boolean z16, final Integer num4, final boolean z17, final Integer num5, final String str6, final boolean z18, final boolean z19, final boolean z20, final boolean z21, final boolean z22, final boolean z23, final boolean z24, final deb debVar, final Set set, final boolean z25, final tdb tdbVar6, final boolean z26, final Integer num6, final boolean z27, final boolean z28, final boolean z29, final yd9 yd9Var, final boolean z30, final boolean z31, final String str7, final String str8, final String str9, final Integer num7, final d92 d92Var, final boolean z32, final gt5 gt5Var2, final boolean z33, final boolean z34, final boolean z35, final v2 v2Var2, final v2 v2Var3, final boolean z36, final Integer num8, final tdb tdbVar7, final tdb tdbVar8, final deb debVar2, final wv0 wv0Var, final boolean z37, final boolean z38, final boolean z39, final int i4, final boolean z40, final boolean z41, final boolean z42, final boolean z43, final boolean z44, final boolean z45, final boolean z46, final boolean z47, final et5 et5Var, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var2, final gt5 gt5Var5, final ut5 ut5Var, final vt5 vt5Var, final gt5 gt5Var6, final gt5 gt5Var7, final wt5 wt5Var, final wt5 wt5Var2, final wt5 wt5Var3, final wt5 wt5Var4, final gt5 gt5Var8, final gt5 gt5Var9, uu5 uu5Var, final int i5) {
        ?? r0;
        String strE0;
        String str10;
        final oj8 oj8Var;
        final e4a e4aVar;
        boolean z48;
        boolean z49;
        sud sudVar2;
        v2 v2Var4;
        boolean z50;
        Object obj;
        ?? r2;
        boolean z51;
        uu5Var.k0(-1202916105);
        int i6 = i5 | (uu5Var.i(sudVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(v2Var) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.g(str) ? 16384 : 8192) | (uu5Var.e(i) ? 131072 : 65536) | (uu5Var.g(str2) ? 1048576 : 524288) | (uu5Var.g(str3) ? 8388608 : 4194304) | (uu5Var.g(num) ? 67108864 : 33554432) | (uu5Var.h(z3) ? 536870912 : 268435456);
        int i7 = (uu5Var.g(d) ? 4 : 2) | (uu5Var.g(tdbVar) ? 32 : 16) | (uu5Var.g(tdbVar2) ? 256 : 128) | (uu5Var.g(tdbVar3) ? 2048 : 1024) | (uu5Var.g(tdbVar4) ? 16384 : 8192) | (uu5Var.g(tdbVar5) ? 131072 : 65536) | (uu5Var.i(gt5Var) ? 1048576 : 524288) | (uu5Var.h(z4) ? 8388608 : 4194304) | (uu5Var.h(z5) ? 67108864 : 33554432) | (uu5Var.h(z6) ? 536870912 : 268435456);
        int i8 = (uu5Var.g(str4) ? 4 : 2) | (uu5Var.e(i2) ? 32 : 16) | (uu5Var.g(str5) ? 256 : 128) | (uu5Var.h(z7) ? 2048 : 1024) | (uu5Var.h(z8) ? 16384 : 8192) | (uu5Var.h(z9) ? 131072 : 65536) | (uu5Var.h(z10) ? 1048576 : 524288) | (uu5Var.h(z11) ? 8388608 : 4194304) | (uu5Var.h(z12) ? 67108864 : 33554432) | (uu5Var.h(z13) ? 536870912 : 268435456);
        int i9 = (uu5Var.h(z14) ? 4 : 2) | (uu5Var.e(i3) ? 32 : 16) | (uu5Var.g(num2) ? 256 : 128) | (uu5Var.h(z15) ? 2048 : 1024) | (uu5Var.g(num3) ? 16384 : 8192) | (uu5Var.i(tx4Var) ? 131072 : 65536) | (uu5Var.i(nk8Var) ? 1048576 : 524288) | (uu5Var.h(z16) ? 8388608 : 4194304) | (uu5Var.g(num4) ? 67108864 : 33554432) | (uu5Var.h(z17) ? 536870912 : 268435456);
        int i10 = (uu5Var.g(num5) ? 4 : 2) | (uu5Var.g(str6) ? 32 : 16) | (uu5Var.h(z18) ? 256 : 128) | (uu5Var.h(z19) ? 2048 : 1024) | (uu5Var.h(z20) ? 16384 : 8192) | (uu5Var.h(z21) ? 131072 : 65536) | (uu5Var.h(z22) ? 1048576 : 524288) | (uu5Var.h(z23) ? 8388608 : 4194304) | (uu5Var.h(z24) ? 67108864 : 33554432) | (uu5Var.g(debVar) ? 536870912 : 268435456);
        int i11 = (uu5Var.g(set) ? 4 : 2) | (uu5Var.h(z25) ? 32 : 16) | (uu5Var.g(tdbVar6) ? 256 : 128) | (uu5Var.h(z26) ? 2048 : 1024) | (uu5Var.g(num6) ? 16384 : 8192) | (uu5Var.h(z27) ? 131072 : 65536) | (uu5Var.h(z28) ? 1048576 : 524288) | (uu5Var.h(z29) ? 8388608 : 4194304) | (uu5Var.g(yd9Var) ? 67108864 : 33554432) | (uu5Var.h(z30) ? 536870912 : 268435456);
        int i12 = (uu5Var.h(z31) ? 4 : 2) | (uu5Var.g(str7) ? 32 : 16) | (uu5Var.g(str8) ? 256 : 128) | (uu5Var.g(str9) ? 2048 : 1024) | (uu5Var.g(num7) ? 16384 : 8192) | (uu5Var.g(d92Var) ? 131072 : 65536) | (uu5Var.h(z32) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.h(z33) ? 67108864 : 33554432) | (uu5Var.h(z34) ? 536870912 : 268435456);
        int i13 = (uu5Var.h(z35) ? 4 : 2) | (uu5Var.i(v2Var2) ? 32 : 16) | (uu5Var.i(v2Var3) ? 256 : 128) | (uu5Var.h(z36) ? 2048 : 1024) | (uu5Var.g(num8) ? 16384 : 8192) | (uu5Var.g(tdbVar7) ? 131072 : 65536) | (uu5Var.i(tdbVar8) ? 1048576 : 524288) | (uu5Var.g(debVar2) ? 8388608 : 4194304) | (uu5Var.e(wv0Var.ordinal()) ? 67108864 : 33554432) | (uu5Var.h(z37) ? 536870912 : 268435456);
        int i14 = (uu5Var.h(z38) ? 4 : 2) | (uu5Var.h(z39) ? 32 : 16) | (uu5Var.e(i4) ? 256 : 128) | (uu5Var.h(z40) ? 2048 : 1024) | (uu5Var.h(z41) ? 16384 : 8192) | (uu5Var.h(z42) ? 131072 : 65536) | (uu5Var.h(z43) ? 1048576 : 524288) | (uu5Var.h(z44) ? 8388608 : 4194304) | (uu5Var.h(z45) ? 67108864 : 33554432) | (uu5Var.h(z46) ? 536870912 : 268435456);
        int i15 = 805306368 | (uu5Var.h(z47) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var3) ? 256 : 128) | (uu5Var.i(gt5Var4) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | (uu5Var.i(gt5Var5) ? 131072 : 65536) | (uu5Var.i(ut5Var) ? 1048576 : 524288) | (uu5Var.i(vt5Var) ? 8388608 : 4194304) | (uu5Var.i(gt5Var6) ? 67108864 : 33554432);
        int i16 = (uu5Var.i(wt5Var) ? 4 : 2) | (uu5Var.i(wt5Var2) ? 32 : 16) | (uu5Var.i(wt5Var3) ? 256 : 128) | (uu5Var.g(wt5Var4) ? 2048 : 1024) | (uu5Var.i(gt5Var8) ? 16384 : 8192) | (uu5Var.i(gt5Var9) ? 131072 : 65536);
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 306783379) == 306783378 && (i9 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 306783379) == 306783378 && (i16 & 74899) == 74898) ? false : true)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            final e4a e4aVar2 = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj2) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4a e4aVar3 = (e4a) objT2;
            int i17 = i6 & 7168;
            boolean zG = uu5Var.g(v2Var) | (i17 == 2048);
            Object objT3 = uu5Var.T();
            byte b = 12;
            if (zG || objT3 == obj2) {
                objT3 = z2 ? v2Var : ayc.k0(ql2.n1(v2Var, new fvc(b)));
                uu5Var.t0(objT3);
            }
            final v2 v2Var5 = (v2) objT3;
            ea6 ea6Var = (ea6) uu5Var.k(n86.f);
            final boolean z52 = ea6Var != null;
            final boolean z53 = !v2Var2.isEmpty() || z36;
            int i18 = i6 & 112;
            int i19 = i6 >> 9;
            int i20 = i19 & 896;
            uu5Var.i0(-114758700);
            if (z) {
                r0 = 0;
                uu5Var.i0(17906926);
                uu5Var.r(false);
                if (i == 0) {
                    strE0 = cg5.l(uu5Var, 17943382, R.string.season_specials, uu5Var, false);
                } else {
                    uu5Var.i0(18005444);
                    strE0 = ual.e0(R.string.season_number_label, new Object[]{Integer.valueOf(i)}, uu5Var);
                    uu5Var.r(false);
                }
                str10 = strE0;
            } else {
                uu5Var.i0(17838695);
                String str11 = sudVar.c;
                if (str11 == null) {
                    uu5Var.i0(1386049780);
                    String strT = ez1.T(sudVar.b, uu5Var);
                    z51 = false;
                    uu5Var.r(false);
                    str10 = strT;
                } else {
                    str10 = str11;
                    z51 = false;
                    uu5Var.i0(1386049284);
                    uu5Var.r(false);
                }
                uu5Var.r(z51);
                r0 = z51;
            }
            uu5Var.r(r0);
            final String str12 = str10;
            do7 do7VarA = fo7.a(r0, 3, uu5Var);
            final wch wchVarA0 = h6e.A0(ech.v, !do7VarA.a(), false, null, uu5Var, 6, 12);
            final kpi kpiVarE = jpi.e(r0, 3, uu5Var, r0);
            jpi.a(kpiVarE.a(), do7VarA, "episodes_header", uu5Var, 384);
            int i21 = i7 & 896;
            oj8 oj8VarE = E(do7VarA, v2Var5, tdbVar2, gt5Var9, uu5Var, i21 | ((i16 >> 6) & 7168));
            sr9 sr9VarF = n86.f(1, uu5Var, ttf.d(pr9.q, 1.0f));
            s1b s1bVarM = leg.M(0.0f, 0.0f, 0.0f, 32.0f, 7);
            int i22 = i6 & 3670016;
            int i23 = i12 & 29360128;
            int i24 = i16 & 7168;
            final float f = fD;
            boolean zI = uu5Var.i(sudVar) | uu5Var.g(str12) | (i18 == 32) | uu5Var.h(z52) | uu5Var.h(z53) | uu5Var.i(v2Var2) | (i22 == 1048576) | ((i6 & 57344) == 16384) | ((i13 & 234881024) == 67108864) | uu5Var.d(fD) | ((i15 & 57344) == 16384) | ((i15 & 458752) == 131072) | ((i7 & 458752) == 131072) | ((i6 & 458752) == 131072) | ((i7 & 3670016) == 1048576) | uu5Var.i(v2Var) | (i21 == 256) | ((i7 & 29360128) == 8388608) | ((i7 & 234881024) == 67108864) | ((i7 & 14) == 4) | ((i8 & 7168) == 2048) | ((i8 & 29360128) == 8388608) | ((i10 & 458752) == 131072) | ((i6 & 1879048192) == 536870912) | ((i10 & 29360128) == 8388608) | ((i13 & 57344) == 16384) | ((i13 & 1879048192) == 536870912) | ((i14 & 3670016) == 1048576) | ((i14 & 458752) == 131072) | ((i14 & 29360128) == 8388608) | ((i14 & 112) == 32) | ((i14 & 1879048192) == 536870912) | ((i10 & 3670016) == 1048576) | ((i8 & 896) == 256) | ((i15 & 112) == 32) | ((i15 & 3670016) == 1048576) | ((i16 & 57344) == 16384) | uu5Var.i(oj8VarE) | (i23 == 8388608) | ((i12 & 234881024) == 67108864) | ((i12 & 1879048192) == 536870912) | ((i13 & 14) == 4) | (i24 == 2048) | ((i8 & 14) == 4) | ((i14 & 14) == 4) | ((i7 & 1879048192) == 536870912) | ((i8 & 112) == 32) | ((i16 & 112) == 32) | uu5Var.g(kpiVarE) | uu5Var.g(wchVarA0) | (i17 == 2048);
            int i25 = i16 & 458752;
            boolean zI2 = zI | (i25 == 131072) | uu5Var.i(v2Var5) | ((i7 & 57344) == 16384) | ((i7 & 112) == 32) | ((i15 & 7168) == 2048);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj2) {
                oj8Var = oj8VarE;
                e4aVar = e4aVar3;
                z48 = true;
                z49 = false;
                objT4 = new gt5() { // from class: uxd
                    /* JADX WARN: Code duplicated, block: B:15:0x00a4  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        final boolean z54;
                        mn7 mn7Var = (mn7) obj3;
                        mn7Var.getClass();
                        final sud sudVar3 = sudVar;
                        final String str13 = str12;
                        final boolean z55 = z;
                        final boolean z56 = z52;
                        final boolean z57 = z53;
                        final v2 v2Var6 = v2Var2;
                        final String str14 = str2;
                        final String str15 = str;
                        final wv0 wv0Var2 = wv0Var;
                        final float f2 = f;
                        final et5 et5Var3 = et5Var2;
                        final gt5 gt5Var10 = gt5Var5;
                        final e4a e4aVar4 = e4aVar;
                        mn7.t0(mn7Var, "header", new cz2(727445712, true, new vt5() { // from class: wxd
                            @Override // defpackage.vt5
                            public final Object g(Object obj4, Object obj5, Object obj6) {
                                uu5 uu5Var2 = (uu5) obj5;
                                int iIntValue = ((Integer) obj6).intValue();
                                ((rl7) obj4).getClass();
                                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    boolean z58 = !v2Var6.isEmpty();
                                    Object objT5 = uu5Var2.T();
                                    if (objT5 == a13.a) {
                                        objT5 = new atd(e4aVar4, (byte) 3);
                                        uu5Var2.t0(objT5);
                                    }
                                    syd.t(sudVar3, str13, z55, z56, z57, z58, str14, str15, wv0Var2, f2, et5Var3, gt5Var10, (et5) objT5, uu5Var2, 0);
                                } else {
                                    uu5Var2.b0();
                                }
                                return woi.a;
                            }
                        }), 2);
                        Map map = tdbVar5;
                        int iC = ((l2) map).c();
                        final int i26 = i;
                        if (iC > 1) {
                            mn7.t0(mn7Var, "season_switcher", new cz2(-555368427, true, new cv4((byte) 3, i26, gt5Var, map)), 2);
                        }
                        if (z55) {
                            mn7.t0(mn7Var, "switch_skeleton", new cz2(1205616830, true, new u10((byte) 16, z56)), 2);
                        } else {
                            String str16 = sudVar3.d;
                            tdb tdbVar9 = tdbVar2;
                            if (str16 == null) {
                                z54 = z56;
                            } else {
                                if (str16.length() <= 0) {
                                    str16 = null;
                                }
                                String str17 = str16;
                                if (str17 != null) {
                                    w52 w52Var = new w52((Object) str17, (Object) v2Var, (Object) tdbVar9, z56, (byte) 6);
                                    z54 = z56;
                                    mn7.t0(mn7Var, "overview", new cz2(-1072200267, true, w52Var), 2);
                                } else {
                                    z54 = z56;
                                }
                            }
                            final boolean z58 = z4;
                            final boolean z59 = z5;
                            final Double d2 = d;
                            final boolean z60 = z7;
                            final boolean z61 = z11;
                            final boolean z62 = z21;
                            final boolean z63 = z3;
                            final boolean z64 = z23;
                            final Integer num9 = num8;
                            final boolean z65 = z37;
                            final boolean z66 = z43;
                            final boolean z67 = z42;
                            final boolean z68 = z44;
                            final boolean z69 = z39;
                            final boolean z70 = z46;
                            final boolean z71 = z22;
                            final String str18 = str5;
                            final et5 et5Var4 = et5Var;
                            final ut5 ut5Var2 = ut5Var;
                            final gt5 gt5Var11 = gt5Var8;
                            final oj8 oj8Var2 = oj8Var;
                            final gt5 gt5Var12 = gt5Var2;
                            final boolean z72 = z33;
                            final boolean z73 = z34;
                            final boolean z74 = z35;
                            final wt5 wt5Var5 = wt5Var4;
                            final e4a e4aVar5 = e4aVar2;
                            mn7.t0(mn7Var, "actions", new cz2(1780354197, true, new vt5() { // from class: xxd
                                @Override // defpackage.vt5
                                public final Object g(Object obj4, Object obj5, Object obj6) {
                                    rl7 rl7Var = (rl7) obj4;
                                    uu5 uu5Var2 = (uu5) obj5;
                                    int iIntValue = ((Integer) obj6).intValue();
                                    rl7Var.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= uu5Var2.g(rl7Var) ? 4 : 2;
                                    }
                                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        sr9 sr9VarF2 = syd.F(rl7Var, z54);
                                        Object objT5 = uu5Var2.T();
                                        jy1 jy1Var = a13.a;
                                        if (objT5 == jy1Var) {
                                            objT5 = new atd(e4aVar5, (byte) 2);
                                            uu5Var2.t0(objT5);
                                        }
                                        et5 et5Var5 = (et5) objT5;
                                        gt5 gt5Var13 = gt5Var11;
                                        boolean zG2 = uu5Var2.g(gt5Var13);
                                        Object objT6 = uu5Var2.T();
                                        if (zG2 || objT6 == jy1Var) {
                                            objT6 = new t9c(gt5Var13, (byte) 17);
                                            uu5Var2.t0(objT6);
                                        }
                                        syd.d(sr9VarF2, z58, z59, d2, z60, z61, z62, z63, z64, num9, z65, z66, z67, z68, z69, z70, z71, str18, str15, i26, wv0Var2, et5Var5, et5Var4, ut5Var2, (et5) objT6, (gt5) oj8Var2.t, (ypa) gt5Var12.j(null), z72, z73, z74, wt5Var5, uu5Var2, 0);
                                    } else {
                                        uu5Var2.b0();
                                    }
                                    return woi.a;
                                }
                            }), 2);
                            final String str19 = str4;
                            final boolean z75 = z38;
                            final boolean z76 = z6;
                            final int i27 = i2;
                            final wt5 wt5Var6 = wt5Var2;
                            mn7.t0(mn7Var, "timestamp", new cz2(-53888194, true, new vt5() { // from class: yxd
                                @Override // defpackage.vt5
                                public final Object g(Object obj4, Object obj5, Object obj6) {
                                    rl7 rl7Var = (rl7) obj4;
                                    uu5 uu5Var2 = (uu5) obj5;
                                    int iIntValue = ((Integer) obj6).intValue();
                                    rl7Var.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= uu5Var2.g(rl7Var) ? 4 : 2;
                                    }
                                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        sr9 sr9VarF2 = syd.F(rl7Var, z54);
                                        boolean z77 = z75;
                                        syd.B(sr9VarF2, str19, z77 && z76, i27, z77, str15, i26, str14, str18, wt5Var6, uu5Var2, 0);
                                    } else {
                                        uu5Var2.b0();
                                    }
                                    return woi.a;
                                }
                            }), 2);
                            mn7.t0(mn7Var, "divider", new cz2(1185378397, true, new u10((byte) 17, z54)), 2);
                            boolean z77 = z54;
                            kpi kpiVar = kpiVarE;
                            wch wchVar = wchVarA0;
                            boolean z78 = z2;
                            gt5 gt5Var13 = gt5Var9;
                            mn7.t0(mn7Var, "episodes_header", new cz2(-1870322308, true, new lt2(kpiVar, wchVar, z77, z78, gt5Var13)), 2);
                            lnd lndVar = new lnd((byte) 2);
                            v2 v2Var7 = v2Var5;
                            mn7Var.u0(v2Var7.b(), new sac(lndVar, v2Var7), new sac(v2Var7, (byte) 26), new cz2(2039820996, true, new oyd(v2Var7, z77, oj8Var2, str15, tdbVar9, tdbVar4, tdbVar, gt5Var4, gt5Var13)));
                        }
                        return woi.a;
                    }
                };
                sudVar2 = sudVar;
                v2Var4 = v2Var5;
                z50 = z53;
                f = f;
                uu5Var.t0(objT4);
            } else {
                sudVar2 = sudVar;
                oj8Var = oj8VarE;
                z50 = z53;
                v2Var4 = v2Var5;
                e4aVar = e4aVar3;
                z48 = true;
                z49 = false;
            }
            oj8 oj8Var2 = oj8Var;
            gk7.b(sr9VarF, do7VarA, s1bVarM, null, null, null, false, null, null, (gt5) objT4, uu5Var, 384, 0, 1016);
            if (ea6Var != null) {
                uu5Var.i0(1145137480);
                String str13 = sudVar2.e;
                String str14 = str13 == null ? str3 : str13;
                Object objT5 = uu5Var.T();
                obj = obj2;
                if (objT5 == obj) {
                    objT5 = new atd(e4aVar, (byte) 5);
                    uu5Var.t0(objT5);
                }
                q(ea6Var, do7VarA, f, str12, str14, z50, et5Var2, (et5) objT5, uu5Var, ((i15 << 6) & 3670016) | 12582912);
                uu5Var.v();
            } else {
                obj = r2;
                uu5Var.i0(1145509387);
                uu5Var.v();
            }
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            Object objT6 = uu5Var.T();
            if (objT6 == obj) {
                objT6 = new atd(e4aVar, (byte) 6);
                uu5Var.t0(objT6);
            }
            int i26 = (i6 << 6) & 57344;
            int i27 = r35 << 12;
            int i28 = i6 << 3;
            int i29 = i6 << 9;
            int i30 = i29 & 234881024;
            int i31 = r42 << 6;
            Object obj3 = obj;
            m(zBooleanValue, v2Var2, v2Var3, z36, v2Var, tdbVar, tdbVar2, str2, i, (et5) objT6, gt5Var6, gt5Var7, wt5Var, uu5Var, (r37 & 112) | 805306368 | (r37 & 896) | (r37 & 7168) | i26 | (i27 & 458752) | (i27 & 3670016) | (i28 & 29360128) | i30, ((r28 >> 24) & 126) | (i31 & 896));
            boolean zBooleanValue2 = ((Boolean) e4aVar2.getValue()).booleanValue();
            Object objT7 = uu5Var.T();
            if (objT7 == obj3) {
                objT7 = new atd(e4aVar2, (byte) 7);
                uu5Var.t0(objT7);
            }
            int i32 = (r42 >> 3) & 57344;
            x(zBooleanValue2, sudVar, d, (et5) objT7, gt5Var9, uu5Var, (i28 & 112) | 3072 | ((r35 << 6) & 896) | i32);
            int i33 = i6 >> 15;
            int i34 = i10 << 3;
            u((z42 && z18) ? z48 : z49, str2, i, str6, z19, z20, z21, i4, gt5Var9, uu5Var, (i33 & 112) | i20 | ((i10 << 6) & 7168) | (i34 & 57344) | (i34 & 458752) | (i34 & 3670016) | ((i14 << 15) & 29360128) | ((r42 << 9) & 234881024));
            int i35 = i11 >> 9;
            int i36 = i6 & 896;
            int i37 = i11 >> 3;
            int i38 = i31 & 29360128;
            a((z40 && z26) ? z48 : z49, num6, v2Var, tdbVar6, z27, z28, i4, gt5Var9, uu5Var, (i35 & 112) | i36 | ((i11 << 3) & 7168) | (i37 & 57344) | (i37 & 458752) | ((i14 << 12) & 3670016) | i38);
            int i39 = i6 >> 3;
            int i40 = r37 << 3;
            int i41 = i14 << 9;
            o(z14, v2Var, v2Var4, num2, i3, str, str2, gt5Var2, i, tdbVar7, tdbVar, tdbVar2, tdbVar3, tdbVar4, tdbVar6, debVar, set, tdbVar8, debVar2, z16, num4, d92Var, wv0Var, z38, z37, z41, z40, z45, z24, z47, z33, z34, z35, wt5Var4, gt5Var3, vt5Var, wt5Var3, gt5Var6, gt5Var7, wt5Var, gt5Var8, gt5Var9, uu5Var, (i9 & 14) | (i39 & 112) | ((i9 << 3) & 7168) | ((i9 << 9) & 57344) | (i28 & 458752) | i22 | i23 | i30 | ((r37 << 12) & 1879048192), ((i7 >> 3) & 8190) | ((i11 << 6) & 57344) | ((i10 >> 12) & 458752) | ((i11 << 18) & 3670016) | (i40 & 29360128) | (i40 & 234881024) | ((i9 << 6) & 1879048192), ((i9 >> 24) & 14) | ((i12 >> 12) & 112) | ((r37 >> 18) & 896) | (i41 & 7168) | ((r37 >> 15) & 57344) | ((i14 << 3) & 458752) | (i41 & 3670016) | ((i14 >> 3) & 29360128) | (i10 & 234881024) | ((r28 << 27) & 1879048192), ((i12 >> 24) & 126) | ((r37 << 6) & 896) | i24 | ((r28 << 6) & 57344) | ((r28 >> 6) & 458752) | ((r42 << 12) & 3670016) | ((r28 >> 3) & 29360128) | 100663296 | ((r42 << 27) & 1879048192), (i16 >> 12) & 126);
            h0e h0eVar = (h0e) tdbVar5.get(Integer.valueOf(sudVar.b));
            if (h0eVar == null) {
                r2 = z49;
            } else {
                Integer num9 = h0eVar.h;
                int iIntValue = (num9 != null ? num9.intValue() : h0eVar.c) - h0eVar.b;
                if (iIntValue >= 0) {
                    r2 = iIntValue;
                } else {
                    r2 = z49;
                }
            }
            int i42 = r15 >> 15;
            D(z8, z10, r2, z13, sudVar, (gt5) oj8Var2.t, uu5Var, ((r15 >> 12) & 14) | (i42 & 112) | ((r15 >> 18) & 7168) | ((i6 << 12) & 57344));
            int i43 = ((i13 >> 24) & 14) | (i11 & 112) | ((i8 >> 9) & 896) | (i42 & 7168);
            int i44 = i9 >> 3;
            z(wv0Var, z25, z9, z12, tx4Var, gt5Var9, uu5Var, i43 | (i44 & 57344) | i25);
            c(z15, num3, z17, num5, v2Var, nk8Var, (gt5) oj8Var2.t, uu5Var, ((i9 >> 9) & 126) | ((i9 >> 21) & 896) | ((i10 << 9) & 7168) | i26 | (i44 & 458752));
            int i45 = i11 >> 21;
            int i46 = (i12 >> 9) & 112;
            int i47 = (i45 & 14) | i46 | (i45 & 896);
            int i48 = i12 << 3;
            int i49 = (i12 << 18) & 3670016;
            int i50 = i47 | (i48 & 7168) | (i48 & 57344) | ((i12 << 12) & 458752) | i49 | (i37 & 29360128) | ((i6 << 18) & 234881024) | (i29 & 1879048192);
            int i51 = i6 >> 18;
            h(z29, num7, z30, str8, str9, str7, z31, yd9Var, v2Var, str2, i, str3, num, str, gt5Var9, uu5Var, i50, (i33 & 14) | (i51 & 112) | (i51 & 896) | (i39 & 7168) | i32);
            g(z32, num7, v2Var, str2, i, yd9Var, z31, gt5Var9, uu5Var, ((i12 >> 18) & 14) | i46 | i36 | (i19 & 7168) | (i39 & 57344) | (i35 & 458752) | i49 | i38);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.g(new ut5(z, v2Var, z2, str, i, str2, str3, num, z3, d, tdbVar, tdbVar2, tdbVar3, tdbVar4, tdbVar5, gt5Var, z4, z5, z6, str4, i2, str5, z7, z8, z9, z10, z11, z12, z13, z14, i3, num2, z15, num3, tx4Var, nk8Var, z16, num4, z17, num5, str6, z18, z19, z20, z21, z22, z23, z24, debVar, set, z25, tdbVar6, z26, num6, z27, z28, z29, yd9Var, z30, z31, str7, str8, str9, num7, d92Var, z32, gt5Var2, z33, z34, z35, v2Var2, v2Var3, z36, num8, tdbVar7, tdbVar8, debVar2, wv0Var, z37, z38, z39, i4, z40, z41, z42, z43, z44, z45, z46, z47, et5Var, gt5Var3, gt5Var4, et5Var2, gt5Var5, ut5Var, vt5Var, gt5Var6, gt5Var7, wt5Var, wt5Var2, wt5Var3, wt5Var4, gt5Var8, gt5Var9, i5) { // from class: vxd
                public final /* synthetic */ Integer A;
                public final /* synthetic */ boolean A0;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ String B0;
                public final /* synthetic */ Double C;
                public final /* synthetic */ String C0;
                public final /* synthetic */ tdb D;
                public final /* synthetic */ String D0;
                public final /* synthetic */ tdb E;
                public final /* synthetic */ Integer E0;
                public final /* synthetic */ tdb F;
                public final /* synthetic */ d92 F0;
                public final /* synthetic */ tdb G;
                public final /* synthetic */ boolean G0;
                public final /* synthetic */ tdb H;
                public final /* synthetic */ gt5 H0;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ boolean I0;
                public final /* synthetic */ boolean J;
                public final /* synthetic */ boolean J0;
                public final /* synthetic */ boolean K;
                public final /* synthetic */ boolean K0;
                public final /* synthetic */ boolean L;
                public final /* synthetic */ v2 L0;
                public final /* synthetic */ String M;
                public final /* synthetic */ v2 M0;
                public final /* synthetic */ int N;
                public final /* synthetic */ boolean N0;
                public final /* synthetic */ String O;
                public final /* synthetic */ Integer O0;
                public final /* synthetic */ boolean P;
                public final /* synthetic */ tdb P0;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ tdb Q0;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ deb R0;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ wv0 S0;
                public final /* synthetic */ boolean T;
                public final /* synthetic */ boolean T0;
                public final /* synthetic */ boolean U;
                public final /* synthetic */ boolean U0;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean V0;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ int W0;
                public final /* synthetic */ int X;
                public final /* synthetic */ boolean X0;
                public final /* synthetic */ Integer Y;
                public final /* synthetic */ boolean Y0;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ boolean Z0;
                public final /* synthetic */ Integer a0;
                public final /* synthetic */ boolean a1;
                public final /* synthetic */ tx4 b0;
                public final /* synthetic */ boolean b1;
                public final /* synthetic */ nk8 c0;
                public final /* synthetic */ boolean c1;
                public final /* synthetic */ boolean d0;
                public final /* synthetic */ boolean d1;
                public final /* synthetic */ Integer e0;
                public final /* synthetic */ boolean e1;
                public final /* synthetic */ boolean f0;
                public final /* synthetic */ et5 f1;
                public final /* synthetic */ Integer g0;
                public final /* synthetic */ gt5 g1;
                public final /* synthetic */ String h0;
                public final /* synthetic */ gt5 h1;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ et5 i1;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ gt5 j1;
                public final /* synthetic */ boolean k0;
                public final /* synthetic */ ut5 k1;
                public final /* synthetic */ boolean l0;
                public final /* synthetic */ vt5 l1;
                public final /* synthetic */ boolean m0;
                public final /* synthetic */ gt5 m1;
                public final /* synthetic */ boolean n0;
                public final /* synthetic */ gt5 n1;
                public final /* synthetic */ boolean o0;
                public final /* synthetic */ wt5 o1;
                public final /* synthetic */ deb p0;
                public final /* synthetic */ wt5 p1;
                public final /* synthetic */ Set q0;
                public final /* synthetic */ wt5 q1;
                public final /* synthetic */ boolean r0;
                public final /* synthetic */ wt5 r1;
                public final /* synthetic */ tdb s0;
                public final /* synthetic */ gt5 s1;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean t0;
                public final /* synthetic */ gt5 t1;
                public final /* synthetic */ v2 u;
                public final /* synthetic */ Integer u0;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean v0;
                public final /* synthetic */ String w;
                public final /* synthetic */ boolean w0;
                public final /* synthetic */ int x;
                public final /* synthetic */ boolean x0;
                public final /* synthetic */ String y;
                public final /* synthetic */ yd9 y0;
                public final /* synthetic */ String z;
                public final /* synthetic */ boolean z0;

                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iK = nal.K(1);
                    syd.j(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, this.O0, this.P0, this.Q0, this.R0, this.S0, this.T0, this.U0, this.V0, this.W0, this.X0, this.Y0, this.Z0, this.a1, this.b1, this.c1, this.d1, this.e1, this.f1, this.g1, this.h1, this.i1, this.j1, this.k1, this.l1, this.m1, this.n1, this.o1, this.p1, this.q1, this.r1, this.s1, this.t1, (uu5) obj4, iK);
                    return woi.a;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r19v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6, types: [ml4] */
    public static final void k(final et5 et5Var, final gt5 gt5Var, final ut5 ut5Var, final vt5 vt5Var, final gt5 gt5Var2, gt5 gt5Var3, final wt5 wt5Var, final wt5 wt5Var2, final wt5 wt5Var3, final wzd wzdVar, uu5 uu5Var, int i) {
        Object iw1Var;
        int i2;
        ja3 ja3Var;
        uu5 uu5Var2;
        int i3;
        Object objG;
        int i4;
        jy1 jy1Var;
        fj3 fj3Var;
        xt5 xt5Var;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-1966990254);
        int i5 = i | (uu5Var3.i(et5Var) ? 4 : 2) | (uu5Var3.i(gt5Var) ? 32 : 16) | (uu5Var3.i(ut5Var) ? 256 : 128) | (uu5Var3.i(vt5Var) ? 2048 : 1024) | (uu5Var3.i(gt5Var2) ? 16384 : 8192) | (uu5Var3.i(gt5Var3) ? 131072 : 65536) | (uu5Var3.i(wt5Var) ? 1048576 : 524288) | (uu5Var3.i(wt5Var2) ? 8388608 : 4194304) | (uu5Var3.i(wt5Var3) ? 67108864 : 33554432) | (uu5Var3.i(wzdVar) ? 536870912 : 268435456);
        if (uu5Var3.Y(i5 & 1, (306783379 & i5) != 306783378)) {
            uu5Var3.d0();
            if ((i & 1) != 0 && !uu5Var3.D()) {
                uu5Var3.b0();
            }
            uu5Var3.s();
            wzi wziVarA = zl9.a(uu5Var3);
            zk4 zk4Var = zl9.a;
            final fj3 fj3Var2 = (fj3) d26.R(r1d.a(fj3.class), wziVarA, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA), uu5Var3);
            wzi wziVarA2 = zl9.a(uu5Var3);
            qnc qncVar = (qnc) d26.R(r1d.a(qnc.class), wziVarA2, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA2), uu5Var3);
            Object objT = uu5Var3.T();
            jy1 jy1Var2 = a13.a;
            if (objT == jy1Var2) {
                objT = tl8.B(null);
                uu5Var3.t0(objT);
            }
            final e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var3.T();
            if (objT2 == jy1Var2) {
                objT2 = tl8.B(null);
                uu5Var3.t0(objT2);
            }
            final e4a e4aVar2 = (e4a) objT2;
            final e4a e4aVarB = zsk.B(wzdVar.A, uu5Var3);
            Object objT3 = uu5Var3.T();
            if (objT3 == jy1Var2) {
                objT3 = gzf.a(new atd(e4aVarB, (byte) 8));
                uu5Var3.t0(objT3);
            }
            lch.b(ech.v, (Set) ((d5g) objT3).getValue(), uu5Var3, 6);
            l6g l6gVar = st.b;
            Context context = (Context) uu5Var3.k(l6gVar);
            Boolean boolValueOf = Boolean.valueOf(((tyd) e4aVarB.getValue()).a);
            boolean zG = uu5Var3.g(e4aVarB) | uu5Var3.i(context) | uu5Var3.i(wzdVar);
            Object objT4 = uu5Var3.T();
            if (zG || objT4 == jy1Var2) {
                i2 = 6;
                ja3Var = null;
                uu5Var2 = uu5Var;
                iw1Var = new iw1(context, wzdVar, e4aVarB, ja3Var, (byte) 29);
                uu5Var2.t0(iw1Var);
            } else {
                uu5Var2 = uu5Var3;
                iw1Var = objT4;
                i2 = 6;
                ja3Var = null;
            }
            jn4.h((ut5) iw1Var, uu5Var2, boolValueOf);
            Object objT5 = uu5Var2.T();
            if (objT5 == jy1Var2) {
                objT5 = cg5.f(uu5Var2);
            }
            cyf cyfVar = (cyf) objT5;
            final Context context2 = (Context) uu5Var2.k(l6gVar);
            final ut5 ut5VarJ0 = h7e.j0(uu5Var2);
            wh9 wh9Var = wh9.u;
            Integer num = ((tyd) e4aVarB.getValue()).k0;
            String str = ((tyd) e4aVarB.getValue()).b;
            ?? r13 = str.length() > 0 ? str : ja3Var;
            ?? r3 = ja3Var;
            uu5 uu5Var4 = uu5Var2;
            final String strR = e77.R(wh9Var, num, null, r13, uu5Var4, 390);
            final e4a e4aVarB2 = zsk.B(wzdVar.f.g, uu5Var4);
            ns7 ns7Var = (ns7) uu5Var4.k(ua8.a);
            boolean zI = uu5Var4.i(wzdVar) | uu5Var4.i(ns7Var);
            Object objT6 = uu5Var4.T();
            if (zI || objT6 == jy1Var2) {
                objT6 = new hyd((Object) ns7Var, (Object) wzdVar, (byte) 0);
                uu5Var4.t0(objT6);
            }
            jn4.c(ns7Var, (gt5) objT6, uu5Var4);
            zk4 zk4Var2 = sl8.a;
            long j = ((pl8) uu5Var4.k(zk4Var2)).a.a;
            boolean zG2 = uu5Var4.g(((tyd) e4aVarB.getValue()).i) | uu5Var4.f(j);
            Object objT7 = uu5Var4.T();
            if (zG2 || objT7 == jy1Var2) {
                i3 = 0;
                objG = nn2.g(((tyd) e4aVarB.getValue()).i, j, 0);
                uu5Var4.t0(objG);
            } else {
                objG = objT7;
                i3 = 0;
            }
            zz zzVarA = lsf.a(((wl2) ((k3b) objG).q).a, ayc.o0(500, i3, r3, i2), "gradientTop", uu5Var4, 432, 8);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, i3);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarD);
            u03.d.getClass();
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(ci7.l0);
            } else {
                uu5Var4.w0();
            }
            tl8.P(akd.y, uu5Var4, wa9VarC);
            tl8.P(akd.x, uu5Var4, scbVarM);
            tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
            tl8.K(uu5Var4);
            tl8.P(akd.w, uu5Var4, sr9VarF0);
            yn1 yn1Var = yn1.a;
            tn1.a(0, uu5Var4, v76.v(n86.f(0, uu5Var4, yn1Var.b(pr9Var)), eze.a(((pl8) uu5Var4.k(zk4Var2)).a.p, new wa(zzVarA, (byte) 2), uu5Var4, 0), null, 6));
            uu5Var3 = uu5Var;
            v76.d(Boolean.valueOf(((tyd) e4aVarB.getValue()).d), null, ayc.o0(300, 0, null, 6), "seasonLoading", ul8.N(1857288983, new vt5() { // from class: lyd
                /* JADX WARN: Code duplicated, block: B:65:0x031e  */
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    boolean z;
                    boolean z2;
                    boolean z3;
                    v2 v2Var;
                    boolean z4;
                    Object ks5Var;
                    int i6;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    uu5 uu5Var5 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var5.h(zBooleanValue) ? 4 : 2;
                    }
                    if (!uu5Var5.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        uu5Var5.b0();
                    } else if (zBooleanValue) {
                        uu5Var5.i0(-1851680563);
                        syd.l(0, uu5Var5);
                        uu5Var5.r(false);
                    } else {
                        e4a e4aVar3 = e4aVarB;
                        yd9 yd9Var = ((tyd) e4aVar3.getValue()).f;
                        wzd wzdVar2 = wzdVar;
                        et5 et5Var2 = et5Var;
                        jy1 jy1Var3 = a13.a;
                        if (yd9Var != null) {
                            uu5Var5.i0(-1851678350);
                            yd9 yd9Var2 = ((tyd) e4aVar3.getValue()).f;
                            boolean zI2 = uu5Var5.i(wzdVar2);
                            Object objT8 = uu5Var5.T();
                            if (zI2 || objT8 == jy1Var3) {
                                objT8 = new ok5(wzdVar2, (byte) 28);
                                uu5Var5.t0(objT8);
                            }
                            dr4.c(yd9Var2, (et5) objT8, null, et5Var2, true, null, null, uu5Var5, 196608, 212);
                            uu5Var5.r(false);
                        } else {
                            tyd tydVar = (tyd) e4aVar3.getValue();
                            if (tydVar.d || tydVar.f != null || tydVar.g == null) {
                                uu5Var5.i0(-1553227573);
                                uu5Var5.r(false);
                            } else {
                                uu5Var5.i0(-1851655307);
                                sud sudVar = ((tyd) e4aVar3.getValue()).g;
                                sudVar.getClass();
                                boolean z5 = ((tyd) e4aVar3.getValue()).e;
                                v2 v2Var2 = ((tyd) e4aVar3.getValue()).h;
                                boolean z6 = ((tyd) e4aVar3.getValue()).L0;
                                String str2 = ((tyd) e4aVar3.getValue()).b;
                                int i7 = ((tyd) e4aVar3.getValue()).c;
                                String str3 = ((tyd) e4aVar3.getValue()).j;
                                String str4 = ((tyd) e4aVar3.getValue()).n;
                                Integer num2 = ((tyd) e4aVar3.getValue()).k0;
                                boolean z7 = ((tyd) e4aVar3.getValue()).O0;
                                Double d = ((tyd) e4aVar3.getValue()).r;
                                tdb tdbVar = ((tyd) e4aVar3.getValue()).s;
                                tdb tdbVar2 = ((tyd) e4aVar3.getValue()).w;
                                tdb tdbVar3 = ((tyd) e4aVar3.getValue()).x;
                                tdb tdbVar4 = ((tyd) e4aVar3.getValue()).y;
                                tdb tdbVar5 = ((tyd) e4aVar3.getValue()).z;
                                boolean zI3 = uu5Var5.i(wzdVar2);
                                Object objT9 = uu5Var5.T();
                                if (zI3 || objT9 == jy1Var3) {
                                    objT9 = new rxd(wzdVar2, (byte) 0);
                                    uu5Var5.t0(objT9);
                                }
                                gt5 gt5Var4 = (gt5) objT9;
                                tyd tydVar2 = (tyd) e4aVar3.getValue();
                                int i8 = tydVar2.v;
                                boolean z8 = i8 > 0 && tydVar2.u >= i8;
                                tyd tydVar3 = (tyd) e4aVar3.getValue();
                                boolean z9 = z8;
                                int i9 = tydVar3.u;
                                boolean z10 = i9 > 0 && ((i6 = tydVar3.v) <= 0 || i9 < i6);
                                boolean z11 = ((tyd) e4aVar3.getValue()).u > 0;
                                String str5 = ((tyd) e4aVar3.getValue()).A;
                                int i10 = ((tyd) e4aVar3.getValue()).B;
                                String str6 = ((tyd) e4aVar3.getValue()).C;
                                boolean z12 = ((tyd) e4aVar3.getValue()).S;
                                boolean z13 = ((tyd) e4aVar3.getValue()).I;
                                boolean z14 = ((tyd) e4aVar3.getValue()).J;
                                boolean z15 = ((tyd) e4aVar3.getValue()).K;
                                boolean z16 = ((tyd) e4aVar3.getValue()).L;
                                boolean z17 = ((tyd) e4aVar3.getValue()).M;
                                boolean z18 = ((tyd) e4aVar3.getValue()).T;
                                boolean z19 = ((tyd) e4aVar3.getValue()).D;
                                int i11 = ((tyd) e4aVar3.getValue()).E;
                                Integer num3 = ((tyd) e4aVar3.getValue()).F;
                                boolean z20 = ((tyd) e4aVar3.getValue()).O;
                                Integer num4 = ((tyd) e4aVar3.getValue()).P;
                                tx4 tx4Var = ((tyd) e4aVar3.getValue()).Q;
                                nk8 nk8Var = ((tyd) e4aVar3.getValue()).R;
                                boolean z21 = ((tyd) e4aVar3.getValue()).U;
                                Integer num5 = ((tyd) e4aVar3.getValue()).V;
                                boolean z22 = ((tyd) e4aVar3.getValue()).W;
                                Integer num6 = ((tyd) e4aVar3.getValue()).X;
                                String str7 = ((tyd) e4aVar3.getValue()).Y;
                                boolean z23 = ((tyd) e4aVar3.getValue()).Z;
                                boolean z24 = ((tyd) e4aVar3.getValue()).a0;
                                boolean z25 = ((tyd) e4aVar3.getValue()).b0;
                                String str8 = ((tyd) e4aVar3.getValue()).Y;
                                boolean z26 = !(str8 == null || xcg.X0(str8));
                                boolean z27 = ((tyd) e4aVar3.getValue()).A0;
                                String str9 = ((tyd) e4aVar3.getValue()).C;
                                boolean z28 = z10;
                                fu5 fu5Var = null;
                                if (z27) {
                                    if ((str9 != null ? edg.I0(10, str9) : null) != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                boolean z29 = ((tyd) e4aVar3.getValue()).C0;
                                boolean z30 = ((tyd) e4aVar3.getValue()).B0;
                                deb debVar = ((tyd) e4aVar3.getValue()).D0;
                                boolean zG3 = uu5Var5.g(((tyd) e4aVar3.getValue()).h);
                                Object objT10 = uu5Var5.T();
                                if (zG3 || objT10 == jy1Var3) {
                                    v2 v2Var3 = ((tyd) e4aVar3.getValue()).h;
                                    v2Var3.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator<E> it = v2Var3.iterator();
                                    while (true) {
                                        z2 = z29;
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        boolean z31 = z5;
                                        String str10 = ((nx4) next).f;
                                        v2 v2Var4 = v2Var2;
                                        if ((str10 != null ? edg.I0(10, str10) : null) != null) {
                                            arrayList.add(next);
                                        }
                                        z29 = z2;
                                        z5 = z31;
                                        v2Var2 = v2Var4;
                                    }
                                    z3 = z5;
                                    v2Var = v2Var2;
                                    HashSet hashSet = new HashSet();
                                    int size = arrayList.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Object obj4 = arrayList.get(i12);
                                        i12++;
                                        hashSet.add(Integer.valueOf(((nx4) obj4).a));
                                        arrayList = arrayList;
                                    }
                                    uu5Var5.t0(hashSet);
                                    objT10 = hashSet;
                                } else {
                                    z2 = z29;
                                    z3 = z5;
                                    v2Var = v2Var2;
                                }
                                Set set = (Set) objT10;
                                boolean z32 = ((tyd) e4aVar3.getValue()).E0 != null;
                                tdb tdbVar6 = ((tyd) e4aVar3.getValue()).c0;
                                boolean z33 = ((tyd) e4aVar3.getValue()).d0;
                                Integer num7 = ((tyd) e4aVar3.getValue()).e0;
                                boolean z34 = ((tyd) e4aVar3.getValue()).f0;
                                boolean z35 = ((tyd) e4aVar3.getValue()).g0;
                                e4a e4aVar4 = e4aVarB2;
                                boolean z36 = ((v82) e4aVar4.getValue()).d;
                                yd9 yd9Var3 = ((v82) e4aVar4.getValue()).m;
                                boolean z37 = ((v82) e4aVar4.getValue()).e;
                                boolean z38 = ((v82) e4aVar4.getValue()).g;
                                String str11 = ((v82) e4aVar4.getValue()).h;
                                String str12 = ((v82) e4aVar4.getValue()).j;
                                String str13 = ((v82) e4aVar4.getValue()).k;
                                u82 u82Var = ((v82) e4aVar4.getValue()).c;
                                s82 s82Var = u82Var instanceof s82 ? (s82) u82Var : null;
                                Integer numValueOf = s82Var != null ? Integer.valueOf(s82Var.h) : null;
                                d92 d92VarB = ((v82) e4aVar4.getValue()).b(((tyd) e4aVar3.getValue()).b);
                                boolean z39 = ((v82) e4aVar4.getValue()).f;
                                tyd tydVar4 = (tyd) e4aVar3.getValue();
                                boolean zG4 = uu5Var5.g(tydVar4);
                                Object objT11 = uu5Var5.T();
                                if (zG4 || objT11 == jy1Var3) {
                                    objT11 = new wfb(1, tydVar4, wpa.class, "openInTarget", "openInTarget(Lcom/cinopsys/movieshows/ui/screens/detail/season/SeasonDetailUiState;Ljava/lang/Integer;)Lcom/cinopsys/movieshows/ui/components/OpenInTarget;", 1, (byte) 19);
                                    uu5Var5.t0(objT11);
                                }
                                gt5 gt5Var5 = (gt5) ((fu5) objT11);
                                boolean z40 = ((tyd) e4aVar3.getValue()).l0;
                                boolean z41 = ((tyd) e4aVar3.getValue()).m0;
                                boolean z42 = ((tyd) e4aVar3.getValue()).n0;
                                v2 v2Var5 = ((tyd) e4aVar3.getValue()).o0;
                                v2 v2Var6 = ((tyd) e4aVar3.getValue()).p0;
                                boolean z43 = ((tyd) e4aVar3.getValue()).q0;
                                Integer num8 = ((tyd) e4aVar3.getValue()).M0;
                                tdb tdbVar7 = ((tyd) e4aVar3.getValue()).N0;
                                tdb tdbVar8 = ((tyd) e4aVar3.getValue()).r0;
                                deb debVar2 = ((tyd) e4aVar3.getValue()).s0;
                                wv0 wv0Var = ((tyd) e4aVar3.getValue()).t0;
                                boolean z44 = ((tyd) e4aVar3.getValue()).u0;
                                boolean z45 = ((tyd) e4aVar3.getValue()).v0;
                                boolean z46 = ((tyd) e4aVar3.getValue()).I0;
                                int i13 = ((tyd) e4aVar3.getValue()).w0;
                                boolean z47 = ((tyd) e4aVar3.getValue()).x0;
                                boolean z48 = ((tyd) e4aVar3.getValue()).y0;
                                boolean z49 = ((tyd) e4aVar3.getValue()).z0;
                                boolean z50 = ((tyd) e4aVar3.getValue()).F0;
                                boolean z51 = ((tyd) e4aVar3.getValue()).G0;
                                boolean z52 = ((tyd) e4aVar3.getValue()).H0;
                                boolean z53 = ((tyd) e4aVar3.getValue()).J0;
                                boolean z54 = ((tyd) e4aVar3.getValue()).K0;
                                boolean zG5 = uu5Var5.g(e4aVar3) | uu5Var5.g(yn1.a);
                                fj3 fj3Var3 = fj3Var2;
                                boolean zI4 = zG5 | uu5Var5.i(fj3Var3);
                                Object objT12 = uu5Var5.T();
                                if (zI4 || objT12 == jy1Var3) {
                                    objT12 = new l08(fj3Var3, e4aVar3, (byte) 5);
                                    uu5Var5.t0(objT12);
                                }
                                et5 et5Var3 = (et5) objT12;
                                boolean zI5 = uu5Var5.i(fj3Var3) | uu5Var5.g(e4aVar3);
                                Object objT13 = uu5Var5.T();
                                if (zI5 || objT13 == jy1Var3) {
                                    objT13 = new xva(fj3Var3, e4aVar3, (byte) 29);
                                    uu5Var5.t0(objT13);
                                }
                                gt5 gt5Var6 = (gt5) objT13;
                                boolean zG6 = uu5Var5.g(e4aVar3);
                                Object objT14 = uu5Var5.T();
                                if (zG6 || objT14 == jy1Var3) {
                                    objT14 = new j15(e4aVar3, e4aVar, (byte) 15);
                                    uu5Var5.t0(objT14);
                                }
                                gt5 gt5Var7 = (gt5) objT14;
                                Context context3 = context2;
                                boolean zI6 = uu5Var5.i(context3) | uu5Var5.g(e4aVar3);
                                ut5 ut5Var2 = ut5Var;
                                boolean zG7 = zI6 | uu5Var5.g(ut5Var2);
                                Object objT15 = uu5Var5.T();
                                if (zG7 || objT15 == jy1Var3) {
                                    objT15 = new sxd(context3, e4aVar3, ut5Var2, (byte) 0);
                                    uu5Var5.t0(objT15);
                                }
                                ut5 ut5Var3 = (ut5) objT15;
                                boolean zI7 = uu5Var5.i(context3) | uu5Var5.g(e4aVar3);
                                vt5 vt5Var2 = vt5Var;
                                boolean zG8 = zI7 | uu5Var5.g(vt5Var2);
                                Object objT16 = uu5Var5.T();
                                if (zG8 || objT16 == jy1Var3) {
                                    objT16 = new txd(context3, e4aVar3, vt5Var2, (byte) 0);
                                    uu5Var5.t0(objT16);
                                }
                                vt5 vt5Var3 = (vt5) objT16;
                                Object objT17 = uu5Var5.T();
                                if (objT17 == jy1Var3) {
                                    objT17 = new ixa(e4aVar2, (byte) 19);
                                    uu5Var5.t0(objT17);
                                }
                                gt5 gt5Var8 = (gt5) objT17;
                                if (((tyd) e4aVar3.getValue()).n0) {
                                    uu5Var5.i0(-1554237615);
                                    boolean zI8 = uu5Var5.i(wzdVar2);
                                    Object objT18 = uu5Var5.T();
                                    if (zI8 || objT18 == jy1Var3) {
                                        ks5Var = new ks5(4, wzdVar2, wzd.class, "resolvePlexSlug", "resolvePlexSlug(Ljava/lang/String;Ljava/lang/Integer;Lcom/cinopsys/movieshows/data/repository/PlexMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 5);
                                        uu5Var5.t0(ks5Var);
                                    } else {
                                        ks5Var = objT18;
                                    }
                                    fu5Var = (fu5) ks5Var;
                                    z4 = false;
                                } else {
                                    str4 = str4;
                                    num2 = num2;
                                    z4 = false;
                                    uu5Var5.i0(-1554206554);
                                }
                                uu5Var5.r(z4);
                                wt5 wt5Var4 = (wt5) fu5Var;
                                boolean zG9 = uu5Var5.g(e4aVar3);
                                String str14 = strR;
                                boolean zG10 = zG9 | uu5Var5.g(str14);
                                ut5 ut5Var4 = ut5VarJ0;
                                boolean zG11 = zG10 | uu5Var5.g(ut5Var4);
                                Object objT19 = uu5Var5.T();
                                if (zG11 || objT19 == jy1Var3) {
                                    objT19 = new qxb(str14, e4aVar3, ut5Var4, (byte) 12);
                                    uu5Var5.t0(objT19);
                                }
                                gt5 gt5Var9 = (gt5) objT19;
                                boolean zI9 = uu5Var5.i(wzdVar2);
                                Object objT20 = uu5Var5.T();
                                if (zI9 || objT20 == jy1Var3) {
                                    wfb wfbVar = new wfb(1, wzdVar2, wzd.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/season/SeasonDetailAction;)V", 0, (byte) 18);
                                    uu5Var5.t0(wfbVar);
                                    objT20 = wfbVar;
                                }
                                syd.j(sudVar, z3, v2Var, z6, str2, i7, str3, str4, num2, z7, d, tdbVar, tdbVar2, tdbVar3, tdbVar4, tdbVar5, gt5Var4, z9, z28, z11, str5, i10, str6, z12, z13, z14, z15, z16, z17, z18, z19, i11, num3, z20, num4, tx4Var, nk8Var, z21, num5, z22, num6, str7, z23, z24, z25, z26, z, z2, z30, debVar, set, z32, tdbVar6, z33, num7, z34, z35, z36, yd9Var3, z37, z38, str11, str12, str13, numValueOf, d92VarB, z39, gt5Var5, z40, z41, z42, v2Var5, v2Var6, z43, num8, tdbVar7, tdbVar8, debVar2, wv0Var, z44, z45, z46, i13, z47, z48, z49, z50, z51, z52, z53, z54, et5Var3, gt5Var6, gt5Var7, et5Var2, gt5Var, ut5Var3, vt5Var3, gt5Var2, gt5Var8, wt5Var, wt5Var2, wt5Var3, wt5Var4, gt5Var9, (gt5) ((fu5) objT20), uu5Var5, 0);
                                uu5Var5.r(false);
                            }
                        }
                    }
                    return woi.a;
                }
            }, uu5Var3), uu5Var3, 27648, 2);
            ick.b(cyfVar, leg.J0(yn1Var.a(pr9Var, xe8.B), 0.0f, 0.0f, 0.0f, 16.0f, 7), uu5Var3, 6, 0);
            uu5Var3.r(true);
            pgb pgbVar = (pgb) e4aVar2.getValue();
            if (pgbVar == null) {
                uu5Var3.i0(1946213404);
                uu5Var3.r(false);
                fj3Var = fj3Var2;
                i4 = i5;
                jy1Var = jy1Var2;
            } else {
                uu5Var3.i0(1946213405);
                Object objT8 = uu5Var3.T();
                if (objT8 == jy1Var2) {
                    objT8 = new atd(e4aVar2, (byte) 9);
                    uu5Var3.t0(objT8);
                }
                i4 = i5;
                jy1Var = jy1Var2;
                q7b.f(pgbVar, (et5) objT8, fj3Var2, gt5Var3, null, uu5Var3, ((i4 >> 6) & 7168) | 48);
                fj3Var = fj3Var2;
                uu5Var3.r(false);
            }
            tl8.b(fj3Var, uu5Var3, 0);
            snc sncVar = (snc) e4aVar.getValue();
            if (sncVar == null) {
                uu5Var3.i0(1946593991);
                uu5Var3.r(false);
            } else {
                String str2 = sncVar.a;
                uu5Var3.i0(1946593992);
                Object objT9 = uu5Var3.T();
                if (objT9 == jy1Var) {
                    objT9 = new atd(e4aVar, (byte) 4);
                    uu5Var3.t0(objT9);
                }
                et5 et5Var2 = (et5) objT9;
                Integer num2 = sncVar.u;
                int iIntValue = num2 != null ? num2.intValue() : 0;
                Integer num3 = sncVar.v;
                int iIntValue2 = num3 != null ? num3.intValue() : 0;
                String strC = sncVar.c;
                String str3 = sncVar.w;
                String str4 = str3 == null ? str2 : str3;
                String str5 = sncVar.y;
                String str6 = str5 == null ? strC : str5;
                Integer num4 = sncVar.x;
                String str7 = sncVar.k;
                String str8 = sncVar.j;
                Double d = sncVar.f;
                Integer num5 = sncVar.e;
                str2.getClass();
                str4.getClass();
                str6.getClass();
                if (strC == null) {
                    strC = bjb.C(iIntValue2, "Episode ");
                }
                nj3 nj3Var = new nj3(r48.v, str2, strC, str6, str7, str8, d, null, null, num4, null, null, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str4, num4, str6, num5, 3456);
                boolean zI2 = uu5Var3.i(context2) | uu5Var3.g(e4aVarB) | ((i4 & 7168) == 2048);
                Object objT10 = uu5Var3.T();
                if (zI2 || objT10 == jy1Var) {
                    objT10 = new txd(context2, e4aVarB, vt5Var, (byte) 1);
                    uu5Var3.t0(objT10);
                }
                vt5 vt5Var2 = (vt5) objT10;
                if (wt5Var3 == null) {
                    uu5Var3.i0(-1886649714);
                    uu5Var3.r(false);
                    xt5Var = null;
                } else {
                    uu5Var3.i0(-1886649713);
                    boolean zG3 = uu5Var3.g(wt5Var3);
                    Object objT11 = uu5Var3.T();
                    if (zG3 || objT11 == jy1Var) {
                        objT11 = new xt5() { // from class: ayd
                            @Override // defpackage.xt5
                            public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                                String str9 = (String) obj;
                                String str10 = (String) obj3;
                                Integer num6 = (Integer) obj4;
                                num6.getClass();
                                Integer num7 = (Integer) obj5;
                                num7.getClass();
                                str9.getClass();
                                ((String) obj2).getClass();
                                str10.getClass();
                                wt5Var3.n(str9, str10, num6, num7);
                                return woi.a;
                            }
                        };
                        uu5Var3.t0(objT11);
                    }
                    uu5Var3.r(false);
                    xt5Var = (xt5) objT11;
                }
                roc.a(sncVar, qncVar, et5Var2, null, null, null, fj3Var, nj3Var, null, null, vt5Var2, xt5Var, null, uu5Var, 384, 0, 4920);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new eyd(et5Var, gt5Var, ut5Var, vt5Var, gt5Var2, gt5Var3, wt5Var, wt5Var2, wt5Var3, wzdVar, i);
        }
    }

    public static final void l(int i, uu5 uu5Var) {
        uu5Var.k0(872091759);
        if (uu5Var.Y(i & 1, i != 0)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 12.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarG0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            tn1.a(0, uu5Var, ere.g(uu5Var, dtk.g(ttf.p(pr9Var, 40.0f), khd.a)));
            fk2.s(6.0f, ttf.h(ttf.t(pr9Var, 160.0f), 24.0f), uu5Var, uu5Var, 0);
            uu5Var.r(true);
            sr9 sr9VarG1 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 4.0f);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG1);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            uu5Var.i0(1403166290);
            for (int i2 = 0; i2 < 4; i2++) {
                tn1.a(0, uu5Var, ere.g(uu5Var, dtk.g(ttf.h(ttf.t(pr9Var, 72.0f), 34.0f), khd.a(50))));
            }
            uu5Var.r(false);
            uu5Var.r(true);
            ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
            f(0, 1, uu5Var, null);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 1);
        }
    }

    public static final void m(final boolean z, final v2 v2Var, final v2 v2Var2, final boolean z2, final v2 v2Var3, final tdb tdbVar, final tdb tdbVar2, final String str, final int i, final et5 et5Var, final gt5 gt5Var, final gt5 gt5Var2, final wt5 wt5Var, uu5 uu5Var, final int i2, final int i3) {
        v2 v2Var4;
        int i4;
        wt5 wt5Var2;
        ut5 ut5Var;
        f0d f0dVar;
        uu5Var.k0(-1930488215);
        int i5 = (uu5Var.h(z) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i5 |= uu5Var.i(v2Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            v2Var4 = v2Var2;
            i5 |= uu5Var.i(v2Var4) ? 256 : 128;
        } else {
            v2Var4 = v2Var2;
        }
        if ((i2 & 3072) == 0) {
            i5 |= uu5Var.h(z2) ? 2048 : 1024;
        }
        int i6 = i5 | (uu5Var.i(v2Var3) ? 16384 : 8192) | (uu5Var.g(tdbVar) ? 131072 : 65536) | (uu5Var.g(tdbVar2) ? 1048576 : 524288) | (uu5Var.g(str) ? 8388608 : 4194304) | (uu5Var.e(i) ? 67108864 : 33554432);
        if ((i3 & 6) == 0) {
            i4 = i3 | (uu5Var.i(gt5Var) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.i(gt5Var2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            wt5Var2 = wt5Var;
            i4 |= uu5Var.i(wt5Var2) ? 256 : 128;
        } else {
            wt5Var2 = wt5Var;
        }
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            if (z) {
                final Resources resources = (Resources) uu5Var.k(st.c);
                qf2.a(et5Var, null, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(1483236610, new vt5() { // from class: kyd
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        final v2 v2Var5;
                        final int i7;
                        uu5 uu5Var2 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((do2) obj).getClass();
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var = pr9.q;
                            sr9 sr9VarJ0 = leg.J0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var2), true), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
                            final et5 et5Var2 = et5Var;
                            boolean zG = uu5Var2.g(et5Var2);
                            final wt5 wt5Var3 = wt5Var;
                            boolean zG2 = zG | uu5Var2.g(wt5Var3);
                            v2 v2Var6 = v2Var;
                            boolean zI = zG2 | uu5Var2.i(v2Var6);
                            final v2 v2Var7 = v2Var2;
                            boolean zI2 = zI | uu5Var2.i(v2Var7);
                            final Resources resources2 = resources;
                            boolean zI3 = zI2 | uu5Var2.i(resources2);
                            final String str2 = str;
                            boolean zG3 = zI3 | uu5Var2.g(str2);
                            int i8 = i;
                            boolean zE = zG3 | uu5Var2.e(i8);
                            Object objT = uu5Var2.T();
                            if (zE || objT == a13.a) {
                                v2Var5 = v2Var6;
                                i7 = i8;
                                et5 et5Var3 = new et5() { // from class: kxd
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        et5Var2.b();
                                        wt5Var3.n(v2Var5, mp4.q, v2Var7, ez1.W(resources2, str2, i7));
                                        return woi.a;
                                    }
                                };
                                uu5Var2.t0(et5Var3);
                                objT = et5Var3;
                            } else {
                                v2Var5 = v2Var6;
                                i7 = i8;
                            }
                            z6e.F(v2Var5, z2, null, 0, gt5Var, (et5) objT, gt5Var2, uu5Var2, 0, 12);
                            syd.i(v2Var3, tdbVar, tdbVar2, i7, leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), uu5Var2, 0);
                            uu5Var2.r(true);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 12582918, 122);
            } else {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                final wt5 wt5Var3 = wt5Var2;
                final v2 v2Var5 = v2Var4;
                ut5Var = new ut5() { // from class: jyd
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        int i7 = i3;
                        int i8 = i2;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i8 | 1);
                                int iK2 = nal.K(i7);
                                syd.m(z, v2Var, v2Var5, z2, v2Var3, tdbVar, tdbVar2, str, i, et5Var, gt5Var, gt5Var2, wt5Var3, (uu5) obj, iK, iK2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(i8 | 1);
                                int iK4 = nal.K(i7);
                                syd.m(z, v2Var, v2Var5, z2, v2Var3, tdbVar, tdbVar2, str, i, et5Var, gt5Var, gt5Var2, wt5Var3, (uu5) obj, iK3, iK4);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVar = f0dVarW;
            }
            f0dVar.d = ut5Var;
        }
        uu5Var.b0();
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b2 = 1;
            ut5Var = new ut5() { // from class: jyd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    int i7 = i3;
                    int i8 = i2;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i8 | 1);
                            int iK2 = nal.K(i7);
                            syd.m(z, v2Var, v2Var2, z2, v2Var3, tdbVar, tdbVar2, str, i, et5Var, gt5Var, gt5Var2, wt5Var, (uu5) obj, iK, iK2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK3 = nal.K(i8 | 1);
                            int iK4 = nal.K(i7);
                            syd.m(z, v2Var, v2Var2, z2, v2Var3, tdbVar, tdbVar2, str, i, et5Var, gt5Var, gt5Var2, wt5Var, (uu5) obj, iK3, iK4);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVar = f0dVarW2;
            f0dVar.d = ut5Var;
        }
    }

    public static final void n(final sr9 sr9Var, final nx4 nx4Var, final int i, final int i2, final String str, final tdb tdbVar, final tdb tdbVar2, final tdb tdbVar3, final gt5 gt5Var, final gt5 gt5Var2, uu5 uu5Var, final int i3) {
        int i4;
        uu5Var.k0(485231738);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var.g(sr9Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.i(nx4Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var.e(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= uu5Var.g(str) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= (262144 & i3) == 0 ? uu5Var.g(tdbVar) : uu5Var.i(tdbVar) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= (2097152 & i3) == 0 ? uu5Var.g(tdbVar2) : uu5Var.i(tdbVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= (16777216 & i3) == 0 ? uu5Var.g(tdbVar3) : uu5Var.i(tdbVar3) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i4 |= uu5Var.i(gt5Var2) ? 536870912 : 268435456;
        }
        if (uu5Var.Y(i4 & 1, (306783379 & i4) != 306783378)) {
            boolean zI = e77.i(tdbVar.get(Integer.valueOf(nx4Var.a)), Boolean.TRUE);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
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
            ick.d(new ggc[]{a.a(str), m20.b.a(Integer.valueOf(i2))}, ul8.N(432421184, new qf1(nx4Var, zI, tdbVar2, tdbVar3, gt5Var2, i, gt5Var), uu5Var), uu5Var, 48);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: mxd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    syd.n(sr9Var, nx4Var, i, i2, str, tdbVar, tdbVar2, tdbVar3, gt5Var, gt5Var2, (uu5) obj, nal.K(i3 | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:272:0x0410  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(final boolean z, final v2 v2Var, final v2 v2Var2, final Integer num, final int i, final String str, final String str2, final gt5 gt5Var, final int i2, final tdb tdbVar, final tdb tdbVar2, final tdb tdbVar3, final tdb tdbVar4, final tdb tdbVar5, final tdb tdbVar6, final deb debVar, final Set set, final tdb tdbVar7, final deb debVar2, final boolean z2, final Integer num2, final d92 d92Var, final wv0 wv0Var, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final wt5 wt5Var, final gt5 gt5Var2, final vt5 vt5Var, final wt5 wt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final wt5 wt5Var3, final gt5 gt5Var5, final gt5 gt5Var6, uu5 uu5Var, final int i3, final int i4, final int i5, final int i6, final int i7) {
        int i8;
        int iIntValue;
        final gt5 gt5Var7;
        Object rz1Var;
        uu5 uu5Var2;
        byte b;
        gt5 gt5Var8;
        final byte b2;
        uu5Var.k0(1650602169);
        int i9 = i3 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(v2Var) ? 32 : 16) | (uu5Var.i(v2Var2) ? 256 : 128) | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.e(i) ? 16384 : 8192) | (uu5Var.g(str) ? 131072 : 65536) | (uu5Var.g(str2) ? 1048576 : 524288) | (uu5Var.i(gt5Var) ? 8388608 : 4194304) | (uu5Var.e(i2) ? 67108864 : 33554432);
        if ((i3 & 805306368) == 0) {
            i9 |= uu5Var.g(tdbVar) ? 536870912 : 268435456;
        }
        int i10 = i9;
        int i11 = i4 | (uu5Var.g(tdbVar2) ? 4 : 2) | (uu5Var.g(tdbVar3) ? 32 : 16) | (uu5Var.g(tdbVar4) ? 256 : 128) | (uu5Var.g(tdbVar5) ? 2048 : 1024) | (uu5Var.g(tdbVar6) ? 16384 : 8192) | (uu5Var.g(debVar) ? 131072 : 65536) | (uu5Var.g(set) ? 1048576 : 524288);
        if ((i4 & 12582912) == 0) {
            i11 |= uu5Var.i(tdbVar7) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i11 |= uu5Var.g(debVar2) ? 67108864 : 33554432;
        }
        int i12 = i11 | (uu5Var.h(z2) ? 536870912 : 268435456);
        int i13 = i5 | (uu5Var.g(num2) ? 4 : 2) | (uu5Var.g(d92Var) ? 32 : 16);
        if ((i5 & 384) == 0) {
            i13 |= uu5Var.e(wv0Var.ordinal()) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i13 |= uu5Var.h(z3) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i13 |= uu5Var.h(z4) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i13 |= uu5Var.h(z5) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i13 |= uu5Var.h(z6) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i13 |= uu5Var.h(z7) ? 8388608 : 4194304;
        }
        int i14 = i13 | (uu5Var.h(z8) ? 67108864 : 33554432);
        if ((i5 & 805306368) == 0) {
            i14 |= uu5Var.h(z9) ? 536870912 : 268435456;
        }
        int i15 = i14;
        int i16 = i6 | (uu5Var.h(z10) ? 4 : 2) | (uu5Var.h(z11) ? 32 : 16);
        if ((i6 & 384) == 0) {
            i16 |= uu5Var.h(z12) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i16 |= (i6 & 4096) == 0 ? uu5Var.g(wt5Var) : uu5Var.i(wt5Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i16 |= uu5Var.i(gt5Var2) ? 16384 : 8192;
        }
        if ((i6 & 196608) == 0) {
            i16 |= uu5Var.i(vt5Var) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i16 |= uu5Var.i(wt5Var2) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i16 |= uu5Var.i(gt5Var3) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i16 |= uu5Var.i(gt5Var4) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i16 |= uu5Var.i(wt5Var3) ? 536870912 : 268435456;
        }
        int i17 = i16;
        if ((i7 & 6) == 0) {
            i8 = i7 | (uu5Var.i(gt5Var5) ? 4 : 2);
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= uu5Var.i(gt5Var6) ? 32 : 16;
        }
        int i18 = i8;
        if (!uu5Var.Y(i10 & 1, ((i10 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i15 & 306783379) == 306783378 && (i17 & 306783379) == 306783378 && (i18 & 19) == 18) ? false : true)) {
            uu5Var.b0();
        } else {
            if (!z || v2Var2.isEmpty()) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b3 = 0;
                    f0dVarW.d = new ut5() { // from class: cyd
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            int i19 = i7;
                            int i20 = i6;
                            int i21 = i5;
                            int i22 = i4;
                            int i23 = i3;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i23 | 1);
                                    int iK2 = nal.K(i22);
                                    int iK3 = nal.K(i21);
                                    int iK4 = nal.K(i20);
                                    int iK5 = nal.K(i19);
                                    syd.o(z, v2Var, v2Var2, num, i, str, str2, gt5Var, i2, tdbVar, tdbVar2, tdbVar3, tdbVar4, tdbVar5, tdbVar6, debVar, set, tdbVar7, debVar2, z2, num2, d92Var, wv0Var, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, wt5Var, gt5Var2, vt5Var, wt5Var2, gt5Var3, gt5Var4, wt5Var3, gt5Var5, gt5Var6, (uu5) obj, iK, iK2, iK3, iK4, iK5);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK6 = nal.K(i23 | 1);
                                    int iK7 = nal.K(i22);
                                    int iK8 = nal.K(i21);
                                    int iK9 = nal.K(i20);
                                    int iK10 = nal.K(i19);
                                    syd.o(z, v2Var, v2Var2, num, i, str, str2, gt5Var, i2, tdbVar, tdbVar2, tdbVar3, tdbVar4, tdbVar5, tdbVar6, debVar, set, tdbVar7, debVar2, z2, num2, d92Var, wv0Var, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, wt5Var, gt5Var2, vt5Var, wt5Var2, gt5Var3, gt5Var4, wt5Var3, gt5Var5, gt5Var6, (uu5) obj, iK6, iK7, iK8, iK9, iK10);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(v2Var2, 10));
            Iterator it = v2Var2.iterator();
            while (true) {
                Iterator it2 = it;
                if (!it.hasNext()) {
                    break;
                }
                nx4 nx4Var = (nx4) it2.next();
                int i19 = nx4Var.a;
                String str3 = nx4Var.b;
                String str4 = nx4Var.h;
                Integer numH0 = edg.H0(nx4Var.f);
                yyh yyhVar = new yyh(numH0 != null ? numH0.intValue() : 0, 126, null, null, null);
                Integer num3 = nx4Var.g;
                Double d = nx4Var.i;
                Integer num4 = nx4Var.j;
                ea8 ea8Var = nx4Var.c;
                String string = ea8Var != null ? ea8Var.toString() : null;
                String str5 = nx4Var.d;
                arrayList.add(zwh.a(new zwh(i2, i19, str3, yyhVar, str4, num3, d, num4, string, null, str5 != null ? new bzh(63, null, null, bn1.N(xcg.f1(xcg.f1(str5, "https://"), "http://"))) : null, 128020), null, null, (Integer) tdbVar.get(Integer.valueOf(nx4Var.a)), null, 261119));
                it = it2;
            }
            v2 v2VarK0 = ayc.k0(arrayList);
            if (num != null) {
                int iIntValue2 = num.intValue();
                ListIterator listIterator = v2Var2.listIterator(0);
                int i20 = 0;
                while (true) {
                    if (!listIterator.hasNext()) {
                        i20 = -1;
                        break;
                    } else if (((nx4) listIterator.next()).a == iIntValue2) {
                        break;
                    } else {
                        i20++;
                    }
                }
                Integer numValueOf = Integer.valueOf(i20);
                if (i20 < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = i;
                }
            } else {
                iIntValue = i;
            }
            boolean z13 = yy1.q0(wv0Var) || z7;
            int i21 = i18 & 112;
            int i22 = i10 & 234881024;
            boolean z14 = (i21 == 32) | ((i17 & 458752) == 131072) | ((i10 & 458752) == 131072) | (i22 == 67108864);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z14 || objT == jy1Var) {
                objT = new lu((Object) gt5Var6, (Object) vt5Var, (Object) str, i2, (byte) 23);
                gt5Var7 = gt5Var6;
                uu5Var.t0(objT);
            } else {
                gt5Var7 = gt5Var6;
            }
            ut5 ut5Var = z13 ? (ut5) objT : null;
            boolean z15 = i21 == 32;
            Object objT2 = uu5Var.T();
            byte b4 = 9;
            if (z15 || objT2 == jy1Var) {
                objT2 = new n9c(gt5Var7, b4);
                uu5Var.t0(objT2);
            }
            gt5 gt5Var9 = z4 ? (gt5) objT2 : null;
            if (wt5Var2 == null) {
                uu5Var.i0(12992557);
                uu5Var.r(false);
                gt5Var5 = gt5Var5;
                i22 = i22;
                uu5Var2 = uu5Var;
                iIntValue = iIntValue;
                b = 10;
                gt5Var8 = null;
                gt5Var3 = gt5Var3;
                i21 = i21;
            } else {
                uu5Var.i0(12992558);
                boolean zI = uu5Var.i(v2Var) | (i21 == 32) | uu5Var.g(wt5Var2) | ((i10 & 3670016) == 1048576) | (i22 == 67108864);
                Object objT3 = uu5Var.T();
                if (zI || objT3 == jy1Var) {
                    uu5Var2 = uu5Var;
                    b = 10;
                    gt5 gt5Var10 = gt5Var7;
                    rz1Var = new rz1((List) v2Var, (Object) gt5Var10, (Object) wt5Var2, (Serializable) str2, i2, (byte) 2);
                    gt5Var7 = gt5Var10;
                    uu5Var2.t0(rz1Var);
                } else {
                    rz1Var = objT3;
                    uu5Var2 = uu5Var;
                    b = 10;
                }
                uu5Var2.r(false);
                gt5Var8 = (gt5) rz1Var;
            }
            boolean z16 = i21 == 32;
            Object objT4 = uu5Var2.T();
            if (z16 || objT4 == jy1Var) {
                objT4 = new n9c(gt5Var7, b);
                uu5Var2.t0(objT4);
            }
            gt5 gt5Var11 = z6 ? (gt5) objT4 : null;
            boolean z17 = i21 == 32;
            Object objT5 = uu5Var2.T();
            if (z17 || objT5 == jy1Var) {
                objT5 = new n9c(gt5Var7, (byte) 11);
                uu5Var2.t0(objT5);
            }
            gt5 gt5Var12 = z8 ? (gt5) objT5 : null;
            gt5 gt5Var13 = z9 ? gt5Var2 : null;
            boolean z18 = i21 == 32;
            Object objT6 = uu5Var2.T();
            if (z18 || objT6 == jy1Var) {
                objT6 = new t9c(gt5Var7, (byte) 26);
                uu5Var2.t0(objT6);
            }
            et5 et5Var = (et5) objT6;
            boolean z19 = i21 == 32;
            Object objT7 = uu5Var2.T();
            if (z19 || objT7 == jy1Var) {
                objT7 = new se2(gt5Var7, (byte) 5);
                uu5Var2.t0(objT7);
            }
            ut5 ut5Var2 = (ut5) objT7;
            boolean z20 = i21 == 32;
            Object objT8 = uu5Var2.T();
            if (z20 || objT8 == jy1Var) {
                objT8 = new n9c(gt5Var7, (byte) 12);
                uu5Var2.t0(objT8);
            }
            gt5 gt5Var14 = (gt5) objT8;
            boolean z21 = i21 == 32;
            Object objT9 = uu5Var2.T();
            if (z21 || objT9 == jy1Var) {
                objT9 = new n9c(gt5Var7, (byte) 13);
                uu5Var2.t0(objT9);
            }
            gt5 gt5Var15 = (gt5) objT9;
            boolean z22 = i21 == 32;
            Object objT10 = uu5Var2.T();
            byte b5 = 6;
            if (z22 || objT10 == jy1Var) {
                objT10 = new n9c(gt5Var7, b5);
                uu5Var2.t0(objT10);
            }
            gt5 gt5Var16 = (gt5) objT10;
            boolean z23 = i21 == 32;
            Object objT11 = uu5Var2.T();
            if (z23 || objT11 == jy1Var) {
                objT11 = new n9c(gt5Var7, (byte) 7);
                uu5Var2.t0(objT11);
            }
            gt5 gt5Var17 = (gt5) objT11;
            boolean z24 = (i21 == 32) | ((i18 & 14) == 4);
            Object objT12 = uu5Var2.T();
            if (z24 || objT12 == jy1Var) {
                b2 = 0;
                objT12 = new ut5() { // from class: dyd
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b6 = b2;
                        woi woiVar = woi.a;
                        gt5 gt5Var18 = gt5Var5;
                        gt5 gt5Var19 = gt5Var7;
                        Integer num5 = (Integer) obj;
                        num5.intValue();
                        int iIntValue3 = ((Integer) obj2).intValue();
                        switch (b6) {
                            case 0:
                                gt5Var19.j(new vvd(iIntValue3));
                                gt5Var18.j(num5);
                                break;
                            default:
                                gt5Var19.j(new vvd(iIntValue3));
                                gt5Var18.j(num5);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var2.t0(objT12);
            } else {
                b2 = 0;
            }
            ut5 ut5Var3 = (ut5) objT12;
            byte b6 = i21 == 32 ? (byte) 1 : b2;
            Object objT13 = uu5Var2.T();
            if (b6 != 0 || objT13 == jy1Var) {
                objT13 = new n9c(gt5Var7, (byte) 8);
                uu5Var2.t0(objT13);
            }
            gt5 gt5Var18 = (gt5) objT13;
            boolean z25 = ((i21 == 32 ? (byte) 1 : b2) | (uu5Var2.i(tdbVar7) ? 1 : 0) ? 1 : 0) | ((i17 & 1879048192) == 536870912 ? (byte) 1 : b2) | ((i10 & 3670016) == 1048576 ? (byte) 1 : b2) | (i22 == 67108864 ? (byte) 1 : b2);
            Object objT14 = uu5Var2.T();
            if (z25 != 0 || objT14 == jy1Var) {
                lm lmVar = new lm((byte) 14, i2, (Object) gt5Var7, (Object) tdbVar7, (Object) wt5Var3, (Object) str2);
                uu5Var2.t0(lmVar);
                objT14 = lmVar;
            }
            ut5 ut5Var4 = (ut5) objT14;
            byte b7 = i21 == 32 ? (byte) 1 : b2;
            if ((i17 & 29360128) == 8388608) {
                b2 = 1;
            }
            boolean z26 = b7 | b2;
            Object objT15 = uu5Var2.T();
            if (z26 != 0 || objT15 == jy1Var) {
                final byte b8 = 1;
                objT15 = new ut5() { // from class: dyd
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b9 = b8;
                        woi woiVar = woi.a;
                        gt5 gt5Var19 = gt5Var3;
                        gt5 gt5Var110 = gt5Var7;
                        Integer num5 = (Integer) obj;
                        num5.intValue();
                        int iIntValue3 = ((Integer) obj2).intValue();
                        switch (b9) {
                            case 0:
                                gt5Var110.j(new vvd(iIntValue3));
                                gt5Var19.j(num5);
                                break;
                            default:
                                gt5Var110.j(new vvd(iIntValue3));
                                gt5Var19.j(num5);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var2.t0(objT15);
            }
            int i23 = i15 << 12;
            int i24 = i15 << 9;
            int i25 = i17 << 18;
            gq4.f(v2VarK0, iIntValue, tdbVar2, tdbVar3, tdbVar4, tdbVar5, et5Var, ut5Var, ut5Var2, gt5Var14, gt5Var15, gt5Var16, gt5Var9, z2, num2, gt5Var8, tdbVar6, gt5Var11, debVar, set, gt5Var12, gt5Var17, gt5Var13, ut5Var3, d92Var, gt5Var, z10, z11, z12, wt5Var, tdbVar7, debVar2, gt5Var18, ut5Var4, (ut5) objT15, gt5Var4, wv0Var, z3, z5, uu5Var2, (i12 << 6) & 524160, (i24 & 57344) | ((i10 >> 6) & 458752) | (i25 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | (i25 & 1879048192), ((i12 >> 21) & 126) | ((i17 >> 9) & 458752) | (i23 & 3670016) | (i23 & 29360128) | (i24 & 234881024), 0);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b9 = 1;
            f0dVarW2.d = new ut5() { // from class: cyd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b10 = b9;
                    woi woiVar = woi.a;
                    int i110 = i7;
                    int i26 = i6;
                    int i27 = i5;
                    int i28 = i4;
                    int i29 = i3;
                    switch (b10) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i29 | 1);
                            int iK2 = nal.K(i28);
                            int iK3 = nal.K(i27);
                            int iK4 = nal.K(i26);
                            int iK5 = nal.K(i110);
                            syd.o(z, v2Var, v2Var2, num, i, str, str2, gt5Var, i2, tdbVar, tdbVar2, tdbVar3, tdbVar4, tdbVar5, tdbVar6, debVar, set, tdbVar7, debVar2, z2, num2, d92Var, wv0Var, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, wt5Var, gt5Var2, vt5Var, wt5Var2, gt5Var3, gt5Var4, wt5Var3, gt5Var5, gt5Var6, (uu5) obj, iK, iK2, iK3, iK4, iK5);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK6 = nal.K(i29 | 1);
                            int iK7 = nal.K(i28);
                            int iK8 = nal.K(i27);
                            int iK9 = nal.K(i26);
                            int iK10 = nal.K(i110);
                            syd.o(z, v2Var, v2Var2, num, i, str, str2, gt5Var, i2, tdbVar, tdbVar2, tdbVar3, tdbVar4, tdbVar5, tdbVar6, debVar, set, tdbVar7, debVar2, z2, num2, d92Var, wv0Var, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, wt5Var, gt5Var2, vt5Var, wt5Var2, gt5Var3, gt5Var4, wt5Var3, gt5Var5, gt5Var6, (uu5) obj, iK6, iK7, iK8, iK9, iK10);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void p(int i, gt5 gt5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        gt5 gt5Var2;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1745355946);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 4.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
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
            String strD0 = ual.d0(R.string.episodes_label, uu5Var2);
            t5h t5hVar = ((pl8) uu5Var2.k(sl8.a)).b.h;
            po5 po5Var = po5.A;
            pr9 pr9Var = pr9.q;
            r4h.b(strD0, leg.H0(pr9Var, 0.0f, 8.0f, 1), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572912, 0, 131004);
            uu5Var2 = uu5Var;
            boolean z3 = (i2 & 896) == 256;
            Object objT = uu5Var2.T();
            if (z3 || objT == a13.a) {
                gt5Var2 = gt5Var;
                objT = new t9c(gt5Var2, (byte) 18);
                uu5Var2.t0(objT);
            } else {
                gt5Var2 = gt5Var;
            }
            z2 = z;
            ick.g((et5) objT, ttf.p(pr9Var, 32.0f), false, null, null, null, ul8.N(1767344916, new x10((byte) 19, z2), uu5Var2), uu5Var2, 1572912, 60);
            uu5Var2.r(true);
        } else {
            gt5Var2 = gt5Var;
            z2 = z;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lxd(sr9Var, z2, gt5Var2, i);
        }
    }

    public static final void q(ea6 ea6Var, do7 do7Var, float f, String str, String str2, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        float f2;
        byte b;
        Object obj;
        uu5Var.k0(1910296633);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ea6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(do7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            f2 = f;
            i2 |= uu5Var.d(f2) ? 256 : 128;
        } else {
            f2 = f;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(et5Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            Object obj3 = objT;
            if (objT == obj2) {
                Object objB = jn4.B(uu5Var);
                uu5Var.t0(objB);
                obj3 = objB;
            }
            hc3 hc3Var = (hc3) obj3;
            egc egcVar = x13.e;
            float fY0 = ((w04) uu5Var.k(egcVar)).y0(48.0f);
            int i3 = i2;
            long j = ((pl8) uu5Var.k(sl8.a)).a.p;
            int i4 = i3 & 112;
            boolean zD = (i4 == 32) | uu5Var.d(fY0);
            Object objT2 = uu5Var.T();
            Object obj4 = objT2;
            if (zD || objT2 == obj2) {
                Object kd9Var = new kd9(do7Var, fY0, (byte) 6);
                uu5Var.t0(kd9Var);
                obj4 = kd9Var;
            }
            n86.e(j, (et5) obj4, null, ea6Var, 56.0f, uu5Var, ((i3 << 9) & 7168) | 24576, 4);
            float fY1 = ((w04) uu5Var.k(egcVar)).y0(24.0f);
            float fY2 = ((w04) uu5Var.k(egcVar)).y0(24.0f);
            boolean zD2 = (i4 == 32) | uu5Var.d(fY1) | uu5Var.d(fY2);
            Object objT3 = uu5Var.T();
            if (zD2 || objT3 == obj2) {
                b = 1;
                Object od9Var = new od9(do7Var, fY1, fY2, b);
                uu5Var.t0(od9Var);
                obj = od9Var;
            } else {
                b = 1;
                obj = objT3;
            }
            et5 et5Var3 = (et5) obj;
            int i5 = (uu5Var.i(hc3Var) ? 1 : 0) | (i4 == 32 ? b : (byte) 0);
            Object objT4 = uu5Var.T();
            Object obj5 = objT4;
            if (i5 != 0 || objT4 == obj2) {
                Object qr3Var = new qr3(hc3Var, do7Var, (byte) 4);
                uu5Var.t0(qr3Var);
                obj5 = qr3Var;
            }
            int i6 = i3 >> 3;
            s(f2, ea6Var, str, str2, et5Var3, et5Var, (et5) obj5, z ? et5Var2 : null, uu5Var, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | (i6 & 896) | (i6 & 7168) | (i6 & 458752));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ufa(ea6Var, do7Var, f, str, str2, z, et5Var, et5Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void r(et5 et5Var, ea6 ea6Var, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        boolean z;
        f0d f0dVarW;
        sr9 sr9Var3;
        Object objT;
        int i4;
        uu5Var.k0(-524567630);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(ea6Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                if (i5 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3a c3aVar = (c3a) objT;
                sr9 sr9Var4 = sr9Var3;
                n86.a(54, ul8.N(889493772, new pg0((Object) sr9Var4, (Object) qgl.b0(c3aVar, 1.1f, uu5Var, 54, 0), (Object) ea6Var, (Object) et5Var, (Object) c3aVar, (Object) cz2Var, (byte) 19), uu5Var), uu5Var, true);
                sr9Var2 = sr9Var4;
            } else {
                uu5Var.b0();
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(et5Var, ea6Var, sr9Var2, cz2Var, i, i2);
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        if ((i & 3072) == 0) {
            if (uu5Var.i(cz2Var)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            if (i5 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar2 = (c3a) objT;
            sr9 sr9Var5 = sr9Var3;
            n86.a(54, ul8.N(889493772, new pg0((Object) sr9Var5, (Object) qgl.b0(c3aVar2, 1.1f, uu5Var, 54, 0), (Object) ea6Var, (Object) et5Var, (Object) c3aVar2, (Object) cz2Var, (byte) 19), uu5Var), uu5Var, true);
            sr9Var2 = sr9Var5;
        } else {
            uu5Var.b0();
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(et5Var, ea6Var, sr9Var2, cz2Var, i, i2);
        }
    }

    public static final void s(float f, ea6 ea6Var, String str, String str2, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, uu5 uu5Var, int i) {
        int i2;
        ea6 ea6Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1904195853);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.d(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            ea6Var2 = ea6Var;
            i2 |= uu5Var2.g(ea6Var2) ? 32 : 16;
        } else {
            ea6Var2 = ea6Var;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.g(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var2.i(et5Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var2.i(et5Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var2.i(et5Var4) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (uu5Var2.Y(i3 & 1, (i3 & 4793491) != 4793490)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13), 8.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            int i4 = i3 & 112;
            r(et5Var2, ea6Var2, leg.H0(pr9Var, 0.0f, 8.0f, 1), lyb.D, uu5Var2, ((i3 >> 15) & 14) | 3072 | i4, 0);
            sy1.q(str, str2, et5Var, et5Var3, leg.H0(new xj7(1.0f, true), 6.0f, 0.0f, 2), uu5Var, ((i3 >> 6) & 1022) | ((i3 >> 9) & 7168));
            uu5Var2 = uu5Var;
            if (et5Var4 == null) {
                uu5Var2.i0(139863151);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(139863152);
                r(et5Var4, ea6Var, null, lyb.E, uu5Var2, i4 | 3072, 4);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ul9(f, ea6Var, str, str2, et5Var, et5Var2, et5Var3, et5Var4, i);
        }
    }

    public static final void t(final sud sudVar, final String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final String str2, final String str3, wv0 wv0Var, final float f, final et5 et5Var, final gt5 gt5Var, final et5 et5Var2, uu5 uu5Var, final int i) {
        final wv0 wv0Var2;
        uu5 uu5Var2;
        uu5Var.k0(-699759840);
        int i2 = i | (uu5Var.i(sudVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.g(str2) ? 1048576 : 524288) | (uu5Var.g(str3) ? 8388608 : 4194304) | (uu5Var.e(wv0Var.ordinal()) ? 67108864 : 33554432) | (uu5Var.d(f) ? 536870912 : 268435456);
        int i3 = 384 | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 147) == 146) ? false : true)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13), 4.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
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
            e(((i2 >> 9) & 14) | ((i3 << 3) & 112), et5Var, uu5Var, z2);
            int i4 = 6 | (i2 & 112);
            int i5 = i2 >> 12;
            C(str, str2, str3, gt5Var, uu5Var, i4 | (i5 & 896) | (i5 & 7168) | ((i3 << 9) & 57344));
            uu5Var2 = uu5Var;
            if (!z4 || z2) {
                uu5Var2.i0(-951940354);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-952262289);
                ick.g(et5Var2, null, false, null, null, null, lyb.F, uu5Var2, 1572870, 62);
                uu5Var2.r(false);
            }
            wv0Var2 = wv0Var;
            y(sudVar, z, wv0Var2, uu5Var2, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 >> 18) & 896));
            if (z3 && z2) {
                uu5Var2.i0(-951790965);
                ayc.k(uu5Var2, ttf.p(pr9Var, 48.0f));
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-951711202);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            wv0Var2 = wv0Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, z, z2, z3, z4, str2, str3, wv0Var2, f, et5Var, gt5Var, et5Var2, i) { // from class: nxd
                public final /* synthetic */ wv0 A;
                public final /* synthetic */ float B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ gt5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ String t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ String y;
                public final /* synthetic */ String z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    syd.t(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void u(final boolean z, final String str, final int i, final String str2, final boolean z2, final boolean z3, final boolean z4, final int i2, final gt5 gt5Var, uu5 uu5Var, final int i3) {
        String str3;
        int i4;
        uu5Var.k0(382328523);
        int i5 = i3 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.g(str2) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.h(z3) ? 131072 : 65536) | (uu5Var.h(z4) ? 1048576 : 524288);
        if ((i3 & 12582912) == 0) {
            i5 |= uu5Var.e(i2) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= uu5Var.i(gt5Var) ? 67108864 : 33554432;
        }
        if (!uu5Var.Y(i5 & 1, (38347923 & i5) != 38347922)) {
            str3 = str;
            i4 = i;
            uu5Var.b0();
        } else {
            if (!z) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b = 0;
                    f0dVarW.d = new ut5() { // from class: hxd
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b2 = b;
                            woi woiVar = woi.a;
                            int i6 = i3;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i6 | 1);
                                    syd.u(z, str, i, str2, z2, z3, z4, i2, gt5Var, (uu5) obj, iK);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i6 | 1);
                                    syd.u(z, str, i, str2, z2, z3, z4, i2, gt5Var, (uu5) obj, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            str3 = str;
            i4 = i;
            String strD0 = ual.d0(R.string.my_note, uu5Var);
            String str4 = str3 + " S" + i4;
            int i6 = 234881024 & i5;
            boolean z5 = i6 == 67108864;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z5 || objT == jy1Var) {
                objT = new t9c(gt5Var, (byte) 15);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean z6 = i6 == 67108864;
            Object objT2 = uu5Var.T();
            if (z6 || objT2 == jy1Var) {
                objT2 = new n9c(gt5Var, (byte) 5);
                uu5Var.t0(objT2);
            }
            gt5 gt5Var2 = (gt5) objT2;
            boolean z7 = i6 == 67108864;
            Object objT3 = uu5Var.T();
            if (z7 || objT3 == jy1Var) {
                objT3 = new t9c(gt5Var, (byte) 16);
                uu5Var.t0(objT3);
            }
            et5 et5Var2 = (et5) objT3;
            if (!z4) {
                et5Var2 = null;
            }
            yg7.k(strD0, str4, str2, z2, z3, i2, et5Var, gt5Var2, et5Var2, uu5Var, ((i5 >> 3) & 65408) | ((i5 >> 6) & 458752), 0);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b2 = 1;
            final String str5 = str3;
            final int i7 = i4;
            f0dVarW2.d = new ut5() { // from class: hxd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    int i8 = i3;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i8 | 1);
                            syd.u(z, str5, i7, str2, z2, z3, z4, i2, gt5Var, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i8 | 1);
                            syd.u(z, str5, i7, str2, z2, z3, z4, i2, gt5Var, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void v(String str, v2 v2Var, tdb tdbVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(10732871);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.i(v2Var) ? 32 : 16) | (uu5Var2.g(tdbVar) ? 256 : 128) | (uu5Var2.g(sr9Var) ? 2048 : 1024);
        boolean z = true;
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            a3g a3gVar = (a3g) uu5Var2.k(zc8.a);
            boolean zG = uu5Var2.g(v2Var) | ((i2 & 896) == 256);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                if (v2Var != null && v2Var.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator<E> it = v2Var.iterator();
                do {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                } while (e77.i(tdbVar.get(Integer.valueOf(((nx4) it.next()).a)), Boolean.TRUE));
                objT = Boolean.valueOf(z);
                uu5Var2.t0(objT);
            }
            boolean zBooleanValue = ((Boolean) objT).booleanValue();
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(sr9Var, 1.0f), 16.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 0.0f, 13);
            if (a3gVar.b && zBooleanValue) {
                uu5Var2.i0(1915940725);
                zk4 zk4Var = sl8.a;
                a7e.j0(str, true, sr9VarJ0, ((pl8) uu5Var2.k(zk4Var)).b.k, wl2.c(0.8f, ((pl8) uu5Var2.k(zk4Var)).a.q), 0, 0, uu5Var2, (i2 & 14) | 48, 96);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1916206674);
                dr4.e(str, sr9VarJ0, 0, uu5Var2, i2 & 14, 4);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 2, i, (Object) str, (Object) v2Var, (Object) tdbVar, (Object) sr9Var);
        }
    }

    public static final void w(String str, String str2, boolean z, et5 et5Var, uu5 uu5Var, int i) {
        long jC;
        long j;
        uu5Var.k0(1877154738);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            if (z) {
                uu5Var.i0(1842750269);
                zk4 zk4Var = p6h.g;
                jC = ((hc2) uu5Var.k(zk4Var)).j;
                uu5Var.r(false);
                uu5Var.i0(1842916987);
                j = ((hc2) uu5Var.k(zk4Var)).k;
                uu5Var.r(false);
            } else {
                uu5Var.i0(1842807557);
                zk4 zk4Var2 = sl8.a;
                jC = wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var2)).a.r);
                uu5Var.r(false);
                uu5Var.i0(1842975453);
                j = ((pl8) uu5Var.k(zk4Var2)).a.q;
                uu5Var.r(false);
            }
            long j2 = j;
            gjg.c(et5Var, null, !z, khd.a(50), jC, j2, 0.0f, 0.0f, null, null, ul8.N(643366077, new gm(ul8.N(1215392243, new iz7(str, j2, str2, (byte) 1), uu5Var), (byte) 24), uu5Var), uu5Var, (i2 >> 9) & 14, 962);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) str, (Object) str2, z, (Object) et5Var, i, (byte) 22);
        }
    }

    public static final void x(final boolean z, final sud sudVar, final Double d, final et5 et5Var, final gt5 gt5Var, uu5 uu5Var, final int i) {
        sud sudVar2;
        gt5 gt5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5Var.k0(-1073097308);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(sudVar) ? 32 : 16) | (uu5Var.g(d) ? 256 : 128);
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            if (z) {
                sudVar2 = sudVar;
                gt5Var2 = gt5Var;
                String strT = sudVar2.c;
                if (strT == null) {
                    uu5Var.i0(-454351868);
                    strT = ez1.T(sudVar2.b, uu5Var);
                } else {
                    uu5Var.i0(-454352364);
                }
                uu5Var.r(false);
                String strE0 = ual.e0(R.string.rate_item, new Object[]{strT}, uu5Var);
                int i3 = 57344 & i2;
                boolean z2 = i3 == 16384;
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (z2 || objT == jy1Var) {
                    objT = new m01(gt5Var2, et5Var);
                    uu5Var.t0(objT);
                }
                gt5 gt5Var3 = (gt5) objT;
                boolean z3 = d != null;
                boolean z4 = i3 == 16384;
                Object objT2 = uu5Var.T();
                if (z4 || objT2 == jy1Var) {
                    objT2 = new na0(gt5Var2, et5Var, (byte) 2);
                    uu5Var.t0(objT2);
                }
                et5 et5Var2 = (et5) objT2;
                if (!z3) {
                    et5Var2 = null;
                }
                ktc.c(strE0, null, d, et5Var, gt5Var3, et5Var2, 0L, 0L, uu5Var, i2 & 8064, 194);
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5() { // from class: myd
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        char c = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(c | 1);
                                syd.x(z, sudVar, d, et5Var, gt5Var, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(c | 1);
                                syd.x(z, sudVar, d, et5Var, gt5Var, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        sudVar2 = sudVar;
        gt5Var2 = gt5Var;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            final sud sudVar3 = sudVar2;
            final gt5 gt5Var4 = gt5Var2;
            ut5Var = new ut5() { // from class: myd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    char c = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(c | 1);
                            syd.x(z, sudVar3, d, et5Var, gt5Var4, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(c | 1);
                            syd.x(z, sudVar3, d, et5Var, gt5Var4, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void y(sud sudVar, boolean z, wv0 wv0Var, uu5 uu5Var, int i) {
        boolean z2;
        uu5Var.k0(-457830878);
        int i2 = i | (uu5Var.i(sudVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.e(wv0Var.ordinal()) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Double d = sudVar.j;
            Double d2 = null;
            if (d == null) {
                uu5Var.i0(1576681695);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1576681696);
                if (d.doubleValue() <= 0.0d || z) {
                    uu5Var.i0(-1075139112);
                    uu5Var.r(false);
                    z2 = false;
                } else {
                    uu5Var.i0(-311776611);
                    z2 = !((a3g) uu5Var.k(zc8.a)).d;
                    uu5Var.r(false);
                }
                if (!z2) {
                    d = null;
                }
                uu5Var.r(false);
                d2 = d;
            }
            if (d2 == null) {
                uu5Var.i0(1576793543);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1576793544);
                double dDoubleValue = d2.doubleValue();
                fw0 fw0VarO = e77.o(wv0Var);
                sr9 sr9VarJ0 = leg.J0(pr9.q, 8.0f, 0.0f, 12.0f, 0.0f, 10);
                wa9 wa9VarC = tn1.c(xe8.u, false);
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
                tl8.P(akd.y, uu5Var, wa9VarC);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                fcb.a(new wtc(xtc.v, "Trakt", String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1)), -5317083613102080L, fw0VarO.a, null, null, fw0VarO.f, null, null, null, false), uu5Var, 0);
                uu5Var.r(true);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) sudVar, z, (Object) wv0Var, i, (byte) 14);
        }
    }

    public static final void z(wv0 wv0Var, boolean z, boolean z2, boolean z3, tx4 tx4Var, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        gt5 gt5Var2;
        jy1 jy1Var;
        boolean z4;
        boolean z5;
        wv0 wv0Var2;
        boolean z6;
        uu5Var.k0(-1409538228);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.e(wv0Var.ordinal()) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.i(tx4Var) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 131072 : 65536;
        }
        int i4 = i3;
        if (uu5Var.Y(i4 & 1, (i4 & 74899) != 74898)) {
            jy1 jy1Var2 = a13.a;
            if (z) {
                uu5Var.i0(342196216);
                int i5 = i4 & 458752;
                boolean z7 = i5 == 131072;
                Object objT = uu5Var.T();
                if (z7 || objT == jy1Var2) {
                    objT = new t9c(gt5Var, (byte) 29);
                    uu5Var.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean z8 = i5 == 131072;
                Object objT2 = uu5Var.T();
                if (z8 || objT2 == jy1Var2) {
                    objT2 = new gyd(gt5Var, (byte) 0);
                    uu5Var.t0(objT2);
                }
                gt5Var2 = gt5Var;
                z4 = false;
                jy1Var = jy1Var2;
                f5d.b(et5Var, (et5) objT2, wv0Var, null, null, null, false, null, null, uu5Var, (i4 << 6) & 896, 504);
                uu5Var.r(false);
            } else {
                gt5Var2 = gt5Var;
                jy1Var = jy1Var2;
                z4 = false;
                uu5Var.i0(342440310);
                uu5Var.r(false);
            }
            if (z2) {
                uu5Var.i0(342481943);
                int i6 = i4 & 458752;
                boolean z9 = i6 == 131072 ? true : z4;
                Object objT3 = uu5Var.T();
                if (z9 || objT3 == jy1Var) {
                    z6 = true;
                    objT3 = new gyd(gt5Var2, (byte) 1);
                    uu5Var.t0(objT3);
                } else {
                    z6 = true;
                }
                et5 et5Var2 = (et5) objT3;
                boolean z10 = i6 == 131072 ? z6 : z4;
                Object objT4 = uu5Var.T();
                if (z10 || objT4 == jy1Var) {
                    objT4 = new gyd(gt5Var2, (byte) 2);
                    uu5Var.t0(objT4);
                }
                z5 = z6;
                wv0Var2 = wv0Var;
                f5d.b(et5Var2, (et5) objT4, wv0Var2, null, null, null, false, null, null, uu5Var, (i4 << 6) & 896, 504);
                uu5Var.r(z4);
            } else {
                z5 = true;
                wv0Var2 = wv0Var;
                uu5Var.i0(342726998);
                uu5Var.r(z4);
            }
            if (z3) {
                uu5Var.i0(342786394);
                String strE0 = ual.e0(R.string.unhide_from_backend_title, new Object[]{e77.n(wv0Var2, uu5Var)}, uu5Var);
                String strE1 = ual.e0(R.string.unhide_from_backend_question, new Object[]{e77.n(wv0Var2, uu5Var)}, uu5Var);
                String strD0 = ual.d0(R.string.action_restore, uu5Var);
                int i7 = i4 & 458752;
                boolean z11 = i7 == 131072 ? z5 : z4;
                Object objT5 = uu5Var.T();
                if (z11 || objT5 == jy1Var) {
                    objT5 = new gyd(gt5Var2, (byte) 3);
                    uu5Var.t0(objT5);
                }
                et5 et5Var3 = (et5) objT5;
                boolean z12 = i7 == 131072 ? z5 : z4;
                Object objT6 = uu5Var.T();
                if (z12 || objT6 == jy1Var) {
                    objT6 = new gyd(gt5Var2, (byte) 4);
                    uu5Var.t0(objT6);
                }
                f5d.b(et5Var3, (et5) objT6, wv0Var2, strE0, strE1, strD0, false, null, null, uu5Var, (i4 << 6) & 896, 448);
                uu5Var.r(z4);
            } else {
                uu5Var.i0(343280534);
                uu5Var.r(z4);
            }
            if (tx4Var != null) {
                uu5Var.i0(343344673);
                e5d e5dVar = tx4Var.d;
                int i8 = i4 & 458752;
                boolean z13 = i8 == 131072 ? z5 : z4;
                Object objT7 = uu5Var.T();
                if (z13 || objT7 == jy1Var) {
                    objT7 = new gyd(gt5Var2, (byte) 5);
                    uu5Var.t0(objT7);
                }
                et5 et5Var4 = (et5) objT7;
                boolean z14 = i8 == 131072 ? z5 : z4;
                Object objT8 = uu5Var.T();
                if (z14 || objT8 == jy1Var) {
                    objT8 = new gyd(gt5Var2, (byte) 6);
                    uu5Var.t0(objT8);
                }
                et5 et5Var5 = (et5) objT8;
                boolean z15 = i8 == 131072 ? z5 : z4;
                Object objT9 = uu5Var.T();
                if (z15 || objT9 == jy1Var) {
                    objT9 = new gyd(gt5Var2, (byte) 7);
                    uu5Var.t0(objT9);
                }
                f5d.b(et5Var4, et5Var5, wv0Var, null, null, null, false, e5dVar, (et5) objT9, uu5Var, (i4 << 6) & 896, 120);
                uu5Var.r(z4);
            } else {
                uu5Var.i0(343770582);
                uu5Var.r(z4);
            }
        } else {
            gt5Var2 = gt5Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ey9(wv0Var, z, z2, z3, tx4Var, gt5Var2, i, (byte) 2);
        }
    }
}
