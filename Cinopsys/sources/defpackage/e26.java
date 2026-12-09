package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e26 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ea6 t;
    public final /* synthetic */ yqd u;
    public final /* synthetic */ cz2 v;

    public /* synthetic */ e26(ea6 ea6Var, yqd yqdVar, cz2 cz2Var) {
        this.q = (byte) 0;
        this.t = ea6Var;
        this.u = yqdVar;
        this.v = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.v;
        yqd yqdVar = this.u;
        ea6 ea6Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    m26.e(ea6Var, yqdVar, ul8.N(-527204671, new gm(cz2Var, (byte) 15), uu5Var), uu5Var, 384);
                }
                break;
            case 1:
                num.getClass();
                m26.e(ea6Var, yqdVar, cz2Var, uu5Var, nal.K(385));
                break;
            default:
                num.getClass();
                m26.e(ea6Var, yqdVar, cz2Var, uu5Var, nal.K(385));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ e26(ea6 ea6Var, yqd yqdVar, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = ea6Var;
        this.u = yqdVar;
        this.v = cz2Var;
    }
}
