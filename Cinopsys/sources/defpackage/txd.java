package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class txd implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ vt5 v;

    public /* synthetic */ txd(Context context, e4a e4aVar, vt5 vt5Var, byte b) {
        this.q = b;
        this.t = context;
        this.u = e4aVar;
        this.v = vt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        ane aneVar = ane.u;
        ane aneVar2 = ane.v;
        woi woiVar = woi.a;
        vt5 vt5Var = this.v;
        e4a e4aVar = this.u;
        Context context = this.t;
        String str = (String) obj;
        Integer num = (Integer) obj2;
        num.getClass();
        Integer num2 = (Integer) obj3;
        num2.getClass();
        switch (b) {
            case 0:
                str.getClass();
                wv0 wv0Var = ((tyd) e4aVar.getValue()).t0;
                context.getClass();
                if (!yy1.q0(wv0Var)) {
                    vt5Var.g(str, num, num2);
                } else {
                    String str2 = bne.a;
                    if (((tyd) e4aVar.getValue()).q) {
                        aneVar = aneVar2;
                    }
                    ez1.P(context, bne.l(aneVar, str, ((tyd) e4aVar.getValue()).p));
                }
                break;
            default:
                str.getClass();
                wv0 wv0Var2 = ((tyd) e4aVar.getValue()).t0;
                context.getClass();
                if (!yy1.q0(wv0Var2)) {
                    vt5Var.g(str, num, num2);
                } else {
                    String str3 = bne.a;
                    if (((tyd) e4aVar.getValue()).q) {
                        aneVar = aneVar2;
                    }
                    ez1.P(context, bne.l(aneVar, str, ((tyd) e4aVar.getValue()).p));
                }
                break;
        }
        return woiVar;
    }
}
