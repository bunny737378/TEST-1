package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qd implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ qd(List list, e4a e4aVar, byte b) {
        this.q = b;
        this.t = list;
        this.u = e4aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v39, types: [uu5] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r13v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        List listQ1;
        List listG0;
        cf4 cf4Var;
        Integer numValueOf;
        ?? r0;
        boolean z;
        Object obj4;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        e4a e4aVar = this.u;
        List<oa4> list = this.t;
        switch (b) {
            case 0:
                ao1 ao1Var = (ao1) obj;
                ?? r13 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= r13.g(ao1Var) ? 4 : 2;
                }
                if (r13.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((yd) it.next()).f);
                    }
                    List listA0 = rpe.a0(arrayList, r13);
                    zd zdVar = (zd) ql2.K0(rpe.a0(bn1.N(bn1.O(ual.d0(R.string.more, r13), ual.d0(R.string.less, r13))), r13));
                    float fC = ao1Var.c();
                    ArrayList arrayList2 = new ArrayList(rl2.t0(listA0, 10));
                    Iterator it2 = listA0.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new cf4(((zd) it2.next()).a));
                    }
                    int iA = rpe.A(fC, arrayList2, zdVar.a);
                    ?? r11 = list.size() > iA ? 1 : 0;
                    Boolean boolValueOf = Boolean.valueOf((boolean) r11);
                    boolean zH = r13.h(r11) | r13.g(e4aVar);
                    Object objT = r13.T();
                    Object obj5 = objT;
                    if (zH || objT == jy1Var) {
                        wd wdVar = new wd(r11, e4aVar, null, (byte) 0);
                        r13.t0(wdVar);
                        obj5 = wdVar;
                    }
                    jn4.h((ut5) obj5, r13, boolValueOf);
                    List listN = mp4.q;
                    if (r11 != 0) {
                        listQ1 = ql2.q1(list, iA);
                        listG0 = ql2.G0(list, iA);
                    } else {
                        listQ1 = list;
                        listG0 = listN;
                    }
                    ?? r15 = iA + r11;
                    List listQ2 = ql2.q1(listA0, iA);
                    if (r11 != 0) {
                        listN = bn1.N(zdVar);
                    }
                    ArrayList arrayListF1 = ql2.f1(listQ2, listN);
                    Iterator it3 = arrayListF1.iterator();
                    if (it3.hasNext()) {
                        cf4Var = new cf4(((zd) it3.next()).a);
                        while (it3.hasNext()) {
                            cf4 cf4Var2 = new cf4(((zd) it3.next()).a);
                            if (cf4Var.compareTo(cf4Var2) < 0) {
                                cf4Var = cf4Var2;
                            }
                        }
                    } else {
                        cf4Var = null;
                    }
                    float fB = rpe.B(cf4Var != null ? cf4Var.q : 0.0f);
                    float f = r15 <= 1 ? 0.0f : ((cf4) zsk.x(new cf4((((ao1Var.c() - ((((float) r15) * fB) + 0.0f)) + 0.0f) / (r15 - 1)) + 0.0f), new cf4(12.0f), new cf4(24.0f))).q;
                    Iterator it4 = arrayListF1.iterator();
                    if (it4.hasNext()) {
                        numValueOf = Integer.valueOf(((zd) it4.next()).b);
                        while (it4.hasNext()) {
                            Integer numValueOf2 = Integer.valueOf(((zd) it4.next()).b);
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                    } else {
                        numValueOf = null;
                    }
                    int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 1;
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, r13, 0);
                    int iHashCode = Long.hashCode(r13.U);
                    scb scbVarM = r13.m();
                    sr9 sr9VarF0 = v7h.f0(r13, sr9VarF);
                    u03.d.getClass();
                    r13.m0();
                    boolean z2 = r13.T;
                    za7 za7Var = ci7.l0;
                    if (z2) {
                        r13.l(za7Var);
                    } else {
                        r13.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, r13, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, r13, scbVarM);
                    Integer numValueOf3 = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, r13, numValueOf3);
                    tl8.K(r13);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, r13, sr9VarF0);
                    sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                    ?? r17 = r11;
                    List list2 = listG0;
                    xhd xhdVarA = uhd.a(new ee0(f, true, new cc(xe8.H, (byte) 1)), xe8.D, r13, 48);
                    int iHashCode2 = Long.hashCode(r13.U);
                    scb scbVarM2 = r13.m();
                    sr9 sr9VarF1 = v7h.f0(r13, sr9VarF2);
                    r13.m0();
                    if (r13.T) {
                        r13.l(za7Var);
                    } else {
                        r13.w0();
                    }
                    tl8.P(e00Var, r13, xhdVarA);
                    tl8.P(e00Var2, r13, scbVarM2);
                    tb2.x(iHashCode2, r13, e00Var3, r13);
                    Iterator itP = b3.p(r13, sr9VarF1, e00Var4, 1141486897, listQ1);
                    ?? r14 = r13;
                    while (itP.hasNext()) {
                        yd ydVar = (yd) itP.next();
                        ?? r5 = r17;
                        ?? r18 = r14;
                        hoe.b(ydVar.b, ydVar.c, ydVar.d, ttf.t(pr9Var, fB), ydVar.e, ydVar.g, ydVar.h, ydVar.i, ydVar.j, iIntValue2, r18, 0);
                        fB = fB;
                        pr9Var = pr9Var;
                        r14 = r18;
                        r17 = r5 == true ? 1 : 0;
                    }
                    pr9 pr9Var2 = pr9Var;
                    float f2 = fB;
                    ?? r6 = r17;
                    r14.r(false);
                    if (r6 != 0) {
                        r14.i0(1027042246);
                        boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                        boolean zG = r14.g(e4aVar);
                        Object objT2 = r14.T();
                        if (zG || objT2 == jy1Var) {
                            z = false;
                            rd rdVar = new rd(e4aVar, (byte) 0);
                            r14.t0(rdVar);
                            obj4 = rdVar;
                        } else {
                            z = false;
                            obj4 = objT2;
                        }
                        rpe.q(iIntValue2, 0, (et5) obj4, r14, ttf.t(pr9Var2, f2), zBooleanValue);
                        r14.r(z);
                        r0 = z;
                    } else {
                        r0 = 0;
                        r14.i0(1027326702);
                        r14.r(false);
                    }
                    r14.r(true);
                    if (r6 != 0) {
                        r14.i0(-626771005);
                        ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(ayc.o0(250, r0, null, 6), 14).a(qr4.f(ayc.o0(200, r0, null, 6), 0.0f, 2)), qr4.m(ayc.o0(250, r0, null, 6), 14).a(qr4.g(ayc.o0(200, r0, null, 6), 0.0f, 2)), null, ul8.N(1476703813, new sd(list2, r0), r14), r14, 1600518, 18);
                        r14.r(r0);
                    } else {
                        r14.i0(-626272246);
                        r14.r(r0);
                    }
                    r14.r(true);
                } else {
                    r13.b0();
                }
                break;
            default:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    for (oa4 oa4Var : list) {
                        String strP0 = ick.p0(oa4Var.b, uu5Var);
                        boolean zContains = ((Set) e4aVar.getValue()).contains(Integer.valueOf(oa4Var.a));
                        boolean zG2 = uu5Var.g(e4aVar) | uu5Var.i(oa4Var);
                        Object objT3 = uu5Var.T();
                        if (zG2 || objT3 == jy1Var) {
                            objT3 = new m12(oa4Var, e4aVar, (byte) 29);
                            uu5Var.t0(objT3);
                        }
                        q6e.e(strP0, zContains, (et5) objT3, false, null, uu5Var, 0, 24);
                    }
                } else {
                    uu5Var.b0();
                }
                break;
        }
        return woiVar;
    }
}
