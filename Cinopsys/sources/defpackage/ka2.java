package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ka2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ cz2 u;

    public /* synthetic */ ka2(long j, cz2 cz2Var, int i) {
        this.q = (byte) 2;
        this.t = j;
        this.u = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.u;
        long j = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    ick.c(lra.j(j, a73.a), cz2Var, uu5Var, 8);
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                if (!uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    h7e.f(j, cz2Var, uu5Var, 0);
                }
                break;
            default:
                num.getClass();
                h7e.f(j, cz2Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ka2(long j, cz2 cz2Var, byte b) {
        this.q = b;
        this.t = j;
        this.u = cz2Var;
    }
}
