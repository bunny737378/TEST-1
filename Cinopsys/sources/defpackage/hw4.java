package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hw4 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ w1g t;

    public /* synthetic */ hw4(w1g w1gVar) {
        this.t = w1gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        w1g w1gVar = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    qw4.s(w1gVar, uu5Var, 0);
                }
                break;
            default:
                num.getClass();
                qw4.s(w1gVar, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
