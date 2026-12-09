package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ak0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ long u;

    public /* synthetic */ ak0(byte b, long j, String str) {
        this.q = b;
        this.t = str;
        this.u = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        long j = this.u;
        String str = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ok0.d(str, j, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                hoe.k(str, j, (uu5) obj, nal.K(1));
                break;
            case 2:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    r4h.b(this.t, leg.G0(pr9Var, 7.0f, 2.0f), this.u, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.o, uu5Var, 1572912, 0, 131000);
                }
                break;
            case 3:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    r4h.b(this.t, leg.G0(pr9Var, 8.0f, 3.0f), this.u, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.n, uu5Var2, 1572912, 0, 131000);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.V(str, j, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ak0(String str, long j, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = j;
    }
}
