package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class usa implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ usa(tj2 tj2Var, fta ftaVar, gt5 gt5Var, String str, e4a e4aVar, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var2, wt5 wt5Var) {
        this.t = tj2Var;
        this.u = ftaVar;
        this.z = gt5Var;
        this.v = str;
        this.w = e4aVar;
        this.x = ut5Var;
        this.y = ut5Var2;
        this.A = gt5Var2;
        this.B = wt5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v0, types: [et5] */
    /* JADX WARN: Type inference failed for: r33v1, types: [java.lang.String] */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        et5 et5Var;
        uu5 uu5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        Object obj4 = null;
        Object obj5 = this.v;
        Object obj6 = this.z;
        Object obj7 = this.B;
        Object obj8 = this.y;
        Object obj9 = this.x;
        Object obj10 = this.u;
        Object obj11 = this.A;
        e4a e4aVar = this.w;
        Object obj12 = this.t;
        switch (b) {
            case 0:
                tj2 tj2Var = (tj2) obj12;
                fta ftaVar = (fta) obj10;
                ut5 ut5Var = (ut5) obj9;
                String str = (String) obj5;
                ut5 ut5Var2 = (ut5) obj8;
                ut5 ut5Var3 = (ut5) obj6;
                e4a e4aVar2 = (e4a) obj11;
                e4a e4aVar3 = (e4a) obj7;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strD0 = ual.d0(R.string.collection, uu5Var2);
                    jw6 jw6VarG = wj7.G();
                    boolean zQ = k2a.q(e4aVar, "profile_collection");
                    boolean zI = uu5Var2.i(tj2Var);
                    Object objT = uu5Var2.T();
                    if (zI || objT == jy1Var) {
                        objT = new wsa(tj2Var, (byte) 6);
                        uu5Var2.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    if (ftaVar.f) {
                        uu5Var2.i0(882968198);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(882851793);
                        boolean zG = uu5Var2.g(ut5Var) | uu5Var2.g(str);
                        Object objT2 = uu5Var2.T();
                        if (zG || objT2 == jy1Var) {
                            objT2 = new ysa(ut5Var, str, (byte) 2);
                            uu5Var2.t0(objT2);
                        }
                        obj4 = (et5) objT2;
                        uu5Var2.r(false);
                    }
                    vbb.c(strD0, jw6VarG, zQ, et5Var2, obj4, null, ul8.N(-949759381, new kz0(ftaVar, ut5Var2, ut5Var3, e4aVar2, e4aVar3, (byte) 24), uu5Var2), uu5Var2, 1572864, 32);
                }
                break;
            case 1:
                tj2 tj2Var2 = (tj2) obj12;
                fta ftaVar2 = (fta) obj10;
                gt5 gt5Var = (gt5) obj6;
                String str2 = (String) obj5;
                ut5 ut5Var4 = (ut5) obj9;
                ut5 ut5Var5 = (ut5) obj8;
                gt5 gt5Var2 = (gt5) obj11;
                wt5 wt5Var = (wt5) obj7;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    String strD1 = ual.d0(R.string.ratings, uu5Var3);
                    jw6 jw6VarT0 = a7e.T0();
                    boolean zQ2 = k2a.q(e4aVar, "profile_ratings");
                    boolean zI2 = uu5Var3.i(tj2Var2);
                    Object objT3 = uu5Var3.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new wsa(tj2Var2, (byte) 3);
                        uu5Var3.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    if (ftaVar2.h) {
                        uu5Var3.i0(-2075371483);
                        uu5Var3.r(false);
                        et5Var = null;
                    } else {
                        uu5Var3.i0(-2075490771);
                        boolean zG2 = uu5Var3.g(gt5Var) | uu5Var3.g(str2);
                        Object objT4 = uu5Var3.T();
                        if (zG2 || objT4 == jy1Var) {
                            objT4 = new hn4((byte) 3, gt5Var, str2);
                            uu5Var3.t0(objT4);
                        }
                        uu5Var3.r(false);
                        et5Var = (et5) objT4;
                    }
                    Integer num = ftaVar2.t;
                    vbb.c(strD1, jw6VarT0, zQ2, et5Var3, et5Var, num != null ? x7g.d(num.intValue()) : null, ul8.N(-1154003348, new kz0(ftaVar2, ut5Var4, ut5Var5, gt5Var2, wt5Var, (byte) 23), uu5Var3), uu5Var3, 1572864, 0);
                }
                break;
            case 2:
                gt5 gt5Var3 = (gt5) obj10;
                tj2 tj2Var3 = (tj2) obj12;
                pxa pxaVar = (pxa) obj9;
                gt5 gt5Var4 = (gt5) obj8;
                e4a e4aVar4 = (e4a) obj11;
                e4a e4aVar5 = (e4a) obj7;
                e4a e4aVar6 = (e4a) obj6;
                e4a e4aVar7 = (e4a) obj5;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var4.b0();
                } else {
                    String strD2 = ual.d0(R.string.favourites, uu5Var4);
                    jw6 jw6VarS = gq4.S();
                    boolean zG3 = uu5Var4.g(gt5Var3);
                    Object objT5 = uu5Var4.T();
                    if (zG3 || objT5 == jy1Var) {
                        objT5 = new py9(gt5Var3, (byte) 14);
                        uu5Var4.t0(objT5);
                    }
                    et5 et5Var4 = (et5) objT5;
                    Boolean boolValueOf = Boolean.valueOf(!((Set) e4aVar.getValue()).contains("profile_favourites"));
                    boolean zI3 = uu5Var4.i(tj2Var3);
                    Object objT6 = uu5Var4.T();
                    if (zI3 || objT6 == jy1Var) {
                        objT6 = new wsa(tj2Var3, (byte) 13);
                        uu5Var4.t0(objT6);
                    }
                    x0e.b(strD2, null, jw6VarS, null, et5Var4, null, null, boolValueOf, (et5) objT6, 0.0f, uu5Var4, 0, 0, 1258);
                    hz1.h(!((Set) e4aVar.getValue()).contains("profile_favourites"), null, ul8.N(1935276577, new mi9((Object) pxaVar, gt5Var4, (Object) e4aVar4, (Object) e4aVar5, e4aVar6, e4aVar7, (byte) 3), uu5Var4), uu5Var4, 384);
                }
                break;
            default:
                pxa pxaVar2 = (pxa) obj12;
                e4a e4aVar8 = (e4a) obj11;
                gt5 gt5Var5 = (gt5) obj10;
                qnc qncVar = (qnc) obj9;
                hc3 hc3Var = (hc3) obj8;
                e4a e4aVar9 = (e4a) obj7;
                e4a e4aVar10 = (e4a) obj6;
                e4a e4aVar11 = (e4a) obj5;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    uu5Var5.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var5, pr9Var);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(ci7.l0);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, bo2VarA);
                    tl8.P(akd.x, uu5Var5, scbVarM);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF0);
                    if (pxaVar2.t0 && ((k0) pxaVar2.s0).isEmpty()) {
                        uu5Var5.i0(-487578868);
                        n7b.i(0, uu5Var5, null);
                        uu5Var5.r(false);
                        uu5Var = uu5Var5;
                    } else {
                        uu5Var5.i0(-487383599);
                        mx6 mx6Var = pxaVar2.s0;
                        boolean zG4 = uu5Var5.g(e4aVar);
                        Object objT7 = uu5Var5.T();
                        if (zG4 || objT7 == jy1Var) {
                            objT7 = new ixa(e4aVar, (byte) 0);
                            uu5Var5.t0(objT7);
                        }
                        gt5 gt5Var6 = (gt5) objT7;
                        boolean zG5 = uu5Var5.g(e4aVar8);
                        Object objT8 = uu5Var5.T();
                        if (zG5 || objT8 == jy1Var) {
                            objT8 = new ixa(e4aVar8, (byte) 1);
                            uu5Var5.t0(objT8);
                        }
                        gt5 gt5Var7 = (gt5) objT8;
                        wt5 wt5Var2 = (wt5) e4aVar9.getValue();
                        boolean zI4 = uu5Var5.i(hc3Var) | uu5Var5.i(qncVar);
                        Object objT9 = uu5Var5.T();
                        if (zI4 || objT9 == jy1Var) {
                            objT9 = new ps5(e4aVar10, hc3Var, e4aVar11, qncVar, (byte) 1);
                            uu5Var5.t0(objT9);
                        }
                        lt4.e(mx6Var, gt5Var6, gt5Var7, wt5Var2, gt5Var5, null, (gt5) objT9, uu5Var5, 0);
                        uu5Var = uu5Var5;
                        uu5Var.r(false);
                    }
                    bvc.s(pr9Var, 20.0f, uu5Var, true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ usa(tj2 tj2Var, fta ftaVar, ut5 ut5Var, String str, e4a e4aVar, ut5 ut5Var2, ut5 ut5Var3, e4a e4aVar2, e4a e4aVar3) {
        this.t = tj2Var;
        this.u = ftaVar;
        this.x = ut5Var;
        this.v = str;
        this.w = e4aVar;
        this.y = ut5Var2;
        this.z = ut5Var3;
        this.A = e4aVar2;
        this.B = e4aVar3;
    }

    public /* synthetic */ usa(gt5 gt5Var, tj2 tj2Var, e4a e4aVar, pxa pxaVar, gt5 gt5Var2, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4, e4a e4aVar5) {
        this.u = gt5Var;
        this.t = tj2Var;
        this.w = e4aVar;
        this.x = pxaVar;
        this.y = gt5Var2;
        this.A = e4aVar2;
        this.B = e4aVar3;
        this.z = e4aVar4;
        this.v = e4aVar5;
    }

    public /* synthetic */ usa(pxa pxaVar, e4a e4aVar, e4a e4aVar2, gt5 gt5Var, qnc qncVar, hc3 hc3Var, e4a e4aVar3, e4a e4aVar4, e4a e4aVar5) {
        this.t = pxaVar;
        this.w = e4aVar;
        this.A = e4aVar2;
        this.u = gt5Var;
        this.x = qncVar;
        this.y = hc3Var;
        this.B = e4aVar3;
        this.z = e4aVar4;
        this.v = e4aVar5;
    }
}
