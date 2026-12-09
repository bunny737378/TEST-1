package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ze6 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ ne6 t;

    public /* synthetic */ ze6(ne6 ne6Var) {
        this.t = ne6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        ne6 ne6Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    zr4.h(ne6Var, ne6Var.g, ttf.d(pr9.q, 1.0f), uu5Var, 384);
                }
                break;
            default:
                num.getClass();
                gk7.h(ne6Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ze6(ne6 ne6Var, int i) {
        this.t = ne6Var;
    }
}
