package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class pc3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ojd t;

    public /* synthetic */ pc3(ojd ojdVar, byte b) {
        this.q = b;
        this.t = ojdVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ojd ojdVar = this.t;
        switch (b) {
            case 0:
                tjc tjcVar = (tjc) obj;
                tjcVar.getClass();
                ojdVar.f(new acd(new xjc(tjcVar)));
                break;
            case 1:
                List list = (List) obj;
                list.getClass();
                ojdVar.f(list);
                break;
            case 2:
                tjc tjcVar2 = (tjc) obj;
                tjcVar2.getClass();
                ojdVar.f(new acd(new xjc(tjcVar2)));
                break;
            default:
                ol3 ol3Var = (ol3) obj;
                ol3Var.getClass();
                ojdVar.f(ol3Var);
                break;
        }
        return woiVar;
    }
}
