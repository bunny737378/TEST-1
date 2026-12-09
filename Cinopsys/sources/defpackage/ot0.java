package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ot0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ bu0 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ ot0(bu0 bu0Var, gt5 gt5Var) {
        this.q = (byte) 1;
        this.t = bu0Var;
        this.u = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        switch (b) {
            case 0:
                gt5Var.j(bu0.a(this.t, 0, 0, 0, 0, ((Boolean) obj).booleanValue(), 63));
                break;
            case 1:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                List list = bu0.h;
                mn7Var.u0(list.size(), null, new h6(list, (byte) 7), new cz2(802480018, true, new zt0(list, this.t, gt5Var, (byte) 0)));
                break;
            case 2:
                gt5Var.j(bu0.a(this.t, 0, ((Integer) obj).intValue(), 0, 0, false, 123));
                break;
            case 3:
                gt5Var.j(bu0.a(this.t, 0, 0, ((Integer) obj).intValue(), 0, false, 119));
                break;
            default:
                gt5Var.j(bu0.a(this.t, 0, 0, 0, ((Integer) obj).intValue(), false, 111));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ot0(gt5 gt5Var, bu0 bu0Var, byte b) {
        this.q = b;
        this.u = gt5Var;
        this.t = bu0Var;
    }
}
