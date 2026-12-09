package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iz1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ boolean v;

    public /* synthetic */ iz1(et5 et5Var, boolean z, et5 et5Var2) {
        this.q = (byte) 2;
        this.t = et5Var;
        this.v = z;
        this.u = et5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        et5 et5Var = this.t;
        woi woiVar = woi.a;
        et5 et5Var2 = this.u;
        boolean z = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                jz1.a(nal.K(385), et5Var, et5Var2, (uu5) obj, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                jz1.a(nal.K(385), et5Var, et5Var2, (uu5) obj, z);
                break;
            case 2:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 0;
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    et5 et5Var3 = this.t;
                    qf2.a(et5Var3, null, null, 0L, null, null, null, ul8.N(-1621263865, new ua2(z, et5Var3, et5Var2, b2), uu5Var), uu5Var, 12582912, 126);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                sy1.a(nal.K(1), et5Var, et5Var2, (uu5) obj, z);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ iz1(et5 et5Var, et5 et5Var2, boolean z, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = et5Var2;
        this.v = z;
    }

    public /* synthetic */ iz1(boolean z, et5 et5Var, et5 et5Var2, int i) {
        this.q = (byte) 3;
        this.v = z;
        this.t = et5Var;
        this.u = et5Var2;
    }
}
