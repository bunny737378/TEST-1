package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f8c implements ut5 {
    public final /* synthetic */ qt5 A;
    public final /* synthetic */ qt5 B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ float w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ qt5 z;

    public /* synthetic */ f8c(qx3 qx3Var, do2 do2Var, List list, cf4 cf4Var, z3e z3eVar, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var, ArrayList arrayList, float f, e4a e4aVar) {
        this.t = qx3Var;
        this.u = do2Var;
        this.v = list;
        this.x = cf4Var;
        this.y = z3eVar;
        this.z = ut5Var;
        this.A = ut5Var2;
        this.B = wt5Var;
        this.C = arrayList;
        this.w = f;
        this.D = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.D;
        Object obj4 = this.C;
        qt5 qt5Var = this.B;
        qt5 qt5Var2 = this.A;
        qt5 qt5Var3 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.v;
        Object obj8 = this.u;
        Object obj9 = this.t;
        switch (b) {
            case 0:
                v58 v58Var = (v58) obj9;
                lcc lccVar = (lcc) obj8;
                ml7 ml7Var = (ml7) obj7;
                w48 w48Var = (w48) obj6;
                gt5 gt5Var = (gt5) obj5;
                gt5 gt5Var2 = (gt5) qt5Var3;
                gt5 gt5Var3 = (gt5) qt5Var2;
                gt5 gt5Var4 = (gt5) qt5Var;
                d5g d5gVar = (d5g) obj4;
                d5g d5gVar2 = (d5g) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    h9c.i(v58Var, lccVar, ml7Var, this.w, (List) d5gVar.getValue(), (List) d5gVar2.getValue(), w48Var, gt5Var, gt5Var2, gt5Var3, gt5Var4, uu5Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                h9c.i((v58) obj9, (lcc) obj8, (ml7) obj7, this.w, (List) obj4, (List) obj3, (w48) obj6, (gt5) obj5, (gt5) qt5Var3, (gt5) qt5Var2, (gt5) qt5Var, (uu5) obj, nal.K(1));
                break;
            default:
                qx3 qx3Var = (qx3) obj9;
                do2 do2Var = (do2) obj8;
                List list = (List) obj7;
                cf4 cf4Var = (cf4) obj6;
                z3e z3eVar = (z3e) obj5;
                ut5 ut5Var = (ut5) qt5Var3;
                ut5 ut5Var2 = (ut5) qt5Var2;
                wt5 wt5Var = (wt5) qt5Var;
                ArrayList arrayList = (ArrayList) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    sr9 sr9VarB = do2Var.b(1.0f, pr9.q, true);
                    boolean zI = uu5Var2.i(list);
                    Object objT = uu5Var2.T();
                    if (zI || objT == a13.a) {
                        objT = new wt0(list, (byte) 8);
                        uu5Var2.t0(objT);
                    }
                    e77.d(qx3Var, sr9VarB, null, null, 0, 0.0f, null, null, false, (gt5) objT, null, null, null, null, ul8.N(549784151, new n34(list, cf4Var, z3eVar, ut5Var, ut5Var2, wt5Var, arrayList, this.w, e4aVar), uu5Var2), uu5Var2, 0, 196608, 31740);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ f8c(v58 v58Var, lcc lccVar, ml7 ml7Var, float f, w48 w48Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, d5g d5gVar, d5g d5gVar2) {
        this.t = v58Var;
        this.u = lccVar;
        this.v = ml7Var;
        this.w = f;
        this.x = w48Var;
        this.y = gt5Var;
        this.z = gt5Var2;
        this.A = gt5Var3;
        this.B = gt5Var4;
        this.C = d5gVar;
        this.D = d5gVar2;
    }

    public /* synthetic */ f8c(v58 v58Var, lcc lccVar, ml7 ml7Var, float f, List list, List list2, w48 w48Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, int i) {
        this.t = v58Var;
        this.u = lccVar;
        this.v = ml7Var;
        this.w = f;
        this.C = list;
        this.D = list2;
        this.x = w48Var;
        this.y = gt5Var;
        this.z = gt5Var2;
        this.A = gt5Var3;
        this.B = gt5Var4;
    }
}
