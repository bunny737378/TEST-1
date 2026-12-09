package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fk7 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 3;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ fk7(i4 i4Var, gt5 gt5Var, boolean z, wv0 wv0Var, List list, Map map, gt5 gt5Var2, ut5 ut5Var, et5 et5Var, int i) {
        this.u = i4Var;
        this.B = gt5Var;
        this.t = z;
        this.v = wv0Var;
        this.w = list;
        this.x = map;
        this.y = gt5Var2;
        this.z = ut5Var;
        this.A = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        int iIntValue;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        Object obj9 = this.B;
        Object obj10 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                gk7.e((sr9) obj10, (do7) obj8, (s1b) obj7, (de0) obj6, (qg1) obj5, (bg5) obj4, this.t, (vu) obj3, (gt5) obj9, (uu5) obj, nal.K(1));
                break;
            case 1:
                tdb tdbVar = (tdb) obj10;
                Integer num = (Integer) obj8;
                Integer num2 = (Integer) obj7;
                Integer num3 = (Integer) obj6;
                String str = (String) obj5;
                String str2 = (String) obj4;
                Integer num4 = (Integer) obj3;
                Double d = (Double) obj9;
                uu5 uu5Var = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = leg.F0(pr9Var, 16.0f);
                    bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
                    u03.d.getClass();
                    uu5Var.m0();
                    boolean z = uu5Var.T;
                    za7 za7Var = ci7.l0;
                    if (z) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var, numValueOf);
                    tl8.K(uu5Var);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    qg1 qg1Var = xe8.E;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var, 48);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, xhdVarA);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    avc.b(num2, this.t, num3, str, str2, num4, tdbVar, bvc.h(uu5Var, sr9VarF2, e00Var4, 1.0f, true), uu5Var, 0);
                    if (num == null || 1 > (iIntValue = num.intValue()) || iIntValue >= 11) {
                        i = 0;
                        uu5Var.i0(1452127901);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1452045255);
                        i = 0;
                        avc.e(num.intValue(), d, uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    avc.f(tdbVar, num, null, uu5Var, i);
                    uu5Var.r(true);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                o2e.m((String) obj8, this.t, (String) obj7, (String) obj6, (String) obj5, (et5) obj4, (et5) obj3, (sr9) obj10, (Integer) obj9, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.a((i4) obj10, (gt5) obj9, this.t, (wv0) obj8, (List) obj7, (Map) obj6, (gt5) obj5, (ut5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fk7(sr9 sr9Var, do7 do7Var, s1b s1bVar, de0 de0Var, qg1 qg1Var, bg5 bg5Var, boolean z, vu vuVar, gt5 gt5Var, int i) {
        this.u = sr9Var;
        this.v = do7Var;
        this.w = s1bVar;
        this.x = de0Var;
        this.y = qg1Var;
        this.z = bg5Var;
        this.t = z;
        this.A = vuVar;
        this.B = gt5Var;
    }

    public /* synthetic */ fk7(tdb tdbVar, Integer num, Integer num2, boolean z, Integer num3, String str, String str2, Integer num4, Double d) {
        this.u = tdbVar;
        this.v = num;
        this.w = num2;
        this.t = z;
        this.x = num3;
        this.y = str;
        this.z = str2;
        this.A = num4;
        this.B = d;
    }

    public /* synthetic */ fk7(String str, boolean z, String str2, String str3, String str4, et5 et5Var, et5 et5Var2, sr9 sr9Var, Integer num, int i) {
        this.v = str;
        this.t = z;
        this.w = str2;
        this.x = str3;
        this.y = str4;
        this.z = et5Var;
        this.A = et5Var2;
        this.u = sr9Var;
        this.B = num;
    }
}
