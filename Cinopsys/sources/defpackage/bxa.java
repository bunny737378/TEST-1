package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bxa implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ bxa(gt5 gt5Var, w04 w04Var, eu0 eu0Var, String str, sr9 sr9Var, e4a e4aVar, cz2 cz2Var) {
        this.q = (byte) 2;
        this.w = gt5Var;
        this.x = w04Var;
        this.u = eu0Var;
        this.y = str;
        this.z = sr9Var;
        this.t = e4aVar;
        this.v = cz2Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        Object obj4 = this.v;
        Object obj5 = this.z;
        Object obj6 = this.y;
        Object obj7 = this.w;
        Object obj8 = this.t;
        Object obj9 = this.u;
        Object obj10 = this.x;
        switch (b) {
            case 0:
                et5 et5Var = (et5) obj10;
                tj2 tj2Var = (tj2) obj9;
                e4a e4aVar = (e4a) obj8;
                gt5 gt5Var = (gt5) obj7;
                gt5 gt5Var2 = (gt5) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                pxa pxaVar = (pxa) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String strD0 = ual.d0(R.string.comments, uu5Var);
                    jw6 jw6VarE0 = yy1.e0();
                    boolean zG = uu5Var.g(et5Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new ga(et5Var, (byte) 25);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    Boolean boolValueOf = Boolean.valueOf(!((Set) e4aVar.getValue()).contains("profile_comments"));
                    boolean zI = uu5Var.i(tj2Var);
                    Object objT2 = uu5Var.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new wsa(tj2Var, (byte) 10);
                        uu5Var.t0(objT2);
                    }
                    x0e.b(strD0, null, jw6VarE0, null, et5Var2, null, null, boolValueOf, (et5) objT2, 0.0f, uu5Var, 0, 0, 1258);
                    hz1.h(!((Set) e4aVar.getValue()).contains("profile_comments"), null, ul8.N(1968478245, new vh((Object) gt5Var, (Object) gt5Var2, (Object) gt5Var3, (Object) pxaVar, (byte) 24), uu5Var), uu5Var, 384);
                }
                break;
            case 1:
                e4a e4aVar2 = (e4a) obj8;
                tj2 tj2Var2 = (tj2) obj9;
                e4a e4aVar3 = (e4a) obj10;
                pxa pxaVar2 = (pxa) obj4;
                gt5 gt5Var4 = (gt5) obj7;
                e4a e4aVar4 = (e4a) obj6;
                e4a e4aVar5 = (e4a) obj5;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strD1 = ual.d0(R.string.profile_watch_history, uu5Var2);
                    jw6 jw6VarJ = dr4.J();
                    boolean zG2 = uu5Var2.g(e4aVar2);
                    Object objT3 = uu5Var2.T();
                    if (zG2 || objT3 == jy1Var) {
                        objT3 = new my9(e4aVar2, (byte) 19);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    Boolean boolValueOf2 = Boolean.valueOf(!((Set) e4aVar3.getValue()).contains("profile_watch_history"));
                    boolean zI2 = uu5Var2.i(tj2Var2);
                    Object objT4 = uu5Var2.T();
                    if (zI2 || objT4 == jy1Var) {
                        objT4 = new wsa(tj2Var2, (byte) 14);
                        uu5Var2.t0(objT4);
                    }
                    x0e.b(strD1, null, jw6VarJ, null, et5Var3, null, null, boolValueOf2, (et5) objT4, 0.0f, uu5Var2, 0, 0, 1258);
                    hz1.h(!((Set) e4aVar3.getValue()).contains("profile_watch_history"), null, ul8.N(1621724690, new exa(pxaVar2, gt5Var4, e4aVar4, e4aVar5, (byte) 0), uu5Var2), uu5Var2, 384);
                }
                break;
            case 2:
                gt5 gt5Var5 = (gt5) obj7;
                w04 w04Var = (w04) obj10;
                final eu0 eu0Var = (eu0) obj9;
                String str = (String) obj6;
                sr9 sr9Var = (sr9) obj5;
                final e4a e4aVar6 = (e4a) obj8;
                cz2 cz2Var = (cz2) obj4;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.g(ao1Var) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    long j = ao1Var.b;
                    cf4 cf4Var = (cf4) gt5Var5.j(new cf4(ao1Var.c()));
                    float f = cf4Var.q;
                    final float fY0 = w04Var.y0(f);
                    final float fH = (g63.h(j) - fY0) / 2.0f;
                    final float fG = ((g63.g(j) - fY0) / 2.0f) - w04Var.y0(30.0f);
                    sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
                    boolean zG3 = uu5Var3.g(eu0Var);
                    Object objT5 = uu5Var3.T();
                    if (zG3 || objT5 == jy1Var) {
                        objT5 = new wtb(eu0Var, (byte) 0);
                        uu5Var3.t0(objT5);
                    }
                    sr9 sr9VarW = v76.w(ick.Z(sr9VarD, (gt5) objT5), wl2.c(0.55f, -72057594037927936L), qt.e);
                    Object objT6 = uu5Var3.T();
                    if (objT6 == jy1Var) {
                        objT6 = tb2.h(uu5Var3);
                    }
                    c3a c3aVar = (c3a) objT6;
                    boolean zG4 = uu5Var3.g(eu0Var);
                    Object objT7 = uu5Var3.T();
                    if (zG4 || objT7 == jy1Var) {
                        objT7 = new ogb(0, eu0Var, eu0.class, "close", "close()V", 0, (byte) 10);
                        uu5Var3.t0(objT7);
                    }
                    tn1.a(0, uu5Var3, ayc.p(sr9VarW, c3aVar, null, false, str, null, (et5) ((fu5) objT7), 20));
                    boolean zD = uu5Var3.d(fH) | uu5Var3.d(fG);
                    Object objT8 = uu5Var3.T();
                    if (zD || objT8 == jy1Var) {
                        objT8 = new r22(fH, fG, (byte) 15);
                        uu5Var3.t0(objT8);
                    }
                    sr9 sr9VarP = ttf.p(tl8.E((gt5) objT8), f);
                    boolean zG5 = uu5Var3.g(eu0Var) | uu5Var3.d(fY0) | uu5Var3.d(fH) | uu5Var3.d(fG);
                    Object objT9 = uu5Var3.T();
                    if (zG5 || objT9 == jy1Var) {
                        objT9 = new gt5() { // from class: xtb
                            @Override // defpackage.gt5
                            public final Object j(Object obj11) {
                                xcd xcdVar = (xcd) obj11;
                                xcdVar.getClass();
                                eu0 eu0Var2 = eu0Var;
                                float fFloatValue = ((Number) eu0Var2.b.d()).floatValue();
                                b1d b1dVar = (b1d) eu0Var2.c.getValue();
                                float f2 = fY0;
                                float f3 = f2 > 0.0f ? (b1dVar.c - b1dVar.a) / f2 : 1.0f;
                                float fC = lra.c(1.0f, f3, fFloatValue, f3);
                                xcdVar.v(v7h.I(0.0f, 0.0f));
                                xcdVar.o(fC);
                                xcdVar.p(fC);
                                long j2 = ((rma) eu0Var2.e.d()).a;
                                float f4 = b1dVar.a;
                                e4a e4aVar7 = e4aVar6;
                                float f5 = 1.0f - fFloatValue;
                                xcdVar.w((Float.intBitsToFloat((int) (j2 >> 32)) * fFloatValue) + (((f4 - Float.intBitsToFloat((int) (((rma) e4aVar7.getValue()).a >> 32))) - fH) * f5));
                                xcdVar.D((Float.intBitsToFloat((int) (j2 & 4294967295L)) * fFloatValue) + (((b1dVar.b - Float.intBitsToFloat((int) (((rma) e4aVar7.getValue()).a & 4294967295L))) - fG) * f5));
                                return woi.a;
                            }
                        };
                        uu5Var3.t0(objT9);
                    }
                    sr9 sr9VarK = ick.Z(sr9VarP, (gt5) objT9).K(sr9Var);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarK);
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
                    cz2Var.n(yn1.a, cf4Var, uu5Var3, 6);
                    uu5Var3.r(true);
                }
                break;
            default:
                String str2 = (String) obj10;
                mx6 mx6Var = (mx6) obj9;
                Map map = (Map) obj8;
                t8g t8gVar = (t8g) obj7;
                String str3 = (String) obj6;
                mx6 mx6Var2 = (mx6) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    uu5Var4.b0();
                    break;
                } else {
                    z6e.b(0, uu5Var4, str2);
                    ArrayList arrayListG1 = ql2.g1(mx6Var, ql2.K0(mx6Var));
                    long j2 = t8gVar.j;
                    u47 u47VarE = bn1.E(mx6Var2);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = u47VarE.iterator();
                    while (true) {
                        t47 t47Var = (t47) it;
                        if (!t47Var.u) {
                            boolean zG6 = uu5Var4.g(mx6Var2) | uu5Var4.i(arrayList);
                            Object objT10 = uu5Var4.T();
                            if (zG6 || objT10 == jy1Var) {
                                objT10 = new hyd(mx6Var2, arrayList, (byte) 19);
                                uu5Var4.t0(objT10);
                            }
                            h8e.a(arrayListG1, map, j2, t8gVar, cg5.m(str2, str3, ql2.R0(arrayList2, str3, null, null, (gt5) objT10, 30)), null, 0.0f, uu5Var4, 0);
                            break;
                        } else {
                            Object next = t47Var.next();
                            if (((Number) mx6Var.get(((Number) next).intValue())).intValue() > 0) {
                                arrayList2.add(next);
                            }
                        }
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bxa(e4a e4aVar, tj2 tj2Var, e4a e4aVar2, pxa pxaVar, gt5 gt5Var, e4a e4aVar3, e4a e4aVar4) {
        this.q = (byte) 1;
        this.t = e4aVar;
        this.u = tj2Var;
        this.x = e4aVar2;
        this.v = pxaVar;
        this.w = gt5Var;
        this.y = e4aVar3;
        this.z = e4aVar4;
    }

    public /* synthetic */ bxa(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.q = b;
        this.x = obj;
        this.u = obj2;
        this.t = obj3;
        this.w = obj4;
        this.y = obj5;
        this.z = obj6;
        this.v = obj7;
    }
}
