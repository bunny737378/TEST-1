package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fz9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ fz9(List list, gt5 gt5Var, gt5 gt5Var2, int i, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = gt5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        gt5 gt5Var2 = this.u;
        List list = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                xg7.P(list, gt5Var2, gt5Var, uu5Var, nal.K(1));
                break;
            case 1:
                xg7.P(list, gt5Var2, gt5Var, uu5Var, nal.K(1));
                break;
            case 2:
                c6e.k(list, gt5Var2, gt5Var, uu5Var, nal.K(1));
                break;
            default:
                c6e.k(list, gt5Var2, gt5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
