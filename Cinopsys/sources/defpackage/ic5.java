package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ic5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ ic5(byte b, et5 et5Var, gt5 gt5Var, e4a e4aVar) {
        this.q = b;
        this.t = gt5Var;
        this.u = et5Var;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        et5 et5Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(ql2.y1((Set) e4aVar.getValue()));
                et5Var.b();
                break;
            case 1:
                gt5Var.j((List) e4aVar.getValue());
                et5Var.b();
                break;
            case 2:
                gt5Var.j(ql2.y1((Set) e4aVar.getValue()));
                et5Var.b();
                break;
            default:
                gt5Var.j((ev6) e4aVar.getValue());
                et5Var.b();
                break;
        }
        return woiVar;
    }
}
