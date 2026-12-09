package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nt0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ bu0 u;

    public /* synthetic */ nt0(gt5 gt5Var, bu0 bu0Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = bu0Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        bu0 bu0Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                bu0Var.getClass();
                List list = bu0.h;
                gt5Var.j(ae0.n(eqc.q, bu0Var.g, Integer.valueOf(bu0Var.a), 108));
                break;
            case 1:
                gt5Var.j(bu0Var);
                break;
            default:
                gt5Var.j(bu0Var);
                break;
        }
        return woiVar;
    }
}
