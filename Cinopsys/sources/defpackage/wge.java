package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wge implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ String u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ wge(gt5 gt5Var, String str, boolean z) {
        this.t = z;
        this.u = str;
        this.v = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        boolean z = this.t;
        String str = this.u;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    a7e.a0(0, gt5Var, uu5Var, str, z);
                }
                break;
            case 1:
                num.getClass();
                a7e.a0(nal.K(1), gt5Var, uu5Var, str, z);
                break;
            default:
                num.getClass();
                a7e.n0(nal.K(1), gt5Var, uu5Var, str, z);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ wge(String str, boolean z, gt5 gt5Var, int i) {
        this.u = str;
        this.t = z;
        this.v = gt5Var;
    }

    public /* synthetic */ wge(boolean z, String str, gt5 gt5Var, int i) {
        this.t = z;
        this.u = str;
        this.v = gt5Var;
    }
}
