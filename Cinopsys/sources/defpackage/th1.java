package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class th1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ ki1 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ th1(boolean z, ki1 ki1Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = z;
        this.u = ki1Var;
        this.v = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        ki1 ki1Var = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                if (z) {
                    ki1Var.C(false);
                }
                gt5Var.j(ujcVar);
                break;
            default:
                bh1 bh1Var = (bh1) obj;
                bh1Var.getClass();
                if (z) {
                    ki1Var.C(true);
                }
                String str = bh1Var.a;
                str.getClass();
                gt5Var.j(str);
                break;
        }
        return woiVar;
    }
}
