package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dmc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wlc t;

    public /* synthetic */ dmc(wlc wlcVar, byte b) {
        this.q = b;
        this.t = wlcVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        wlc wlcVar = this.t;
        switch (b) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                xva xvaVar = new xva(wlcVar, map, (byte) 18);
                gt5 gt5Var = wlcVar.h;
                emc emcVar = (emc) wlcVar.i;
                zg1.g(new bmc(new cmc(emcVar.a, emcVar.b, "inapp", emcVar.c), xvaVar, gt5Var, (sh1) wlcVar.j, wlcVar.c));
                break;
            default:
                ((xg1) obj).getClass();
                dmc dmcVar = new dmc(wlcVar, (byte) 0);
                gt5 gt5Var2 = wlcVar.h;
                emc emcVar2 = (emc) wlcVar.i;
                zg1.g(new bmc(new cmc(emcVar2.a, emcVar2.b, "subs", emcVar2.c), dmcVar, gt5Var2, (sh1) wlcVar.j, wlcVar.c));
                break;
        }
        return woiVar;
    }
}
