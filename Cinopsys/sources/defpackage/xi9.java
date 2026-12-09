package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xi9 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ kj9 t;
    public final /* synthetic */ ej9 u;
    public final /* synthetic */ li9 v;

    public /* synthetic */ xi9(kj9 kj9Var, ej9 ej9Var, li9 li9Var) {
        this.t = kj9Var;
        this.u = ej9Var;
        this.v = li9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        li9 li9Var = this.v;
        ej9 ej9Var = this.u;
        kj9 kj9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    xg7.q(kj9Var, ej9Var, li9Var, uu5Var, 0);
                }
                break;
            default:
                num.getClass();
                xg7.q(kj9Var, ej9Var, li9Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xi9(kj9 kj9Var, ej9 ej9Var, li9 li9Var, int i) {
        this.t = kj9Var;
        this.u = ej9Var;
        this.v = li9Var;
    }
}
