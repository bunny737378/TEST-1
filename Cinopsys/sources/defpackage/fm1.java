package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;

    public /* synthetic */ fm1(float f, float f2) {
        this.t = f;
        this.u = f2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.u;
        float f2 = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    tn1.a(0, uu5Var, ttf.q(pr9.q, f2, f));
                }
                break;
            default:
                num.getClass();
                sy1.r(f2, f, uu5Var, nal.K(55));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fm1(float f, float f2, int i) {
        this.t = f;
        this.u = f2;
    }
}
