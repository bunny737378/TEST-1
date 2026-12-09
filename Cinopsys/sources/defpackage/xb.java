package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xb implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;

    public /* synthetic */ xb(int i, int i2) {
        this.q = (byte) 1;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        int i2 = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                ac.b(i2, i, uu5Var, nal.K(1));
                break;
            case 1:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    gq4.a(i2, i, uu5Var, 0);
                }
                break;
            case 2:
                num.getClass();
                gq4.a(i2, i, uu5Var, nal.K(1));
                break;
            case 3:
                num.getClass();
                h6e.q(i2, i, uu5Var, nal.K(1));
                break;
            default:
                num.getClass();
                lri.f(i2, i, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xb(int i, int i2, int i3, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
    }
}
