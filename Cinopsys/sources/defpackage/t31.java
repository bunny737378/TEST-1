package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.feature.widget.MarkWatchedAction;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t31 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ t31(Object obj, Object obj2, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        byte b = this.q;
        byte b2 = 14;
        tx5 tx5Var = tx5.a;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj4 = this.v;
        Object obj5 = this.u;
        boolean z2 = false;
        switch (b) {
            case 0:
                ti8 ti8Var = (ti8) obj5;
                Context context = (Context) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = pr9.q;
                    if (z) {
                        sr9VarJ0 = leg.J0(sr9VarJ0, 0.0f, 0.0f, m26.e, 0.0f, 11);
                    }
                    m26.f(sr9VarJ0, ul8.N(1637705633, new nb(ti8Var, context, (byte) 7), uu5Var2), uu5Var2, 48, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 1:
                e4a e4aVar = (e4a) obj5;
                ea4 ea4Var = (ea4) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarJ1 = pr9.q;
                    if (z) {
                        sr9VarJ1 = leg.J0(sr9VarJ1, 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    }
                    m26.f(sr9VarJ1, ul8.N(-86500157, new nb(e4aVar, ea4Var, (byte) 20), uu5Var3), uu5Var3, 48, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 2:
                h75 h75Var = (h75) obj5;
                gt5 gt5Var = (gt5) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    if (h75Var.c()) {
                        uu5Var4.i0(457328558);
                        boolean zG = uu5Var4.g(gt5Var);
                        Object objT = uu5Var4.T();
                        if (zG || objT == jy1Var) {
                            objT = new hu2(gt5Var, (byte) 6);
                            uu5Var4.t0(objT);
                        }
                        aab.M((et5) objT, null, uu5Var4, 0);
                    } else {
                        uu5Var4.i0(1292351643);
                    }
                    uu5Var4.r(false);
                    if (z) {
                        uu5Var4.i0(1292396066);
                        String strD0 = ual.d0(dq4.p(h75Var.d), uu5Var4);
                        Boolean boolValueOf = Boolean.valueOf(h75Var.e == d75.q);
                        boolean zG2 = uu5Var4.g(gt5Var);
                        Object objT2 = uu5Var4.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new hu2(gt5Var, (byte) 7);
                            uu5Var4.t0(objT2);
                        }
                        aab.O(strD0, boolValueOf, (et5) objT2, null, uu5Var4, 0, 8);
                        uu5Var = uu5Var4;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var4;
                        uu5Var.i0(1292727611);
                        uu5Var.r(false);
                    }
                    if (h75Var.b()) {
                        uu5Var.i0(1292780218);
                        jw6 jw6VarH0 = cz1.h0();
                        String strD1 = ual.d0(R.string.cd_reorder, uu5Var);
                        boolean zG3 = uu5Var.g(gt5Var);
                        Object objT3 = uu5Var.T();
                        if (zG3 || objT3 == jy1Var) {
                            objT3 = new hu2(gt5Var, (byte) 8);
                            uu5Var.t0(objT3);
                        }
                        aab.J(jw6VarH0, strD1, (et5) objT3, null, 0L, 0, null, uu5Var, 0, 120);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1293088699);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 3:
                ne6 ne6Var = (ne6) obj5;
                Double d = (Double) obj4;
                xn1 xn1Var = (xn1) obj;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                xn1Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var5.g(xn1Var) ? 4 : 2;
                }
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    sr9 sr9VarG = tl8.G(leg.J0(xn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1);
                    String str = ne6Var.a;
                    zk4 zk4Var = ki9.a;
                    sr9VarG.getClass();
                    str.getClass();
                    uu5Var5.i0(1447617383);
                    String strConcat = "pop_".concat(str);
                    Object objT4 = uu5Var5.T();
                    Object obj6 = objT4;
                    if (objT4 == jy1Var) {
                        d79 d79Var = new d79((byte) 22);
                        uu5Var5.t0(d79Var);
                        obj6 = d79Var;
                    }
                    yz yzVarB = ki9.b(strConcat, (et5) obj6, uu5Var5, 432, 0);
                    if (yzVarB != null) {
                        boolean zI = uu5Var5.i(yzVarB);
                        Object objT5 = uu5Var5.T();
                        Object obj7 = objT5;
                        if (zI || objT5 == jy1Var) {
                            gb0 gb0Var = new gb0(yzVarB, (byte) 12);
                            uu5Var5.t0(gb0Var);
                            obj7 = gb0Var;
                        }
                        sr9VarG = ick.Z(sr9VarG, (gt5) obj7);
                    }
                    uu5Var5.r(false);
                    Object objT6 = uu5Var5.T();
                    Object obj8 = objT6;
                    if (objT6 == jy1Var) {
                        md9 md9Var = new md9((byte) 7);
                        uu5Var5.t0(md9Var);
                        obj8 = md9Var;
                    }
                    r9g.c(jsh.q, false, a8e.a(sr9VarG, (gt5) obj8), this.t, false, false, false, d != null ? Integer.valueOf(ul8.Q(d.doubleValue())) : null, (d == null || d.doubleValue() % 1.0d == 0.0d) ? null : d, null, uu5Var5, 54, 624);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 4:
                mx6 mx6Var = (mx6) obj5;
                l8a l8aVar = (l8a) obj4;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    uu5Var6.b0();
                } else if (mx6Var.isEmpty()) {
                    uu5Var6.i0(1537154991);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(1536249729);
                    Object objT7 = uu5Var6.T();
                    if (objT7 == jy1Var) {
                        objT7 = tl8.B(Boolean.FALSE);
                        uu5Var6.t0(objT7);
                    }
                    e4a e4aVar2 = (e4a) objT7;
                    sr9 sr9VarJ2 = pr9.q;
                    if (z) {
                        sr9VarJ2 = leg.J0(sr9VarJ2, 0.0f, 0.0f, m26.e, 0.0f, 11);
                    }
                    m26.f(sr9VarJ2, ul8.N(568922944, new wb(e4aVar2, (byte) 5), uu5Var6), uu5Var6, 48, 0);
                    boolean zBooleanValue = ((Boolean) e4aVar2.getValue()).booleanValue();
                    Object objT8 = uu5Var6.T();
                    if (objT8 == jy1Var) {
                        objT8 = new my9(e4aVar2, (byte) 5);
                        uu5Var6.t0(objT8);
                    }
                    cz1.e(zBooleanValue, (et5) objT8, null, 0L, ul8.N(687979427, new k08((Object) l8aVar, (Object) e4aVar2, (byte) 9), uu5Var6), uu5Var6, 24624);
                    uu5Var6.r(false);
                }
                return woiVar;
            case 5:
                nx4 nx4Var = (nx4) obj5;
                gt5 gt5Var2 = (gt5) obj4;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    boolean zG4 = uu5Var7.g(gt5Var2);
                    Object objT9 = uu5Var7.T();
                    if (zG4 || objT9 == jy1Var) {
                        objT9 = new n9c(gt5Var2, (byte) 17);
                        uu5Var7.t0(objT9);
                    }
                    c6e.c(nx4Var, this.t, (gt5) objT9, leg.G0(pr9Var, 16.0f, 8.0f), uu5Var7, 3072);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 6:
                h66 h66Var = (h66) obj5;
                wv0 wv0Var = (wv0) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    int iOrdinal = h66Var.ordinal();
                    if (iOrdinal == 0) {
                        uu5Var8.i0(-634230422);
                        r01.f(6, uu5Var8, pr9Var);
                        uu5Var8.r(false);
                    } else if (iOrdinal != 1) {
                        eh7 eh7Var = eh7.q;
                        if (iOrdinal == 2) {
                            uu5Var8.i0(-634218915);
                            ick.c(x13.j.a(eh7Var), ul8.N(1007207254, new ine(wv0Var, z), uu5Var8), uu5Var8, 56);
                            uu5Var8.r(false);
                        } else if (iOrdinal == 3) {
                            uu5Var8.i0(-634207219);
                            ick.c(x13.j.a(eh7Var), ul8.N(-1127203497, new alg(wv0Var), uu5Var8), uu5Var8, 56);
                            uu5Var8.r(false);
                        } else {
                            if (iOrdinal != 4) {
                                throw q8k.g(-634231049, uu5Var8, false);
                            }
                            uu5Var8.i0(-634201090);
                            ick.c(x13.j.a(eh7Var), lyb.M, uu5Var8, 56);
                            uu5Var8.r(false);
                        }
                    } else {
                        uu5Var8.i0(-634224459);
                        jlg.h(wv0Var, z, uu5Var8, 0);
                        uu5Var8.r(false);
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 7:
                r2h r2hVar = (r2h) obj5;
                f4b f4bVar = r2hVar.f;
                c3a c3aVar = (c3a) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var9.i0(-2137546592);
                boolean z3 = ((dsa) f4bVar.getValue()) == dsa.q || !(uu5Var9.k(x13.j) == eh7.t);
                boolean zG5 = uu5Var9.g(r2hVar);
                Object objT10 = uu5Var9.T();
                Object obj9 = objT10;
                if (zG5 || objT10 == jy1Var) {
                    tof tofVar = new tof((Object) r2hVar, (byte) 19);
                    uu5Var9.t0(tofVar);
                    obj9 = tofVar;
                }
                e4a e4aVarN = tl8.N((gt5) obj9, uu5Var9);
                Object objT11 = uu5Var9.T();
                if (objT11 == jy1Var) {
                    dy3 dy3Var = new dy3(new ixa(e4aVarN, (byte) 16));
                    uu5Var9.t0(dy3Var);
                    objT11 = dy3Var;
                }
                yqd yqdVar = (yqd) objT11;
                boolean zG6 = uu5Var9.g(yqdVar) | uu5Var9.g(r2hVar);
                Object objT12 = uu5Var9.T();
                Object obj10 = objT12;
                if (zG6 || objT12 == jy1Var) {
                    q2h q2hVar = new q2h(yqdVar, r2hVar);
                    uu5Var9.t0(q2hVar);
                    obj10 = q2hVar;
                }
                sr9 sr9VarK = bv3.K(pr9.q, (q2h) obj10, (dsa) f4bVar.getValue(), z && r2hVar.b.h() != 0.0f, z3, c3aVar);
                uu5Var9.r(false);
                return sr9VarK;
            case 8:
                v2 v2Var = (v2) obj5;
                gt5 gt5Var3 = (gt5) obj4;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var10.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    Boolean boolValueOf2 = Boolean.valueOf(z && v2Var.isEmpty());
                    Object objT13 = uu5Var10.T();
                    if (objT13 == jy1Var) {
                        objT13 = new ryi(z2 ? 1 : 0);
                        uu5Var10.t0(objT13);
                    }
                    rn3.b(boolValueOf2, null, (gt5) objT13, null, "videosTransition", null, ul8.N(-1735282331, new b6(v2Var, gt5Var3, b2), uu5Var10), uu5Var10, 1597824, 42);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 9:
                c8k c8kVar = (c8k) obj5;
                String str2 = c8kVar.d;
                k8k k8kVar = (k8k) obj4;
                zhd zhdVar = (zhd) obj;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                zhdVar.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? uu5Var11.g(zhdVar) : uu5Var11.i(zhdVar) ? 4 : 2;
                }
                if (uu5Var11.Y(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    a7e.p0(c8kVar.b, zhd.a(), xuh.A(k8kVar.c(), 14, true), 1, uu5Var11, 3072, 0);
                    if (z || str2.length() <= 0) {
                        uu5Var11.i0(-2107702868);
                        uu5Var11.r(false);
                    } else {
                        uu5Var11.i0(-2107856628);
                        h6e.O(a7e.i1(tx5Var, 6.0f), uu5Var11, 0);
                        a7e.p0(str2, null, xuh.A(k8kVar.b(), 11, false), 1, uu5Var11, 3072, 2);
                        uu5Var11.r(false);
                    }
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            default:
                c8k c8kVar2 = (c8k) obj5;
                l7k l7kVar = (l7k) obj4;
                zhd zhdVar2 = (zhd) obj;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                zhdVar2.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? uu5Var12.g(zhdVar2) : uu5Var12.i(zhdVar2) ? 4 : 2;
                }
                if (uu5Var12.Y(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    xuh.f(c8kVar2.e, l7kVar, this.t, zhd.a(), uu5Var12, 64);
                    if (c8kVar2.k) {
                        uu5Var12.i0(2142583946);
                        jz1.d(wj7.Z(a7e.d1(tx5Var, 42.0f, 36.0f), 12.0f, 9.0f), new mf5(-35887509774794752L), uu5Var12, 0);
                        uu5Var12.r(false);
                    } else {
                        uu5Var12.i0(2142862140);
                        xuh.e(l7kVar, new mid(MarkWatchedAction.class, dbg.h0((oe[]) Arrays.copyOf(new oe[]{new oe(MarkWatchedAction.b, c8kVar2.a), new oe(MarkWatchedAction.c, Integer.valueOf(c8kVar2.f)), new oe(MarkWatchedAction.d, Integer.valueOf(c8kVar2.g))}, 3))), uu5Var12, 8);
                        uu5Var12.r(false);
                    }
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ t31(Object obj, boolean z, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
    }

    public /* synthetic */ t31(boolean z, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
        this.v = obj2;
    }
}
