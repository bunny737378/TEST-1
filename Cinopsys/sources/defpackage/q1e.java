package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q1e implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ String w;
    public final /* synthetic */ String x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ q1e(String str, he6 he6Var, boolean z, gt5 gt5Var, poh pohVar, String str2, gt5 gt5Var2, do7 do7Var, String str3) {
        this.w = str;
        this.z = he6Var;
        this.t = z;
        this.u = gt5Var;
        this.A = pohVar;
        this.x = str2;
        this.v = gt5Var2;
        this.B = do7Var;
        this.y = str3;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        poh pohVar;
        uu5 uu5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        switch (b) {
            case 0:
                he6 he6Var = (he6) obj7;
                poh pohVar2 = (poh) obj6;
                do7 do7Var = (do7) obj5;
                String str = (String) obj8;
                ((Integer) obj2).getClass();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((rl7) obj).getClass();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                    int i = he6Var.d;
                    int i2 = he6Var.c;
                    boolean zE = uu5Var2.e(pohVar2 == null ? -1 : pohVar2.ordinal());
                    String str2 = this.x;
                    boolean zG = zE | uu5Var2.g(str2);
                    gt5 gt5Var = this.u;
                    boolean zG2 = zG | uu5Var2.g(gt5Var);
                    gt5 gt5Var2 = this.v;
                    boolean zG3 = zG2 | uu5Var2.g(gt5Var2);
                    String str3 = this.w;
                    boolean zG4 = zG3 | uu5Var2.g(str3);
                    Object objT = uu5Var2.T();
                    if (zG4 || objT == jy1Var) {
                        pohVar = pohVar2;
                        ku kuVar = new ku(pohVar, str2, gt5Var, gt5Var2, str3, (byte) 5);
                        uu5Var2.t0(kuVar);
                        objT = kuVar;
                    } else {
                        pohVar = pohVar2;
                    }
                    o2e.i(str3, i, i2, this.t, (et5) objT, m26.n(do7Var, str, "history_header", uu5Var2), pohVar, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            default:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                v2 v2Var = (v2) obj8;
                tdb tdbVar = (tdb) obj7;
                Integer num = (Integer) obj6;
                e4a e4aVar = (e4a) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                pg1 pg1Var = xe8.G;
                ((m00) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var3.h(zBooleanValue) ? 32 : 16;
                }
                int i3 = iIntValue2;
                if (uu5Var3.Y(i3 & 1, (i3 & 145) != 144)) {
                    pr9 pr9Var = pr9.q;
                    za7 za7Var = ci7.l0;
                    if (zBooleanValue) {
                        uu5Var3.i0(1497610275);
                        bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var3, 6);
                        int iHashCode = Long.hashCode(uu5Var3.U);
                        scb scbVarM = uu5Var3.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var4, uu5Var3, bo2VarA);
                        tl8.P(e00Var3, uu5Var3, scbVarM);
                        tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
                        tl8.P(e00Var, uu5Var3, sr9VarF0);
                        uu5Var3.i0(-1517792497);
                        for (int i4 = 0; i4 < 3; i4++) {
                            tn1.a(0, uu5Var3, ere.g(uu5Var3, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(ttf.f(pr9Var, 1.0f), 48.0f))));
                        }
                        lra.x(uu5Var3, false, true, false);
                    } else {
                        uu5Var3.i0(1498126859);
                        List listN1 = this.t ? ql2.n1(v2Var, new fvc((byte) 27)) : ql2.n1(v2Var, new fvc((byte) 28));
                        bo2 bo2VarA2 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var3, 6);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var4, uu5Var3, bo2VarA2);
                        tl8.P(e00Var3, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
                        Iterator itP = b3.p(uu5Var3, sr9VarF1, e00Var, 2060845904, listN1);
                        while (itP.hasNext()) {
                            final d0e d0eVar = (d0e) itP.next();
                            h0e h0eVar = (h0e) tdbVar.get(Integer.valueOf(d0eVar.a));
                            boolean z = num != null && num.intValue() == d0eVar.a;
                            int iOrdinal = ((r0e) e4aVar.getValue()).ordinal();
                            final gt5 gt5Var3 = this.u;
                            final gt5 gt5Var4 = this.v;
                            if (iOrdinal != 0) {
                                final byte b2 = 2;
                                if (iOrdinal != 1 && iOrdinal != 2) {
                                    throw q8k.g(-929668819, uu5Var3, false);
                                }
                                uu5Var3.i0(-929651950);
                                boolean z2 = ((r0e) e4aVar.getValue()) == r0e.v;
                                boolean zG5 = uu5Var3.g(gt5Var3) | uu5Var3.i(d0eVar);
                                Object objT2 = uu5Var3.T();
                                if (zG5 || objT2 == jy1Var) {
                                    objT2 = new et5() { // from class: wwe
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b3 = b2;
                                            woi woiVar2 = woi.a;
                                            d0e d0eVar2 = d0eVar;
                                            gt5 gt5Var5 = gt5Var3;
                                            switch (b3) {
                                                case 0:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                case 1:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                                case 2:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                default:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                            }
                                            return woiVar2;
                                        }
                                    };
                                    uu5Var3.t0(objT2);
                                }
                                et5 et5Var = (et5) objT2;
                                boolean zG6 = uu5Var3.g(gt5Var4) | uu5Var3.i(d0eVar);
                                Object objT3 = uu5Var3.T();
                                if (zG6 || objT3 == jy1Var) {
                                    final byte b3 = 3;
                                    objT3 = new et5() { // from class: wwe
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b4 = b3;
                                            woi woiVar2 = woi.a;
                                            d0e d0eVar2 = d0eVar;
                                            gt5 gt5Var5 = gt5Var4;
                                            switch (b4) {
                                                case 0:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                case 1:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                                case 2:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                default:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                            }
                                            return woiVar2;
                                        }
                                    };
                                    uu5Var3.t0(objT3);
                                }
                                uu5 uu5Var4 = uu5Var3;
                                c6e.l(d0eVar, this.w, this.x, z2, h0eVar, z, et5Var, (et5) objT3, uu5Var4, 0);
                                uu5Var = uu5Var4;
                                uu5Var.r(false);
                            } else {
                                uu5Var = uu5Var3;
                                uu5Var.i0(-929667133);
                                boolean zG7 = uu5Var.g(gt5Var3) | uu5Var.i(d0eVar);
                                Object objT4 = uu5Var.T();
                                if (zG7 || objT4 == jy1Var) {
                                    final byte b4 = 0;
                                    objT4 = new et5() { // from class: wwe
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b5 = b4;
                                            woi woiVar2 = woi.a;
                                            d0e d0eVar2 = d0eVar;
                                            gt5 gt5Var5 = gt5Var3;
                                            switch (b5) {
                                                case 0:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                case 1:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                                case 2:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                default:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                            }
                                            return woiVar2;
                                        }
                                    };
                                    uu5Var.t0(objT4);
                                }
                                et5 et5Var2 = (et5) objT4;
                                boolean zG8 = uu5Var.g(gt5Var4) | uu5Var.i(d0eVar);
                                Object objT5 = uu5Var.T();
                                if (zG8 || objT5 == jy1Var) {
                                    final byte b5 = 1;
                                    objT5 = new et5() { // from class: wwe
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            byte b6 = b5;
                                            woi woiVar2 = woi.a;
                                            d0e d0eVar2 = d0eVar;
                                            gt5 gt5Var5 = gt5Var4;
                                            switch (b6) {
                                                case 0:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                case 1:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                                case 2:
                                                    gt5Var5.j(Integer.valueOf(d0eVar2.a));
                                                    break;
                                                default:
                                                    gt5Var5.j(d0eVar2);
                                                    break;
                                            }
                                            return woiVar2;
                                        }
                                    };
                                    uu5Var.t0(objT5);
                                }
                                c6e.m(d0eVar, h0eVar, z, et5Var2, (et5) objT5, uu5Var, 0);
                                uu5Var.r(false);
                            }
                            uu5Var3 = uu5Var;
                        }
                        lra.x(uu5Var3, false, true, false);
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ q1e(boolean z, v2 v2Var, tdb tdbVar, Integer num, gt5 gt5Var, gt5 gt5Var2, String str, String str2, e4a e4aVar) {
        this.t = z;
        this.y = v2Var;
        this.z = tdbVar;
        this.A = num;
        this.u = gt5Var;
        this.v = gt5Var2;
        this.w = str;
        this.x = str2;
        this.B = e4aVar;
    }
}
