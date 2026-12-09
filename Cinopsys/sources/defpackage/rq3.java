package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rq3 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ rq3(yj2 yj2Var, do7 do7Var, ea6 ea6Var, List list, qx3 qx3Var, xtd xtdVar, et5 et5Var, e1g e1gVar, hc3 hc3Var, ck5 ck5Var, e4a e4aVar) {
        this.x = yj2Var;
        this.t = do7Var;
        this.u = ea6Var;
        this.v = list;
        this.y = qx3Var;
        this.z = xtdVar;
        this.A = et5Var;
        this.B = e1gVar;
        this.C = hc3Var;
        this.D = ck5Var;
        this.w = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        qx3 qx3Var;
        List list;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.D;
        Object obj5 = this.C;
        Object obj6 = this.B;
        Object obj7 = this.A;
        Object obj8 = this.z;
        Object obj9 = this.y;
        Object obj10 = this.v;
        Object obj11 = this.u;
        Object obj12 = this.t;
        Object obj13 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                tq3.b((sr9) obj13, (Long) obj12, (gt5) obj11, (vv1) obj10, (cz2) obj9, (cz2) obj8, (vq3) obj7, (qq3) obj6, (Locale) obj5, (cr3) obj3, (ck5) obj4, (uu5) obj, nal.K(221191));
                break;
            case 1:
                ((Integer) obj2).getClass();
                us3.g((do7) obj13, (Long) obj12, (gt5) obj11, (gt5) obj9, (vv1) obj10, (u47) obj8, (lr3) obj7, (er3) obj6, (cr3) obj3, (et5) obj5, (sj5) obj4, (uu5) obj, nal.K(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                xg7.A((et5) obj13, (gt5) obj11, (gt5) obj12, (gt5) obj10, (gt5) obj9, (ut5) obj8, (xt5) obj7, (ut5) obj6, (ut5) obj5, (ut5) obj3, (l0a) obj4, (uu5) obj, nal.K(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                h9c.e((th9) obj13, (lcc) obj12, (List) obj10, (qx3) obj9, (qx3) obj8, (qx3) obj7, (qx3) obj6, (gt5) obj11, (gt5) obj5, (gt5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            default:
                yj2 yj2Var = (yj2) obj13;
                do7 do7Var = (do7) obj12;
                ea6 ea6Var = (ea6) obj11;
                List list2 = (List) obj10;
                qx3 qx3Var2 = (qx3) obj9;
                xtd xtdVar = (xtd) obj8;
                et5 et5Var = (et5) obj7;
                e1g e1gVar = (e1g) obj6;
                hc3 hc3Var = (hc3) obj5;
                ck5 ck5Var = (ck5) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    String str = ((jtd) e4aVar.getValue()).a;
                    zs6 zs6Var = ((jtd) e4aVar.getValue()).s;
                    itd itdVar = ((jtd) e4aVar.getValue()).j;
                    boolean z = ((jtd) e4aVar.getValue()).p;
                    boolean zI = uu5Var.i(xtdVar);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zI || objT == jy1Var) {
                        objT = new xsd(xtdVar, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    gt5 gt5Var = (gt5) objT;
                    boolean zI2 = uu5Var.i(xtdVar);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new ysd(xtdVar, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var2 = (et5) objT2;
                    boolean zG = uu5Var.g(e1gVar) | uu5Var.i(xtdVar);
                    Object objT3 = uu5Var.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new d8c(e1gVar, xtdVar, (byte) 22);
                        uu5Var.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    boolean zG2 = uu5Var.g(e1gVar) | uu5Var.i(list2) | uu5Var.i(hc3Var) | uu5Var.g(qx3Var2);
                    Object objT4 = uu5Var.T();
                    if (zG2 || objT4 == jy1Var) {
                        qx3Var = qx3Var2;
                        list = list2;
                        objT4 = new gyb(e1gVar, list, hc3Var, qx3Var, false, (byte) 6);
                        uu5Var.t0(objT4);
                    } else {
                        qx3Var = qx3Var2;
                        list = list2;
                    }
                    vbb.d(yj2Var, do7Var, ea6Var, str, zs6Var, itdVar, list, z, qx3Var, gt5Var, et5Var, et5Var2, et5Var3, (gt5) objT4, ck5Var, bn1.o0(ttf.f(pr9.q, 1.0f), 1.0f), uu5Var, 384);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ rq3(et5 et5Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, ut5 ut5Var, xt5 xt5Var, ut5 ut5Var2, ut5 ut5Var3, ut5 ut5Var4, l0a l0aVar, int i) {
        this.x = et5Var;
        this.u = gt5Var;
        this.t = gt5Var2;
        this.v = gt5Var3;
        this.y = gt5Var4;
        this.z = ut5Var;
        this.A = xt5Var;
        this.B = ut5Var2;
        this.C = ut5Var3;
        this.w = ut5Var4;
        this.D = l0aVar;
    }

    public /* synthetic */ rq3(do7 do7Var, Long l, gt5 gt5Var, gt5 gt5Var2, vv1 vv1Var, u47 u47Var, lr3 lr3Var, er3 er3Var, cr3 cr3Var, et5 et5Var, sj5 sj5Var, int i) {
        this.x = do7Var;
        this.t = l;
        this.u = gt5Var;
        this.y = gt5Var2;
        this.v = vv1Var;
        this.z = u47Var;
        this.A = lr3Var;
        this.B = er3Var;
        this.w = cr3Var;
        this.C = et5Var;
        this.D = sj5Var;
    }

    public /* synthetic */ rq3(th9 th9Var, lcc lccVar, List list, qx3 qx3Var, qx3 qx3Var2, qx3 qx3Var3, qx3 qx3Var4, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, int i) {
        this.x = th9Var;
        this.t = lccVar;
        this.v = list;
        this.y = qx3Var;
        this.z = qx3Var2;
        this.A = qx3Var3;
        this.B = qx3Var4;
        this.u = gt5Var;
        this.C = gt5Var2;
        this.w = gt5Var3;
        this.D = gt5Var4;
    }

    public /* synthetic */ rq3(sr9 sr9Var, Long l, gt5 gt5Var, vv1 vv1Var, cz2 cz2Var, cz2 cz2Var2, vq3 vq3Var, qq3 qq3Var, Locale locale, cr3 cr3Var, ck5 ck5Var, int i) {
        this.x = sr9Var;
        this.t = l;
        this.u = gt5Var;
        this.v = vv1Var;
        this.y = cz2Var;
        this.z = cz2Var2;
        this.A = vq3Var;
        this.B = qq3Var;
        this.C = locale;
        this.w = cr3Var;
        this.D = ck5Var;
    }
}
