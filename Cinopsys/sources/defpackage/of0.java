package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class of0 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ float t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ of0(ut5 ut5Var, float f, xqe xqeVar, cz2 cz2Var, et5 et5Var, hc3 hc3Var, boolean z, cz2 cz2Var2) {
        this.x = ut5Var;
        this.t = f;
        this.y = xqeVar;
        this.u = cz2Var;
        this.v = et5Var;
        this.z = hc3Var;
        this.w = z;
        this.A = cz2Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        cz2 cz2Var = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        switch (b) {
            case 0:
                String str = (String) obj3;
                mg0 mg0Var = (mg0) obj6;
                dw6 dw6Var = (dw6) obj5;
                e4a e4aVar = (e4a) obj4;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    float f = this.t;
                    cz2 cz2VarN = ul8.N(1601570166, new pf0(f, false ? 1 : 0), uu5Var);
                    cz2 cz2VarN2 = ul8.N(957874424, new a6(this.v, (byte) 3), uu5Var);
                    cz2 cz2VarN3 = ul8.N(2108358753, new qf0(f, str, mg0Var, dw6Var, e4aVar), uu5Var);
                    s1b s1bVar = nqh.a;
                    v60.b(cz2VarN, null, cz2VarN2, cz2VarN3, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(sl8.a)).a.n, uu5Var, 62), uu5Var), null, uu5Var, 3462, 434);
                    if (this.w) {
                        bvc.r(uu5Var, -1492419814, 6, cz2Var, uu5Var);
                    } else {
                        uu5Var.i0(979633712);
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                }
                break;
            case 1:
                ut5 ut5Var = (ut5) obj3;
                xqe xqeVar = (xqe) obj6;
                hc3 hc3Var = (hc3) obj5;
                cz2 cz2Var2 = (cz2) obj4;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarZ = ick.Z(h8e.A0(ttf.f(pr9Var, 1.0f), (e9k) ut5Var.p(uu5Var2, 0)), new gf(this.t, (byte) 12));
                    int i = uqe.a;
                    sr9 sr9VarZ2 = ick.Z(sr9VarZ, new mm1(xqeVar, (byte) 2));
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarZ2);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    if (cz2Var != null) {
                        uu5Var2.i0(-444181086);
                        String strA = bv3.A(R.string.m3c_bottom_sheet_collapse_description, uu5Var2);
                        String strA2 = bv3.A(R.string.m3c_bottom_sheet_dismiss_description, uu5Var2);
                        String strA3 = bv3.A(R.string.m3c_bottom_sheet_expand_description, uu5Var2);
                        boolean zG = uu5Var2.g(xqeVar);
                        et5 et5Var = this.v;
                        boolean zG2 = zG | uu5Var2.g(et5Var) | uu5Var2.i(hc3Var);
                        Object objT = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        Object obj7 = objT;
                        if (zG2 || objT == jy1Var) {
                            hm1 hm1Var = new hm1(xqeVar, et5Var, hc3Var, (byte) 0);
                            uu5Var2.t0(hm1Var);
                            obj7 = hm1Var;
                        }
                        sr9 sr9VarQ = ayc.q(pr9Var, false, null, null, (et5) obj7, 15);
                        boolean z2 = this.w;
                        boolean zH = uu5Var2.h(z2) | uu5Var2.g(xqeVar) | uu5Var2.g(strA2) | uu5Var2.g(et5Var) | uu5Var2.g(strA3) | uu5Var2.i(hc3Var) | uu5Var2.g(strA);
                        Object objT2 = uu5Var2.T();
                        Object obj8 = objT2;
                        if (zH || objT2 == jy1Var) {
                            rh1 rh1Var = new rh1(z2, xqeVar, strA2, strA3, strA, et5Var, hc3Var);
                            uu5Var2.t0(rh1Var);
                            obj8 = rh1Var;
                        }
                        z = true;
                        uqe.a(a8e.b(sr9VarQ, true, (gt5) obj8), cz2Var, uu5Var2, 0);
                        uu5Var2.r(false);
                    } else {
                        z = true;
                        uu5Var2.i0(-441815104);
                        uu5Var2.r(false);
                    }
                    cz2Var2.g(do2.a, uu5Var2, 6);
                    uu5Var2.r(z);
                }
                break;
            default:
                ea6 ea6Var = (ea6) obj6;
                ArrayList arrayList = (ArrayList) obj5;
                qx3 qx3Var = (qx3) obj4;
                String str2 = (String) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    m26.e(ea6Var, (yqd) arrayList.get(((c4b) qx3Var.e.u).h()), ul8.N(-1373682984, new f0g(this.w, this.u, str2, this.t, this.v), uu5Var3), uu5Var3, 384);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ of0(ea6 ea6Var, ArrayList arrayList, qx3 qx3Var, boolean z, cz2 cz2Var, String str, float f, et5 et5Var) {
        this.y = ea6Var;
        this.z = arrayList;
        this.A = qx3Var;
        this.w = z;
        this.u = cz2Var;
        this.x = str;
        this.t = f;
        this.v = et5Var;
    }

    public /* synthetic */ of0(boolean z, cz2 cz2Var, float f, et5 et5Var, String str, mg0 mg0Var, dw6 dw6Var, e4a e4aVar) {
        this.w = z;
        this.u = cz2Var;
        this.t = f;
        this.v = et5Var;
        this.x = str;
        this.y = mg0Var;
        this.z = dw6Var;
        this.A = e4aVar;
    }
}
