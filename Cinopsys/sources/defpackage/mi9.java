package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mi9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ mi9(t8g t8gVar, cn2 cn2Var, String str, et5 et5Var, k9g k9gVar, mx6 mx6Var) {
        this.q = (byte) 10;
        this.t = t8gVar;
        this.u = cn2Var;
        this.w = str;
        this.x = et5Var;
        this.y = k9gVar;
        this.v = mx6Var;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        boolean z;
        t8g t8gVar = (t8g) this.t;
        cn2 cn2Var = (cn2) this.u;
        String str = (String) this.w;
        et5 et5Var = (et5) this.x;
        k9g k9gVar = (k9g) this.y;
        mx6 mx6Var = (mx6) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            d8g.e(t8gVar, uu5Var, 0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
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
            sr9 sr9VarP = ttf.p(leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 12.0f, 7), 48.0f);
            zk4 zk4Var = p6h.g;
            sr9 sr9VarW = v76.w(sr9VarP, ((hc2) uu5Var.k(zk4Var)).j, khd.a);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW);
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
            jw6 jw6VarB = k2a.c;
            if (jw6VarB != null) {
                z = false;
            } else {
                iw6 iw6Var = new iw6("Rounded.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(18.0f, 8.0f);
                q6bVar.g(-1.0f);
                q6bVar.h(17.0f, 6.0f);
                q6bVar.e(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                q6bVar.l(7.0f, 3.24f, 7.0f, 6.0f);
                q6bVar.o(2.0f);
                q6bVar.h(6.0f, 8.0f);
                q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVar.o(10.0f);
                q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar.g(12.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar.h(20.0f, 10.0f);
                q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                q6bVar.c();
                q6bVar.j(12.0f, 17.0f);
                q6bVar.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                q6bVar.m(0.9f, -2.0f, 2.0f, -2.0f);
                q6bVar.m(2.0f, 0.9f, 2.0f, 2.0f);
                q6bVar.m(-0.9f, 2.0f, -2.0f, 2.0f);
                lra.y(q6bVar, 9.0f, 8.0f, 9.0f, 6.0f);
                q6bVar.e(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
                q6bVar.m(3.0f, 1.34f, 3.0f, 3.0f);
                q6bVar.o(2.0f);
                q6bVar.h(9.0f, 8.0f);
                q6bVar.c();
                z = false;
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                k2a.c = jw6VarB;
            }
            jw6 jw6Var = jw6VarB;
            boolean z3 = z;
            rs6.a(jw6Var, null, null, ((hc2) uu5Var.k(zk4Var)).k, uu5Var, 48, 4);
            uu5Var.r(true);
            String strD0 = ual.d0(R.string.stats_paywall_title, uu5Var);
            zk4 zk4Var2 = sl8.a;
            r4h.b(strD0, null, cn2Var.q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.g, uu5Var, 0, 0, 130042);
            r4h.b(ual.d0(R.string.stats_paywall_description, uu5Var), null, cn2Var.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.k, uu5Var, 0, 0, 130042);
            h9g.m(str, et5Var, null, "›", k9gVar.q, uu5Var, 3072, 4);
            uu5 uu5Var2 = uu5Var;
            if (mx6Var.isEmpty()) {
                uu5Var2.i0(-774530377);
                uu5Var2.r(z3);
            } else {
                uu5Var2.i0(-774811423);
                uu5Var2.i0(2053217285);
                ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator<E> it = mx6Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(ual.d0(((Number) it.next()).intValue(), uu5Var2));
                }
                uu5Var2.r(z3);
                r4h.b(ql2.R0(arrayList, " · ", null, null, null, 62), null, cn2Var.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.k, uu5Var2, 0, 0, 130042);
                uu5Var2 = uu5Var2;
                uu5Var2.r(z3);
            }
            uu5Var2.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x02f7  */
    private final Object c(Object obj, Object obj2, Object obj3) {
        jw6 jw6VarB;
        k9g k9gVar = (k9g) this.t;
        cn2 cn2Var = (cn2) this.u;
        String str = (String) this.v;
        n32 n32Var = (n32) this.w;
        String str2 = (String) this.x;
        t8g t8gVar = (t8g) this.y;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((wi5) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(str, null, cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k9gVar.b, uu5Var, 0, 0, 131066);
            if (n32Var != null) {
                boolean z = n32Var.a;
                if (str2 != null) {
                    uu5Var.i0(-986447881);
                    long j = z ? t8gVar.r : t8gVar.s;
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 3.0f, 7);
                    xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 48);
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
                    if (z) {
                        jw6VarB = h8e.f;
                        if (jw6VarB == null) {
                            iw6 iw6Var = new iw6("Rounded.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            h1g h1gVar = new h1g(-72057594037927936L);
                            q6b q6bVar = new q6b();
                            q6bVar.j(13.0f, 19.0f);
                            q6bVar.n(7.83f);
                            q6bVar.i(4.88f, 4.88f);
                            q6bVar.e(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
                            q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                            q6bVar.i(-6.59f, -6.59f);
                            q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                            q6bVar.i(-6.6f, 6.58f);
                            q6bVar.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                            q6bVar.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                            q6bVar.h(11.0f, 7.83f);
                            q6bVar.n(19.0f);
                            q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            q6bVar.m(1.0f, -0.45f, 1.0f, -1.0f);
                            q6bVar.c();
                            iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                            jw6VarB = iw6Var.b();
                            h8e.f = jw6VarB;
                        }
                    } else {
                        jw6VarB = rpe.i;
                        if (jw6VarB == null) {
                            iw6 iw6Var2 = new iw6("Rounded.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            h1g h1gVar2 = new h1g(-72057594037927936L);
                            q6b q6bVar2 = new q6b();
                            q6bVar2.j(11.0f, 5.0f);
                            q6bVar2.o(11.17f);
                            q6bVar2.i(-4.88f, -4.88f);
                            q6bVar2.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
                            q6bVar2.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                            q6bVar2.i(6.59f, 6.59f);
                            q6bVar2.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                            q6bVar2.i(6.59f, -6.59f);
                            q6bVar2.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                            q6bVar2.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                            q6bVar2.h(13.0f, 16.17f);
                            q6bVar2.n(5.0f);
                            q6bVar2.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                            q6bVar2.m(-1.0f, 0.45f, -1.0f, 1.0f);
                            q6bVar2.c();
                            iw6.a(iw6Var2, q6bVar2.a, 0, h1gVar2);
                            jw6 jw6VarB2 = iw6Var2.b();
                            rpe.i = jw6VarB2;
                            jw6VarB = jw6VarB2;
                        }
                    }
                    rs6.a(jw6VarB, null, ttf.p(pr9Var, 14.0f), j, uu5Var, 432, 0);
                    r4h.b(str2, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777147), uu5Var, 0, 0, 131066);
                    uu5Var.r(true);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-985528204);
                    uu5Var.r(false);
                }
            } else {
                uu5Var.i0(-985528204);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        et5 et5Var;
        qx3 qx3Var;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        final byte b2 = 2;
        Object obj4 = a13.a;
        woi woiVar = woi.a;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.t;
        Object obj9 = this.v;
        Object obj10 = this.u;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) obj8;
                qx3 qx3Var2 = (qx3) obj10;
                mx6 mx6Var = (mx6) obj9;
                v30 v30Var = (v30) obj7;
                au6 au6Var = (au6) obj6;
                hc3 hc3Var = (hc3) obj5;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    e77.d(qx3Var2, rjg.b(leg.J0(pr9.q, 0.0f, 4.0f, 0.0f, 0.0f, 13), gt5Var, new aa(gt5Var, (byte) 2)), leg.L(2, (ao1Var.c() * 0.1f) + 0.0f), null, 1, 10.0f, null, null, false, null, null, null, null, null, ul8.N(-758031853, new rj1(mx6Var, v30Var, qx3Var2, au6Var, hc3Var), uu5Var), uu5Var, 221184, 196608, 32712);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                tj2 tj2Var = (tj2) obj8;
                fta ftaVar = (fta) obj10;
                ut5 ut5Var = (ut5) obj9;
                String str = (String) obj7;
                e4a e4aVar = (e4a) obj6;
                vt5 vt5Var = (vt5) obj5;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    String strD0 = ual.d0(R.string.profile_your_lists, uu5Var2);
                    jw6 jw6VarG = wj7.G();
                    boolean zQ = k2a.q(e4aVar, "profile_your_lists");
                    boolean zI = uu5Var2.i(tj2Var);
                    Object objT = uu5Var2.T();
                    if (zI || objT == obj4) {
                        objT = new wsa(tj2Var, (byte) 4);
                        uu5Var2.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    if (ftaVar.e) {
                        uu5Var2.i0(1934556002);
                        uu5Var2.r(false);
                        et5Var = null;
                    } else {
                        uu5Var2.i0(1934437675);
                        boolean zG = uu5Var2.g(ut5Var) | uu5Var2.g(str);
                        Object objT2 = uu5Var2.T();
                        if (zG || objT2 == obj4) {
                            objT2 = new ysa(ut5Var, str, (byte) 1);
                            uu5Var2.t0(objT2);
                        }
                        et5Var = (et5) objT2;
                        uu5Var2.r(false);
                    }
                    vbb.c(strD0, jw6VarG, zQ, et5Var2, et5Var, null, ul8.N(-1766735249, new nd9((Object) ftaVar, (Object) vt5Var, (Object) str, (byte) 14), uu5Var2), uu5Var2, 1572864, 32);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                e4a e4aVar2 = (e4a) obj8;
                tj2 tj2Var2 = (tj2) obj10;
                e4a e4aVar3 = (e4a) obj9;
                pxa pxaVar = (pxa) obj7;
                e4a e4aVar4 = (e4a) obj6;
                e4a e4aVar5 = (e4a) obj5;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String strD1 = ual.d0(R.string.profile_your_lists, uu5Var3);
                    jw6 jw6VarG2 = wj7.G();
                    boolean zG2 = uu5Var3.g(e4aVar2);
                    Object objT3 = uu5Var3.T();
                    if (zG2 || objT3 == obj4) {
                        objT3 = new my9(e4aVar2, (byte) 18);
                        uu5Var3.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    Boolean boolValueOf = Boolean.valueOf(!((Set) e4aVar3.getValue()).contains("profile_your_lists"));
                    boolean zI2 = uu5Var3.i(tj2Var2);
                    Object objT4 = uu5Var3.T();
                    if (zI2 || objT4 == obj4) {
                        objT4 = new wsa(tj2Var2, (byte) 11);
                        uu5Var3.t0(objT4);
                    }
                    x0e.b(strD1, null, jw6VarG2, null, et5Var3, null, null, boolValueOf, (et5) objT4, 0.0f, uu5Var3, 0, 0, 1258);
                    hz1.h(!((Set) e4aVar3.getValue()).contains("profile_your_lists"), null, ul8.N(1951877411, new qa0((Object) pxaVar, (Object) e4aVar4, (Object) e4aVar5, (byte) 19), uu5Var3), uu5Var3, 384);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                pxa pxaVar2 = (pxa) obj10;
                gt5 gt5Var2 = (gt5) obj8;
                e4a e4aVar6 = (e4a) obj9;
                e4a e4aVar7 = (e4a) obj7;
                e4a e4aVar8 = (e4a) obj6;
                e4a e4aVar9 = (e4a) obj5;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, pr9Var);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    List listQ1 = ql2.q1(pxaVar2.D, 6);
                    ut5 ut5Var2 = (ut5) e4aVar6.getValue();
                    ut5 ut5Var3 = (ut5) e4aVar7.getValue();
                    Object objT5 = uu5Var4.T();
                    if (objT5 == obj4) {
                        objT5 = new j15(e4aVar8, e4aVar9, (byte) 11);
                        uu5Var4.t0(objT5);
                    }
                    lyb.l(listQ1, ut5Var2, ut5Var3, gt5Var2, null, (gt5) objT5, true, uu5Var4, 1769472);
                    bvc.s(pr9Var, 20.0f, uu5Var4, true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                et5 et5Var4 = (et5) obj10;
                gt5 gt5Var3 = (gt5) obj8;
                gt5 gt5Var4 = (gt5) obj9;
                pxa pxaVar3 = (pxa) obj7;
                e4a e4aVar10 = (e4a) obj6;
                e4a e4aVar11 = (e4a) obj5;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
                    int iHashCode2 = Long.hashCode(uu5Var5.U);
                    scb scbVarM2 = uu5Var5.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var5, pr9Var);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, bo2VarA2);
                    tl8.P(akd.x, uu5Var5, scbVarM2);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF1);
                    s1b s1bVarL = leg.L(2, 16.0f);
                    ee0 ee0Var = new ee0(12.0f, true, new ds());
                    boolean zG3 = uu5Var5.g(pxaVar3) | uu5Var5.g(et5Var4) | uu5Var5.g(e4aVar10) | uu5Var5.g(e4aVar11) | uu5Var5.g(gt5Var3) | uu5Var5.g(gt5Var4);
                    Object objT6 = uu5Var5.T();
                    if (zG3 || objT6 == obj4) {
                        Object t9Var = new t9((Object) pxaVar3, (Object) et5Var4, (Object) e4aVar10, (Object) e4aVar11, (Object) gt5Var3, (Object) gt5Var4, (byte) 11);
                        uu5Var5.t0(t9Var);
                        objT6 = t9Var;
                    }
                    gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT6, uu5Var5, 24960, 0, 1003);
                    bvc.s(pr9Var, 20.0f, uu5Var5, true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                v2 v2Var = (v2) obj8;
                et5 et5Var5 = (et5) obj10;
                l8g l8gVar = (l8g) obj9;
                a6a a6aVar = (a6a) obj7;
                y9h y9hVar = (y9h) obj6;
                zd9 zd9Var = (zd9) obj5;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    sr9 sr9VarG0 = leg.G0(pr9Var, 16.0f, 8.0f);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var6, 0);
                    int iHashCode3 = Long.hashCode(uu5Var6.U);
                    scb scbVarM3 = uu5Var6.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var6, sr9VarG0);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, bo2VarA3);
                    tl8.P(akd.x, uu5Var6, scbVarM3);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF2);
                    String strI = d8g.i(y9hVar, zd9Var, uu5Var6);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strI, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(zk4Var)).b.h, uu5Var6, 1572864, 0, 131006);
                    r4h.b(h9g.t(v2Var.b(), uu5Var6), null, ((pl8) uu5Var6.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(zk4Var)).b.k, uu5Var6, 0, 0, 131066);
                    uu5Var6.r(true);
                    t8g t8gVar = (t8g) uu5Var6.k(w8g.a);
                    u56 u56Var = new u56(h9g.n(uu5Var6) ? h9g.j : h9g.i);
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    s1b s1bVar = new s1b(16.0f, 8.0f, 16.0f, 16.0f);
                    float f = h9g.h;
                    ee0 ee0Var2 = new ee0(f, true, new ds());
                    ee0 ee0Var3 = new ee0(f, true, new ds());
                    boolean zG4 = uu5Var6.g(v2Var) | uu5Var6.g(t8gVar) | uu5Var6.g(et5Var5) | uu5Var6.g(l8gVar) | uu5Var6.i(a6aVar);
                    Object objT7 = uu5Var6.T();
                    if (zG4 || objT7 == obj4) {
                        objT7 = new p9(v2Var, t8gVar, et5Var5, l8gVar, a6aVar);
                        uu5Var6.t0(objT7);
                    }
                    jn4.n(u56Var, sr9VarF, null, s1bVar, ee0Var3, ee0Var2, null, false, null, null, (gt5) objT7, uu5Var6, 48, 1940);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                aca acaVar = (aca) obj8;
                String str2 = (String) obj10;
                Boolean bool = (Boolean) obj9;
                String str3 = (String) obj7;
                ftg ftgVar = (ftg) obj6;
                ftg ftgVar2 = (ftg) obj5;
                ujc ujcVar = (ujc) obj;
                fob fobVar = (fob) obj2;
                ujcVar.getClass();
                fobVar.getClass();
                if (fobVar == fob.SHOULD_BE_MARKED_SYNCED) {
                    ((u54) acaVar.f).a(str2, bool);
                }
                acaVar.n(fobVar, str3, new o69((Object) ftgVar, (byte) 22), new ly9((Object) ftgVar2, (Object) ujcVar, (byte) 14));
                return woiVar;
            case 7:
                aca acaVar2 = (aca) obj8;
                wag wagVar = (wag) obj10;
                kob kobVar = (kob) obj9;
                String str4 = (String) obj7;
                ut5 ut5Var4 = (ut5) obj6;
                ut5 ut5Var5 = (ut5) obj5;
                ujc ujcVar2 = (ujc) obj;
                fob fobVar2 = (fob) obj2;
                ujcVar2.getClass();
                fobVar2.getClass();
                if (fobVar2 == fob.SHOULD_BE_MARKED_SYNCED) {
                    ((vg1) acaVar2.d).h(((k90) acaVar2.b).k, wagVar, false, kobVar);
                }
                acaVar2.n(fobVar2, str4, new xva(ut5Var4, wagVar, (byte) 5), new zi9(ut5Var5, wagVar, ujcVar2, (byte) 12));
                return woiVar;
            case 8:
                ome omeVar = (ome) obj10;
                final mx6 mx6Var2 = (mx6) obj9;
                gt5 gt5Var5 = (gt5) obj8;
                final dz1 dz1Var = (dz1) obj7;
                final Map map = (Map) obj6;
                final ut5 ut5Var6 = (ut5) obj5;
                ao1 ao1Var2 = (ao1) obj;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ao1Var2.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= uu5Var7.g(ao1Var2) ? 4 : 2;
                }
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    bz1 bz1Var = omeVar.e;
                    int i = omeVar.d;
                    float f2 = bz1Var.q;
                    final float fMin = Math.min(((1080.0f / f2) * ((ao1Var2.b() - 16.0f) + 0.0f)) + 0.0f, (ao1Var2.c() * 0.82f) + 0.0f);
                    final float f3 = ((f2 / 1080.0f) * fMin) + 0.0f;
                    uu5Var7.f0(-1688934606, Integer.valueOf(((k0) mx6Var2).b()));
                    boolean zG5 = uu5Var7.g(mx6Var2);
                    Object objT8 = uu5Var7.T();
                    Object obj11 = objT8;
                    if (zG5 || objT8 == obj4) {
                        Object z7cVar = new z7c(mx6Var2, (byte) 5);
                        uu5Var7.t0(z7cVar);
                        obj11 = z7cVar;
                    }
                    qx3 qx3VarB = w2b.b(i, (et5) obj11, uu5Var7, 0, 2);
                    uu5Var7.r(false);
                    e4a e4aVarN = tl8.N(Integer.valueOf(i), uu5Var7);
                    boolean zG6 = uu5Var7.g(qx3VarB) | uu5Var7.g(e4aVarN) | uu5Var7.g(gt5Var5);
                    Object objT9 = uu5Var7.T();
                    ja3 ja3Var = null;
                    if (zG6 || objT9 == obj4) {
                        objT9 = new a75(qx3VarB, gt5Var5, e4aVarN, ja3Var, (byte) 2);
                        qx3Var = qx3VarB;
                        uu5Var7.t0(objT9);
                    } else {
                        qx3Var = qx3VarB;
                    }
                    jn4.h((ut5) objT9, uu5Var7, qx3Var);
                    Integer numValueOf = Integer.valueOf(i);
                    boolean zG7 = uu5Var7.g(qx3Var) | uu5Var7.g(omeVar);
                    Object objT10 = uu5Var7.T();
                    Object obj12 = objT10;
                    if (zG7 || objT10 == obj4) {
                        Object sbeVar = new sbe((byte) 11, ja3Var, (Object) qx3Var, (Object) omeVar);
                        uu5Var7.t0(sbeVar);
                        obj12 = sbeVar;
                    }
                    jn4.h((ut5) obj12, uu5Var7, numValueOf);
                    float fC = (((ao1Var2.c() - fMin) + 0.0f) / 2.0f) + 0.0f;
                    final qx3 qx3Var3 = qx3Var;
                    e77.d(qx3Var3, ttf.d(pr9Var, 1.0f), leg.L(2, fC), new v1b(fMin), 0, Math.max(16.0f, (fC - ((0.060000002f * fMin) + 0.0f)) + 0.0f + 2.0f + 0.0f), xe8.E, null, false, null, null, null, null, null, ul8.N(903451423, new wt5() { // from class: xme
                        @Override // defpackage.wt5
                        public final Object n(Object obj13, Object obj14, Object obj15, Object obj16) {
                            int iIntValue8 = ((Integer) obj14).intValue();
                            uu5 uu5Var8 = (uu5) obj15;
                            int iIntValue9 = ((Integer) obj16).intValue();
                            ((l2b) obj13).getClass();
                            if ((iIntValue9 & 48) == 0) {
                                iIntValue9 |= uu5Var8.e(iIntValue8) ? 32 : 16;
                            }
                            boolean zY = uu5Var8.Y(iIntValue9 & 1, (iIntValue9 & 145) != 144);
                            woi woiVar2 = woi.a;
                            if (!zY) {
                                uu5Var8.b0();
                                return woiVar2;
                            }
                            vke vkeVar = (vke) ql2.N0(iIntValue8, mx6Var2);
                            if (vkeVar == null) {
                                return woiVar2;
                            }
                            qx3 qx3Var4 = qx3Var3;
                            int i2 = iIntValue9 & 112;
                            boolean zG8 = uu5Var8.g(qx3Var4) | (i2 == 32);
                            Object objT11 = uu5Var8.T();
                            jy1 jy1Var = a13.a;
                            if (zG8 || objT11 == jy1Var) {
                                objT11 = new ra(qx3Var4, iIntValue8, (byte) 8);
                                uu5Var8.t0(objT11);
                            }
                            sr9 sr9VarZ = ick.Z(pr9.q, (gt5) objT11);
                            Map map2 = map;
                            boolean zI3 = uu5Var8.i(map2) | (i2 == 32);
                            Object objT12 = uu5Var8.T();
                            if (zI3 || objT12 == jy1Var) {
                                objT12 = new xk(map2, iIntValue8, (byte) 7);
                                uu5Var8.t0(objT12);
                            }
                            ut5 ut5Var7 = (ut5) objT12;
                            ut5 ut5Var8 = ut5Var6;
                            boolean zG9 = uu5Var8.g(ut5Var8) | (i2 == 32);
                            Object objT13 = uu5Var8.T();
                            if (zG9 || objT13 == jy1Var) {
                                objT13 = new g6e(ut5Var8, iIntValue8, (byte) 1);
                                uu5Var8.t0(objT13);
                            }
                            q6e.a(vkeVar, dz1Var, fMin, f3, ut5Var7, (gt5) objT13, sr9VarZ, uu5Var8, 0);
                            return woiVar2;
                        }
                    }, uu5Var7), uu5Var7, 1572912, 196608, 32656);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 9:
                List list = (List) obj10;
                e4a e4aVar12 = (e4a) obj9;
                String str5 = (String) obj7;
                String str6 = (String) obj6;
                String str7 = (String) obj5;
                gt5 gt5Var6 = (gt5) obj8;
                do2 do2Var = (do2) obj;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                do2Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= uu5Var8.g(do2Var) ? 4 : 2;
                }
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    a7e.h0(0, uu5Var8, ual.d0(R.string.share_card_screen_passage, uu5Var8));
                    sr9 sr9VarJ0 = leg.J0(do2Var.b(1.0f, pr9Var, false), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                    ee0 ee0Var4 = new ee0(4.0f, true, new ds());
                    boolean zI3 = uu5Var8.i(list) | uu5Var8.g(e4aVar12) | uu5Var8.g(str5);
                    Object objT11 = uu5Var8.T();
                    if (zI3 || objT11 == obj4) {
                        objT11 = new qxb((Object) list, (Object) e4aVar12, (Object) str5, (byte) 18);
                        uu5Var8.t0(objT11);
                    }
                    gk7.b(sr9VarJ0, null, null, ee0Var4, null, null, false, null, null, (gt5) objT11, uu5Var8, 24576, 0, 1006);
                    sr9 sr9VarG1 = leg.G0(ttf.f(pr9Var, 1.0f), 24.0f, 12.0f);
                    xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var8, 54);
                    int iHashCode4 = Long.hashCode(uu5Var8.U);
                    scb scbVarM4 = uu5Var8.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var8, sr9VarG1);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, xhdVarA);
                    tl8.P(akd.x, uu5Var8, scbVarM4);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var8);
                    tl8.P(akd.w, uu5Var8, sr9VarF3);
                    String strE0 = ual.e0(R.string.share_card_screen_passage_count, new Object[]{Integer.valueOf(str6 != null ? str6.length() : 0), 280}, uu5Var8);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strE0, new xj7(1.0f, true), ((pl8) uu5Var8.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var8.k(zk4Var2)).b.m, uu5Var8, 0, 0, 131064);
                    if (str7 == null && str6 == null) {
                        uu5Var8.i0(-1373959601);
                        uu5Var8.r(false);
                    } else {
                        uu5Var8.i0(-1374066272);
                        boolean zG8 = uu5Var8.g(gt5Var6);
                        Object objT12 = uu5Var8.T();
                        if (zG8 || objT12 == obj4) {
                            objT12 = new gyd(gt5Var6, (byte) 14);
                            uu5Var8.t0(objT12);
                        }
                        rpe.y((et5) objT12, null, false, null, null, null, dok.t0, uu5Var8, 805306368, 510);
                        uu5Var8.r(false);
                    }
                    boolean zG9 = uu5Var8.g(gt5Var6) | uu5Var8.g(str6);
                    Object objT13 = uu5Var8.T();
                    if (zG9 || objT13 == obj4) {
                        objT13 = new hn4((byte) 10, gt5Var6, str6);
                        uu5Var8.t0(objT13);
                    }
                    rpe.j((et5) objT13, null, str6 != null, null, null, null, null, null, null, dok.u0, uu5Var8, 805306368, 506);
                    uu5Var8.r(true);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 10:
                return a(obj, obj2, obj3);
            case 11:
                return c(obj, obj2, obj3);
            case 12:
                cz2 cz2Var = (cz2) obj8;
                k9g k9gVar = (k9g) obj10;
                cn2 cn2Var = (cn2) obj9;
                String str8 = (String) obj7;
                String str9 = (String) obj6;
                ut5 ut5Var7 = (ut5) obj5;
                do2 do2Var2 = (do2) obj;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                do2Var2.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= uu5Var9.g(do2Var2) ? 4 : 2;
                }
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    dq4.a(leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2), jn4.g, null, xe8.E, 0, 0, ul8.N(-2113673445, new tg0(k9gVar, cn2Var, str8, str9, ut5Var7), uu5Var9), uu5Var9, 1575984, 52);
                    uu5Var9.i0(-844015371);
                    uu5Var9.r(false);
                    cz2Var.g(do2Var2, uu5Var9, Integer.valueOf(iIntValue9 & 14));
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            default:
                String str10 = (String) obj10;
                cpd cpdVar = (cpd) obj9;
                final gt5 gt5Var7 = (gt5) obj8;
                String str11 = (String) obj7;
                nk8 nk8Var = (nk8) obj6;
                String str12 = (String) obj5;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    boolean z = cpdVar == cpd.q;
                    boolean zG10 = uu5Var10.g(gt5Var7);
                    Object objT14 = uu5Var10.T();
                    if (zG10 || objT14 == obj4) {
                        final boolean z2 = false ? 1 : 0;
                        objT14 = new et5() { // from class: h1j
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b3 = z2;
                                woi woiVar2 = woi.a;
                                gt5 gt5Var8 = gt5Var7;
                                switch (b3) {
                                    case 0:
                                        gt5Var8.j(cpd.q);
                                        break;
                                    case 1:
                                        gt5Var8.j(cpd.t);
                                        break;
                                    default:
                                        gt5Var8.j(cpd.u);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var10.t0(objT14);
                    }
                    c2i.e(str10, z, false, (et5) objT14, uu5Var10, 0, 4);
                    boolean z3 = cpdVar == cpd.t;
                    boolean z4 = nk8Var.d;
                    boolean zG11 = uu5Var10.g(gt5Var7);
                    Object objT15 = uu5Var10.T();
                    if (zG11 || objT15 == obj4) {
                        final boolean z5 = true ? 1 : 0;
                        objT15 = new et5() { // from class: h1j
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b3 = z5;
                                woi woiVar2 = woi.a;
                                gt5 gt5Var8 = gt5Var7;
                                switch (b3) {
                                    case 0:
                                        gt5Var8.j(cpd.q);
                                        break;
                                    case 1:
                                        gt5Var8.j(cpd.t);
                                        break;
                                    default:
                                        gt5Var8.j(cpd.u);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var10.t0(objT15);
                    }
                    c2i.e(str11, z3, z4, (et5) objT15, uu5Var10, 0, 0);
                    boolean z6 = cpdVar == cpd.u;
                    boolean zG12 = uu5Var10.g(gt5Var7);
                    Object objT16 = uu5Var10.T();
                    if (zG12 || objT16 == obj4) {
                        objT16 = new et5() { // from class: h1j
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b3 = b2;
                                woi woiVar2 = woi.a;
                                gt5 gt5Var8 = gt5Var7;
                                switch (b3) {
                                    case 0:
                                        gt5Var8.j(cpd.q);
                                        break;
                                    case 1:
                                        gt5Var8.j(cpd.t);
                                        break;
                                    default:
                                        gt5Var8.j(cpd.u);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var10.t0(objT16);
                    }
                    c2i.e(str12, z6, false, (et5) objT16, uu5Var10, 0, 4);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ mi9(Object obj, gt5 gt5Var, Object obj2, Object obj3, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = gt5Var;
        this.v = obj2;
        this.w = obj3;
        this.x = e4aVar;
        this.y = e4aVar2;
    }

    public /* synthetic */ mi9(Object obj, Object obj2, gt5 gt5Var, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = gt5Var;
        this.w = obj3;
        this.x = obj4;
        this.y = obj5;
    }

    public /* synthetic */ mi9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
    }

    public /* synthetic */ mi9(List list, e4a e4aVar, String str, String str2, String str3, gt5 gt5Var) {
        this.q = (byte) 9;
        this.u = list;
        this.v = e4aVar;
        this.w = str;
        this.x = str2;
        this.y = str3;
        this.t = gt5Var;
    }
}
