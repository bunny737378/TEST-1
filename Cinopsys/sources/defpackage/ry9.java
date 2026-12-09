package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ry9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ry9(osh oshVar, vt9 vt9Var, float f, d5g d5gVar, v2 v2Var, ea6 ea6Var) {
        this.q = (byte) 0;
        this.u = oshVar;
        this.v = vt9Var;
        this.t = f;
        this.w = d5gVar;
        this.x = v2Var;
        this.y = ea6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        byte b = this.q;
        Object obj4 = a13.a;
        et5 et5Var = ci7.l0;
        float f = this.t;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        Object obj9 = this.u;
        switch (b) {
            case 0:
                osh oshVar = (osh) obj9;
                vt9 vt9Var = (vt9) obj8;
                d5g d5gVar = (d5g) obj7;
                v2 v2Var = (v2) obj6;
                ea6 ea6Var = (ea6) obj5;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    xg7.C(oshVar, vt9Var.a, this.t, d5gVar, v2Var, ea6Var, uu5Var2, 0);
                }
                break;
            case 1:
                yj2 yj2Var = (yj2) obj9;
                m2b m2bVar = ((qx3) obj8).e;
                List list = (List) obj7;
                itd itdVar = (itd) obj6;
                gt5 gt5Var = (gt5) obj5;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    sr9 sr9VarH = ttf.h(leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 8.0f, 1), 44.0f);
                    boolean zD = uu5Var3.d(f) | uu5Var3.g(yj2Var);
                    Object objT = uu5Var3.T();
                    if (zD || objT == obj4) {
                        objT = new ya(f, (Object) yj2Var, (byte) 4);
                        uu5Var3.t0(objT);
                    }
                    sr9 sr9VarZ = ick.Z(sr9VarH, (gt5) objT);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarZ);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(et5Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9VarC);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    mbc.d(list, itdVar, gt5Var, new np6((byte) 20), ttf.f(pr9Var, 1.0f), ((c4b) m2bVar.u).h(), ((b4b) m2bVar.v).h(), 0.0f, 0.0f, uu5Var3, 24576, 800);
                    uu5Var3.r(true);
                }
                break;
            default:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                int i = 0;
                e00 e00Var4 = akd.y;
                Integer num = (Integer) obj9;
                Iterable iterable = (mx6) obj8;
                e4a e4aVar = (e4a) obj7;
                gt5 gt5Var2 = (gt5) obj6;
                cz2 cz2Var = (cz2) obj5;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                float f2 = h9g.h;
                ao1Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var4.g(ao1Var) ? 4 : 2;
                }
                if (!uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var4.b0();
                } else {
                    int iT0 = cz1.t0(ao1Var.c(), f, f2);
                    int iMin = num != null ? Math.min(((k0) iterable).b(), num.intValue() * iT0) : ((k0) iterable).b();
                    bo2 bo2VarA = zn2.a(new ee0(f2, true, new ds()), xe8.G, uu5Var4, 6);
                    int iHashCode2 = Long.hashCode(uu5Var4.U);
                    scb scbVarM2 = uu5Var4.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var4, pr9Var);
                    u03.d.getClass();
                    uu5Var4.m0();
                    int i2 = iMin;
                    if (uu5Var4.T) {
                        uu5Var4.l(et5Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(e00Var4, uu5Var4, bo2VarA);
                    tl8.P(e00Var3, uu5Var4, scbVarM2);
                    tb2.x(iHashCode2, uu5Var4, e00Var2, uu5Var4);
                    tl8.P(e00Var, uu5Var4, sr9VarF1);
                    uu5Var4.i0(1532303986);
                    Iterable iterable2 = iterable;
                    ArrayList arrayListD0 = ql2.D0(ql2.q1(iterable2, ((Boolean) e4aVar.getValue()).booleanValue() ? ((k0) iterable).b() : i2), iT0);
                    int size = arrayListD0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj10 = arrayListD0.get(i3);
                        i3++;
                        List list2 = (List) obj10;
                        ArrayList arrayList = arrayListD0;
                        int i4 = iT0;
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        int i5 = size;
                        Iterable iterable3 = iterable2;
                        xhd xhdVarA = uhd.a(new ee0(f2, true, new ds()), xe8.D, uu5Var4, 6);
                        e00 e00Var5 = e00Var4;
                        int iHashCode3 = Long.hashCode(uu5Var4.U);
                        scb scbVarM3 = uu5Var4.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarF);
                        u03.d.getClass();
                        uu5Var4.m0();
                        float f3 = f2;
                        if (uu5Var4.T) {
                            uu5Var4.l(et5Var);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(e00Var5, uu5Var4, xhdVarA);
                        tl8.P(e00Var3, uu5Var4, scbVarM3);
                        tb2.x(iHashCode3, uu5Var4, e00Var2, uu5Var4);
                        Iterator itP = b3.p(uu5Var4, sr9VarF2, e00Var, 1674430733, list2);
                        while (itP.hasNext()) {
                            Object next = itP.next();
                            uu5Var4.f0(-1150253444, gt5Var2.j(next));
                            e00 e00Var6 = e00Var;
                            e00 e00Var7 = e00Var2;
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            cz2Var.n(next, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), uu5Var4, Integer.valueOf(i));
                            uu5Var4.r(i);
                            e00Var = e00Var6;
                            e00Var2 = e00Var7;
                        }
                        e00 e00Var8 = e00Var;
                        e00 e00Var9 = e00Var2;
                        uu5Var4.r(i);
                        uu5Var4.i0(1674433695);
                        int size2 = i4 - list2.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            int i7 = i6;
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            ayc.k(uu5Var4, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                            i6 = i7 + 1;
                        }
                        uu5Var4.r(false);
                        uu5Var4.r(true);
                        arrayListD0 = arrayList;
                        iT0 = i4;
                        i = 0;
                        e00Var = e00Var8;
                        iterable2 = iterable3;
                        f2 = f3;
                        e00Var2 = e00Var9;
                        e00Var4 = e00Var5;
                        size = i5;
                    }
                    uu5Var4.r(i);
                    k0 k0Var = (k0) iterable2;
                    if (k0Var.b() > i2) {
                        uu5Var4.i0(257137115);
                        boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                        int iB = k0Var.b() - i2;
                        boolean zG = uu5Var4.g(e4aVar);
                        Object objT2 = uu5Var4.T();
                        if (zG || objT2 == obj4) {
                            objT2 = new t7g(e4aVar, (byte) 3);
                            uu5Var4.t0(objT2);
                        }
                        h9g.i(iB, 0, (et5) objT2, uu5Var4, null, zBooleanValue);
                        uu5 uu5Var5 = uu5Var4;
                        uu5Var5.r(false);
                        uu5Var = uu5Var5;
                    } else {
                        uu5 uu5Var6 = uu5Var4;
                        uu5Var6.i0(257255318);
                        uu5Var6.r(false);
                        uu5Var = uu5Var6;
                    }
                    uu5Var.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ry9(float f, Object obj, Object obj2, Object obj3, Object obj4, qt5 qt5Var, byte b) {
        this.q = b;
        this.t = f;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.y = qt5Var;
    }
}
