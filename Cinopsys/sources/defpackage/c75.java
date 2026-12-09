package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c75 implements wt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public c75(rl7 rl7Var, w35 w35Var, int i) {
        this.u = rl7Var;
        this.v = w35Var;
        this.t = i;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj5 = this.u;
        Object obj6 = this.v;
        byte b2 = 4;
        switch (b) {
            case 0:
                l8d l8dVar = (l8d) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Number) obj4).intValue();
                l8dVar.getClass();
                int i2 = (iIntValue & 6) == 0 ? (uu5Var.g(l8dVar) ? (byte) 4 : (byte) 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i2 |= uu5Var.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    f8d.a(zBooleanValue, ((rl7) obj5).a(leg.H0(ttf.f(pr9.q, 1.0f), 12.0f, 0.0f, 2), ayc.e0(0.0f, 400.0f, null, 5), ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), ayc.e0(0.0f, 400.0f, null, 5)), ul8.N(-1588148720, new b75((w35) obj6, i, l8dVar), uu5Var), uu5Var, ((i2 >> 3) & 14) | 384);
                }
                break;
            default:
                rl7 rl7Var = (rl7) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                gt5 gt5Var = (gt5) obj6;
                int i3 = (iIntValue3 & 6) == 0 ? (uu5Var2.g(rl7Var) ? 4 : 2) | iIntValue3 : iIntValue3;
                if ((iIntValue3 & 48) == 0) {
                    i3 |= uu5Var2.e(iIntValue2) ? 32 : 16;
                }
                if (!uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    h0e h0eVar = (h0e) ((List) obj5).get(iIntValue2);
                    uu5Var2.i0(278474383);
                    String strC = bjb.C(h0eVar.a, "S");
                    String str = h0eVar.b + "/" + h0eVar.c;
                    boolean z = h0eVar.a == i;
                    boolean zG = uu5Var2.g(gt5Var) | uu5Var2.i(h0eVar);
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        objT = new rkc(gt5Var, h0eVar, b2);
                        uu5Var2.t0(objT);
                    }
                    syd.w(strC, str, z, (et5) objT, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }

    public c75(List list, int i, gt5 gt5Var) {
        this.u = list;
        this.t = i;
        this.v = gt5Var;
    }
}
