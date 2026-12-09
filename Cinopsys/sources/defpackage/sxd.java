package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sxd implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ ut5 v;

    public /* synthetic */ sxd(Context context, e4a e4aVar, ut5 ut5Var, byte b) {
        this.q = b;
        this.t = context;
        this.u = e4aVar;
        this.v = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        ut5 ut5Var = this.v;
        e4a e4aVar = this.u;
        Context context = this.t;
        String str = (String) obj;
        Integer num = (Integer) obj2;
        num.getClass();
        switch (b) {
            case 0:
                str.getClass();
                wv0 wv0Var = ((tyd) e4aVar.getValue()).t0;
                context.getClass();
                if (!yy1.q0(wv0Var)) {
                    ut5Var.p(str, num);
                } else {
                    String str2 = bne.a;
                    ez1.P(context, bne.l(((tyd) e4aVar.getValue()).q ? ane.v : ane.u, str, ((tyd) e4aVar.getValue()).p));
                }
                break;
            default:
                str.getClass();
                wv0 wv0Var2 = ((nxe) e4aVar.getValue()).e;
                context.getClass();
                wv0Var2.getClass();
                if (!yy1.q0(wv0Var2)) {
                    ut5Var.p(str, num);
                } else {
                    cte cteVar = ((nxe) e4aVar.getValue()).d;
                    ez1.P(context, cteVar != null ? c6e.v0(cteVar) : "");
                }
                break;
        }
        return woiVar;
    }
}
