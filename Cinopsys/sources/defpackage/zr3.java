package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zr3 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ zr3(vs3 vs3Var, sr9 sr9Var, lr3 lr3Var, cr3 cr3Var, cz2 cz2Var, cz2 cz2Var2, boolean z, ck5 ck5Var, int i) {
        this.w = vs3Var;
        this.u = sr9Var;
        this.x = lr3Var;
        this.y = cr3Var;
        this.v = cz2Var;
        this.z = cz2Var2;
        this.t = z;
        this.A = ck5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.v;
        Object obj6 = this.y;
        Object obj7 = this.x;
        Object obj8 = this.u;
        Object obj9 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                us3.b((vs3) obj9, (sr9) obj8, (lr3) obj7, (cr3) obj6, (cz2) obj5, (cz2) obj4, this.t, (ck5) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                aab.k((ik4) obj9, this.t, (et5) obj7, (et5) obj6, (gt5) obj4, (et5) obj3, (sr9) obj8, (cz2) obj5, (uu5) obj, nal.K(14156161));
                break;
            case 2:
                ea6 ea6Var = (ea6) obj9;
                ArrayList arrayList = (ArrayList) obj8;
                qx3 qx3Var = (qx3) obj7;
                cz2 cz2Var = (cz2) obj5;
                et5 et5Var = (et5) obj6;
                msc mscVar = (msc) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    m26.e(ea6Var, (yqd) arrayList.get(((c4b) qx3Var.e.u).h()), ul8.N(411526692, new ob(this.t, (Object) cz2Var, (Object) et5Var, (Object) mscVar, (Object) e4aVar, (byte) 22), uu5Var), uu5Var, 384);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                avc.b((Integer) obj9, this.t, (Integer) obj7, (String) obj6, (String) obj5, (Integer) obj4, (tdb) obj3, (sr9) obj8, (uu5) obj, nal.K(1));
                break;
            default:
                final hvg hvgVar = (hvg) obj9;
                gvg gvgVar = (gvg) obj8;
                final gt5 gt5Var = (gt5) obj7;
                ivg ivgVar = (ivg) obj6;
                xpa xpaVar = (xpa) obj5;
                cte cteVar = (cte) obj4;
                List list = (List) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    boolean z = hvgVar.a;
                    Integer num = hvgVar.b;
                    boolean z2 = hvgVar.c;
                    boolean z3 = hvgVar.d;
                    y6j y6jVar = hvgVar.e;
                    String str = hvgVar.f;
                    boolean z4 = hvgVar.g;
                    et5 et5Var2 = ivgVar.a ? gvgVar.b : null;
                    fme fmeVar = gvgVar.c;
                    boolean zG = uu5Var2.g(gvgVar);
                    Object objT = uu5Var2.T();
                    jy1 jy1Var = a13.a;
                    if (zG || objT == jy1Var) {
                        objT = new qie(gvgVar, (byte) 3);
                        uu5Var2.t0(objT);
                    }
                    et5 et5Var3 = h7e.W(cteVar) != null ? (et5) objT : null;
                    boolean z5 = hvgVar.h;
                    boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.g(hvgVar);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        final byte b2 = 1;
                        objT2 = new et5() { // from class: rwe
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b3 = b2;
                                woi woiVar2 = woi.a;
                                hvg hvgVar2 = hvgVar;
                                gt5 gt5Var2 = gt5Var;
                                switch (b3) {
                                    case 0:
                                        boolean z6 = hvgVar2.a;
                                        boolean z7 = hvgVar2.c;
                                        gt5Var2.j(new bve(z6 && !z7, z7));
                                        break;
                                    case 1:
                                        gt5Var2.j(hvgVar2.h ? uve.a : kue.a);
                                        break;
                                    case 2:
                                        gt5Var2.j(hvgVar2.l ? gwe.a : ite.a);
                                        break;
                                    default:
                                        gt5Var2.j(hvgVar2.m ? hwe.a : ste.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var2.t0(objT2);
                    }
                    et5 et5Var4 = ivgVar.b ? (et5) objT2 : null;
                    boolean zG3 = uu5Var2.g(gt5Var);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new gyd(gt5Var, (byte) 20);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var5 = ivgVar.c ? (et5) objT3 : null;
                    boolean z6 = hvgVar.i;
                    int i = hvgVar.j;
                    boolean z7 = hvgVar.k;
                    boolean z8 = ivgVar.d;
                    boolean z9 = ivgVar.e;
                    et5 et5Var6 = gvgVar.e;
                    boolean z10 = hvgVar.l;
                    boolean zG4 = uu5Var2.g(gt5Var) | uu5Var2.g(hvgVar);
                    Object objT4 = uu5Var2.T();
                    if (zG4 || objT4 == jy1Var) {
                        final byte b3 = 2;
                        objT4 = new et5() { // from class: rwe
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = b3;
                                woi woiVar2 = woi.a;
                                hvg hvgVar2 = hvgVar;
                                gt5 gt5Var2 = gt5Var;
                                switch (b4) {
                                    case 0:
                                        boolean z11 = hvgVar2.a;
                                        boolean z12 = hvgVar2.c;
                                        gt5Var2.j(new bve(z11 && !z12, z12));
                                        break;
                                    case 1:
                                        gt5Var2.j(hvgVar2.h ? uve.a : kue.a);
                                        break;
                                    case 2:
                                        gt5Var2.j(hvgVar2.l ? gwe.a : ite.a);
                                        break;
                                    default:
                                        gt5Var2.j(hvgVar2.m ? hwe.a : ste.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var2.t0(objT4);
                    }
                    et5 et5Var7 = ivgVar.f ? (et5) objT4 : null;
                    boolean z11 = hvgVar.m;
                    boolean zG5 = uu5Var2.g(gt5Var) | uu5Var2.g(hvgVar);
                    Object objT5 = uu5Var2.T();
                    if (zG5 || objT5 == jy1Var) {
                        final byte b4 = 3;
                        objT5 = new et5() { // from class: rwe
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b5 = b4;
                                woi woiVar2 = woi.a;
                                hvg hvgVar2 = hvgVar;
                                gt5 gt5Var2 = gt5Var;
                                switch (b5) {
                                    case 0:
                                        boolean z12 = hvgVar2.a;
                                        boolean z13 = hvgVar2.c;
                                        gt5Var2.j(new bve(z12 && !z13, z13));
                                        break;
                                    case 1:
                                        gt5Var2.j(hvgVar2.h ? uve.a : kue.a);
                                        break;
                                    case 2:
                                        gt5Var2.j(hvgVar2.l ? gwe.a : ite.a);
                                        break;
                                    default:
                                        gt5Var2.j(hvgVar2.m ? hwe.a : ste.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var2.t0(objT5);
                    }
                    et5 et5Var8 = ivgVar.g ? (et5) objT5 : null;
                    et5 et5Var9 = ivgVar.h ? gvgVar.f : null;
                    boolean z12 = hvgVar.n;
                    boolean z13 = xpaVar.a;
                    boolean z14 = xpaVar.b;
                    boolean z15 = xpaVar.c;
                    wt5 wt5Var = xpaVar.d;
                    boolean zG6 = uu5Var2.g(gt5Var);
                    Object objT6 = uu5Var2.T();
                    if (zG6 || objT6 == jy1Var) {
                        objT6 = new gyd(gt5Var, (byte) 21);
                        uu5Var2.t0(objT6);
                    }
                    et5 et5Var10 = (et5) objT6;
                    boolean zG7 = uu5Var2.g(gt5Var);
                    Object objT7 = uu5Var2.T();
                    if (zG7 || objT7 == jy1Var) {
                        objT7 = new gyd(gt5Var, (byte) 22);
                        uu5Var2.t0(objT7);
                    }
                    et5 et5Var11 = (et5) objT7;
                    boolean zG8 = uu5Var2.g(gt5Var);
                    Object objT8 = uu5Var2.T();
                    if (zG8 || objT8 == jy1Var) {
                        objT8 = new gyd(gt5Var, (byte) 23);
                        uu5Var2.t0(objT8);
                    }
                    et5 et5Var12 = (et5) objT8;
                    boolean zG9 = uu5Var2.g(gt5Var);
                    Object objT9 = uu5Var2.T();
                    if (zG9 || objT9 == jy1Var) {
                        objT9 = new gyd(gt5Var, (byte) 24);
                        uu5Var2.t0(objT9);
                    }
                    et5 et5Var13 = (et5) objT9;
                    boolean zG10 = uu5Var2.g(gt5Var);
                    Object objT10 = uu5Var2.T();
                    if (zG10 || objT10 == jy1Var) {
                        objT10 = new gyd(gt5Var, (byte) 25);
                        uu5Var2.t0(objT10);
                    }
                    et5 et5Var14 = (et5) objT10;
                    boolean zG11 = uu5Var2.g(gt5Var);
                    Object objT11 = uu5Var2.T();
                    if (zG11 || objT11 == jy1Var) {
                        objT11 = new gyd(gt5Var, (byte) 17);
                        uu5Var2.t0(objT11);
                    }
                    et5 et5Var15 = (et5) objT11;
                    boolean zG12 = uu5Var2.g(gt5Var) | uu5Var2.g(hvgVar);
                    Object objT12 = uu5Var2.T();
                    if (zG12 || objT12 == jy1Var) {
                        final byte b5 = 0;
                        objT12 = new et5() { // from class: rwe
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b6 = b5;
                                woi woiVar2 = woi.a;
                                hvg hvgVar2 = hvgVar;
                                gt5 gt5Var2 = gt5Var;
                                switch (b6) {
                                    case 0:
                                        boolean z16 = hvgVar2.a;
                                        boolean z17 = hvgVar2.c;
                                        gt5Var2.j(new bve(z16 && !z17, z17));
                                        break;
                                    case 1:
                                        gt5Var2.j(hvgVar2.h ? uve.a : kue.a);
                                        break;
                                    case 2:
                                        gt5Var2.j(hvgVar2.l ? gwe.a : ite.a);
                                        break;
                                    default:
                                        gt5Var2.j(hvgVar2.m ? hwe.a : ste.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var2.t0(objT12);
                    }
                    et5 et5Var16 = (et5) objT12;
                    boolean zG13 = uu5Var2.g(gt5Var);
                    Object objT13 = uu5Var2.T();
                    if (zG13 || objT13 == jy1Var) {
                        objT13 = new gyd(gt5Var, (byte) 18);
                        uu5Var2.t0(objT13);
                    }
                    et5 et5Var17 = (et5) objT13;
                    boolean zG14 = uu5Var2.g(gt5Var);
                    Object objT14 = uu5Var2.T();
                    if (zG14 || objT14 == jy1Var) {
                        objT14 = new gyd(gt5Var, (byte) 19);
                        uu5Var2.t0(objT14);
                    }
                    c6e.O(cteVar, this.t, z, num, z2, z3, y6jVar, str, z4, et5Var10, et5Var11, et5Var12, et5Var13, et5Var14, et5Var15, et5Var16, et5Var17, et5Var2, fmeVar, et5Var3, et5Var9, z5, et5Var4, et5Var5, z6, i, z7, (et5) objT14, z8, z9, et5Var6, z10, et5Var7, z11, et5Var8, z12, list, z13, z14, z15, wt5Var, uu5Var2, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ zr3(ik4 ik4Var, boolean z, et5 et5Var, et5 et5Var2, gt5 gt5Var, et5 et5Var3, sr9 sr9Var, cz2 cz2Var, int i) {
        this.w = ik4Var;
        this.t = z;
        this.x = et5Var;
        this.y = et5Var2;
        this.z = gt5Var;
        this.A = et5Var3;
        this.u = sr9Var;
        this.v = cz2Var;
    }

    public /* synthetic */ zr3(gt5 gt5Var, xpa xpaVar, cte cteVar, gvg gvgVar, hvg hvgVar, ivg ivgVar, List list, boolean z) {
        this.w = hvgVar;
        this.u = gvgVar;
        this.x = gt5Var;
        this.y = ivgVar;
        this.v = xpaVar;
        this.z = cteVar;
        this.t = z;
        this.A = list;
    }

    public /* synthetic */ zr3(ea6 ea6Var, ArrayList arrayList, qx3 qx3Var, boolean z, cz2 cz2Var, et5 et5Var, msc mscVar, e4a e4aVar) {
        this.w = ea6Var;
        this.u = arrayList;
        this.x = qx3Var;
        this.t = z;
        this.v = cz2Var;
        this.y = et5Var;
        this.z = mscVar;
        this.A = e4aVar;
    }

    public /* synthetic */ zr3(Integer num, boolean z, Integer num2, String str, String str2, Integer num3, tdb tdbVar, sr9 sr9Var, int i) {
        this.w = num;
        this.t = z;
        this.x = num2;
        this.y = str;
        this.v = str2;
        this.z = num3;
        this.A = tdbVar;
        this.u = sr9Var;
    }
}
