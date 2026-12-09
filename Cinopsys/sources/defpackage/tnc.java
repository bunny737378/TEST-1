package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tnc implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ ut5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ tnc(gt5 gt5Var, List list, qx3 qx3Var, xqe xqeVar, e4a e4aVar, int i, ut5 ut5Var, gt5 gt5Var2, wv0 wv0Var, wv0 wv0Var2, List list2) {
        this.v = gt5Var;
        this.w = list;
        this.x = qx3Var;
        this.y = xqeVar;
        this.z = e4aVar;
        this.t = i;
        this.u = ut5Var;
        this.A = gt5Var2;
        this.B = wv0Var;
        this.C = wv0Var2;
        this.D = list2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        qx3 qx3Var;
        cz2 cz2Var;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.x;
        Object obj10 = this.w;
        Object obj11 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                roc.o((snc) obj11, (rnc) obj10, (qnc) obj9, (et5) obj8, (fj3) obj7, (nj3) obj6, this.u, (vt5) obj5, (xt5) obj4, (wt5) obj3, (uu5) obj, nal.K(this.t | 1));
                break;
            default:
                final gt5 gt5Var = (gt5) obj11;
                final List list = (List) obj10;
                qx3 qx3Var2 = (qx3) obj9;
                final xqe xqeVar = (xqe) obj8;
                e4a e4aVar = (e4a) obj7;
                final gt5 gt5Var2 = (gt5) obj6;
                final wv0 wv0Var = (wv0) obj5;
                final wv0 wv0Var2 = (wv0) obj4;
                final List list2 = (List) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.i(list) | uu5Var.g(qx3Var2);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        qx3Var = qx3Var2;
                        t01 t01Var = new t01((Object) gt5Var, (Object) list, (Object) qx3Var, e4aVar, (byte) 21);
                        uu5Var.t0(t01Var);
                        objT = t01Var;
                    } else {
                        qx3Var = qx3Var2;
                    }
                    et5 et5Var = (et5) objT;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            w40 w40Var = ((gri) it.next()).h;
                            if (!w40Var.equals(u40.a) && !w40Var.equals(t40.a) && !w40Var.equals(q40.a) && !w40Var.equals(r40.a) && !w40Var.equals(v40.a) && !w40Var.equals(p40.a)) {
                                cz2Var = dok.x0;
                            }
                        }
                        cz2Var = null;
                    } else {
                        cz2Var = null;
                    }
                    final int i = this.t;
                    final ut5 ut5Var = this.u;
                    final qx3 qx3Var3 = qx3Var;
                    qf2.a(et5Var, null, xqeVar, 0L, null, cz2Var, null, ul8.N(681575285, new vt5() { // from class: iri
                        @Override // defpackage.vt5
                        public final Object g(Object obj12, Object obj13, Object obj14) {
                            uu5 uu5Var2 = (uu5) obj13;
                            int iIntValue2 = ((Integer) obj14).intValue();
                            ((do2) obj12).getClass();
                            boolean zY = uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16);
                            woi woiVar2 = woi.a;
                            if (!zY) {
                                uu5Var2.b0();
                                return woiVar2;
                            }
                            Object objT2 = uu5Var2.T();
                            jy1 jy1Var = a13.a;
                            if (objT2 == jy1Var) {
                                objT2 = new c4b(0);
                                uu5Var2.t0(objT2);
                            }
                            c4b c4bVar = (c4b) objT2;
                            Object objT3 = uu5Var2.T();
                            if (objT3 == jy1Var) {
                                objT3 = tl8.B(Boolean.FALSE);
                                uu5Var2.t0(objT3);
                            }
                            e4a e4aVar2 = (e4a) objT3;
                            Object objT4 = uu5Var2.T();
                            if (objT4 == jy1Var) {
                                objT4 = new va2(e4aVar2, null, (byte) 2);
                                uu5Var2.t0(objT4);
                            }
                            jn4.h((ut5) objT4, uu5Var2, woiVar2);
                            List list3 = list;
                            int size = list3.size();
                            qg1 qg1Var = xe8.D;
                            cz2 cz2VarN = ul8.N(736498453, new p3c(i, list3, ut5Var, gt5Var2, gt5Var, e4aVar2, c4bVar, wv0Var, wv0Var2, list2, xqeVar), uu5Var2);
                            qx3 qx3Var4 = qx3Var3;
                            e77.d(qx3Var4, null, null, null, size, 0.0f, qg1Var, null, false, null, null, null, null, null, cz2VarN, uu5Var2, 1572864, 199680, 24494);
                            if (list3.size() <= 1) {
                                uu5Var2.i0(-1793125715);
                                uu5Var2.r(false);
                                return woiVar2;
                            }
                            uu5Var2.i0(-2136054700);
                            lri.f(list3.size(), ((c4b) qx3Var4.e.u).h(), uu5Var2, 0);
                            uu5Var2.r(false);
                            return woiVar2;
                        }
                    }, uu5Var), uu5Var, 12582912, 90);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ tnc(snc sncVar, rnc rncVar, qnc qncVar, et5 et5Var, fj3 fj3Var, nj3 nj3Var, ut5 ut5Var, vt5 vt5Var, xt5 xt5Var, wt5 wt5Var, int i) {
        this.v = sncVar;
        this.w = rncVar;
        this.x = qncVar;
        this.y = et5Var;
        this.z = fj3Var;
        this.A = nj3Var;
        this.u = ut5Var;
        this.B = vt5Var;
        this.C = xt5Var;
        this.D = wt5Var;
        this.t = i;
    }
}
