package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h26 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;

    public /* synthetic */ h26(cz2 cz2Var) {
        this.q = (byte) 0;
        this.t = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    cz2Var.g(aid.a, uu5Var, 0);
                }
                break;
            case 1:
                num.getClass();
                n86.c(cz2Var, uu5Var, nal.K(7));
                break;
            case 2:
                num.getClass();
                dtk.c(cz2Var, uu5Var, nal.K(7));
                break;
            case 3:
                num.getClass();
                e9e.c(cz2Var, uu5Var, nal.K(7));
                break;
            case 4:
                num.getClass();
                dpb.a(cz2Var, uu5Var, nal.K(7));
                break;
            default:
                num.getClass();
                hqe.b(cz2Var, uu5Var, nal.K(7));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ h26(cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = cz2Var;
    }
}
