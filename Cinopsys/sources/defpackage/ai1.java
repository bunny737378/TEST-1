package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ai1 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ ai1(gt5 gt5Var, List list) {
        this.u = gt5Var;
        this.t = list;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                List list2 = (List) obj;
                list2.getClass();
                gt5Var.j(ql2.f1(list, list2));
                break;
            default:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(list.size(), new pyd(new kge((byte) 24), list, (byte) 6), new sac(list, (byte) 29), new cz2(802480018, true, new u21(list, gt5Var, (byte) 8)));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ai1(List list, gt5 gt5Var) {
        this.t = list;
        this.u = gt5Var;
    }
}
