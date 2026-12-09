package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o6h implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ j7a t;
    public final /* synthetic */ cz2 u;

    public /* synthetic */ o6h(j7a j7aVar, cz2 cz2Var) {
        this.t = j7aVar;
        this.u = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.u;
        j7a j7aVar = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    v8k.a(j7aVar, cz2Var, uu5Var, 0);
                }
                break;
            default:
                num.getClass();
                v8k.a(j7aVar, cz2Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ o6h(j7a j7aVar, cz2 cz2Var, int i) {
        this.t = j7aVar;
        this.u = cz2Var;
    }
}
