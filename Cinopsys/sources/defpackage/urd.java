package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class urd implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vrd t;

    public /* synthetic */ urd(vrd vrdVar, byte b) {
        this.q = b;
        this.t = vrdVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        vrd vrdVar = this.t;
        lg2 lg2Var = (lg2) obj;
        switch (b) {
            case 0:
                lg2Var.getClass();
                lg2Var.a("type", ocg.b, (12 & 8) == 0);
                lg2Var.a("value", zsk.i("kotlinx.serialization.Sealed<" + vrdVar.a.d() + '>', m9e.E, new i9e[0], new urd(vrdVar, (byte) 1)), (12 & 8) == 0);
                List list = vrdVar.b;
                list.getClass();
                lg2Var.b = list;
                break;
            default:
                lg2Var.getClass();
                for (Map.Entry entry : vrdVar.e.entrySet()) {
                    lg2Var.a((String) entry.getKey(), ((id7) entry.getValue()).e(), (12 & 8) == 0);
                }
                break;
        }
        return woiVar;
    }
}
