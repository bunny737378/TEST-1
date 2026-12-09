package defpackage;

import android.os.Build;
import android.view.View;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mm7 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ mm7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        ym7 ym7Var;
        uu5 uu5Var;
        km7 km7Var;
        sr9 sr9VarK;
        Object obj4;
        ym7 ym7Var2;
        km7 km7Var2;
        yz yzVar;
        boolean z;
        byte b = this.q;
        byte b2 = 12;
        woi woiVar = woi.a;
        Object obj5 = a13.a;
        Object obj6 = this.w;
        Object obj7 = this.v;
        Object obj8 = this.u;
        Object obj9 = this.t;
        switch (b) {
            case 0:
                ym7 ym7Var3 = (ym7) obj9;
                sr9 sr9Var = (sr9) obj8;
                nm7 nm7Var = (nm7) obj7;
                e4a e4aVar = (e4a) obj6;
                ckd ckdVar = (ckd) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? uu5Var2.g(ckdVar) : uu5Var2.i(ckdVar) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var2.b0();
                } else {
                    Object objT = uu5Var2.T();
                    if (objT == obj5) {
                        objT = new km7(ckdVar, new sl1(e4aVar, (byte) 28));
                        uu5Var2.t0(objT);
                    }
                    km7 km7Var3 = (km7) objT;
                    Object objT2 = uu5Var2.T();
                    if (objT2 == obj5) {
                        objT2 = new wdg(new pq6(km7Var3));
                        uu5Var2.t0(objT2);
                    }
                    wdg wdgVar = (wdg) objT2;
                    if (ym7Var3 != null) {
                        uu5Var2.i0(1743490539);
                        uu5Var2.i0(887527095);
                        String str = Build.FINGERPRINT;
                        if (str == null || !str.equals("robolectric")) {
                            uu5Var2.i0(1345729441);
                            View view = (View) uu5Var2.k(st.f);
                            boolean zG = uu5Var2.g(view);
                            Object objT3 = uu5Var2.T();
                            if (zG || objT3 == obj5) {
                                Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                                objT3 = tag instanceof cqb ? (cqb) tag : null;
                                if (objT3 == null) {
                                    objT3 = new zw(view);
                                    view.setTag(R.id.compose_prefetch_scheduler, objT3);
                                }
                                uu5Var2.t0(objT3);
                            }
                            obj4 = (cqb) objT3;
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(1345548711);
                            Object objT4 = uu5Var2.T();
                            if (objT4 == obj5) {
                                objT4 = new dqb();
                                uu5Var2.t0(objT4);
                            }
                            obj4 = (dqb) objT4;
                            uu5Var2.r(false);
                        }
                        Object obj10 = obj4;
                        uu5Var2.r(false);
                        boolean zG2 = uu5Var2.g(ym7Var3) | uu5Var2.i(km7Var3) | uu5Var2.i(wdgVar) | uu5Var2.i(obj10);
                        Object objT5 = uu5Var2.T();
                        if (zG2 || objT5 == obj5) {
                            ym7Var2 = ym7Var3;
                            uu5Var = uu5Var2;
                            km7Var2 = km7Var3;
                            Object szVar = new sz((Object) ym7Var2, (Object) km7Var2, (Object) wdgVar, obj10, (byte) 5);
                            uu5Var.t0(szVar);
                            objT5 = szVar;
                        } else {
                            ym7Var2 = ym7Var3;
                            uu5Var = uu5Var2;
                            km7Var2 = km7Var3;
                        }
                        ym7 ym7Var4 = ym7Var2;
                        km7 km7Var4 = km7Var2;
                        jn4.f(ym7Var4, km7Var4, wdgVar, obj10, (gt5) objT5, uu5Var);
                        wdgVar = wdgVar;
                        km7Var = km7Var4;
                        ym7Var = ym7Var4;
                        uu5Var.r(false);
                    } else {
                        ym7Var = ym7Var3;
                        uu5Var = uu5Var2;
                        km7Var = km7Var3;
                        nm7Var = nm7Var;
                        uu5Var.i0(1744076749);
                        uu5Var.r(false);
                    }
                    if (ym7Var != null && (sr9VarK = sr9Var.K(new vhi(ym7Var))) != null) {
                        sr9Var = sr9VarK;
                    }
                    boolean zG3 = uu5Var.g(km7Var) | uu5Var.g(nm7Var);
                    Object objT6 = uu5Var.T();
                    if (zG3 || objT6 == obj5) {
                        objT6 = new oa0(km7Var, nm7Var, b2);
                        uu5Var.t0(objT6);
                    }
                    v7h.H(wdgVar, sr9Var, (ut5) objT6, uu5Var, 8);
                }
                break;
            case 1:
                epa epaVar = (epa) obj9;
                et5 et5Var = (et5) obj8;
                m7a m7aVar = (m7a) obj7;
                gt5 gt5Var = (gt5) obj6;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((l77) obj).getClass();
                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    boolean zG4 = uu5Var3.g(et5Var) | uu5Var3.i(m7aVar);
                    Object objT7 = uu5Var3.T();
                    if (zG4 || objT7 == obj5) {
                        objT7 = new yc2(et5Var, m7aVar);
                        uu5Var3.t0(objT7);
                    }
                    zr4.n(epaVar, (et5) objT7, gt5Var, uu5Var3, 0);
                }
                break;
            default:
                Object obj11 = (wxf) obj9;
                wxf wxfVar = (wxf) obj8;
                Object obj12 = (g35) obj7;
                Object obj13 = (String) obj6;
                ut5 ut5Var = (ut5) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var4.i(ut5Var) ? 4 : 2;
                }
                if (!uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var4.b0();
                } else {
                    boolean zI = e77.i(obj11, wxfVar);
                    Object objI0 = jn4.i0(4, uu5Var4);
                    boolean zG5 = uu5Var4.g(obj11) | uu5Var4.i(obj12);
                    Object objT8 = uu5Var4.T();
                    if (zG5 || objT8 == obj5) {
                        objT8 = new ghe(obj11, obj12, (byte) 12);
                        uu5Var4.t0(objT8);
                    }
                    Object obj14 = (et5) objT8;
                    Object objT9 = uu5Var4.T();
                    if (objT9 == obj5) {
                        objT9 = bf3.a(!zI ? 1.0f : 0.0f);
                        uu5Var4.t0(objT9);
                    }
                    yz yzVar2 = (yz) objT9;
                    Boolean boolValueOf = Boolean.valueOf(zI);
                    boolean zI2 = uu5Var4.i(yzVar2) | uu5Var4.h(zI) | uu5Var4.i(objI0) | uu5Var4.g(obj14);
                    Object objT10 = uu5Var4.T();
                    if (zI2 || objT10 == obj5) {
                        Object s6cVar = new s6c((byte) 2, null, yzVar2, objI0, obj14, zI);
                        yzVar = yzVar2;
                        z = zI;
                        uu5Var4.t0(s6cVar);
                        objT10 = s6cVar;
                    } else {
                        yzVar = yzVar2;
                        z = zI;
                    }
                    jn4.h((ut5) objT10, uu5Var4, boolValueOf);
                    c30 c30Var = yzVar.d;
                    Object objI1 = jn4.i0(1, uu5Var4);
                    Object objT11 = uu5Var4.T();
                    if (objT11 == obj5) {
                        objT11 = bf3.a(!z ? 1.0f : 0.8f);
                        uu5Var4.t0(objT11);
                    }
                    yz yzVar3 = (yz) objT11;
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    boolean zI3 = uu5Var4.i(yzVar3) | uu5Var4.h(z) | uu5Var4.i(objI1);
                    Object objT12 = uu5Var4.T();
                    if (zI3 || objT12 == obj5) {
                        objT12 = new sj2((Object) yzVar3, z, objI1, (ja3) null, (byte) 13);
                        uu5Var4.t0(objT12);
                    }
                    jn4.h((ut5) objT12, uu5Var4, boolValueOf2);
                    c30 c30Var2 = yzVar3.d;
                    sr9 sr9VarA0 = ick.a0(pr9.q, ((Number) c30Var2.t.getValue()).floatValue(), ((Number) c30Var2.t.getValue()).floatValue(), ((Number) c30Var.t.getValue()).floatValue(), 0.0f, 0.0f, null, false, 1048568);
                    boolean zH = uu5Var4.h(z) | uu5Var4.g(obj11) | uu5Var4.g(obj13);
                    Object objT13 = uu5Var4.T();
                    if (zH || objT13 == obj5) {
                        objT13 = new qt0(z, obj13, obj11, (byte) 6);
                        uu5Var4.t0(objT13);
                    }
                    sr9 sr9VarB = a8e.b(sr9VarA0, false, (gt5) objT13);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarB);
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
                    ut5Var.p(uu5Var4, Integer.valueOf(iIntValue3 & 14));
                    uu5Var4.r(true);
                }
                break;
        }
        return woiVar;
    }
}
