package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wub implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ boolean v;

    public /* synthetic */ wub(et5 et5Var, long j, boolean z, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = j;
        this.v = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.v;
        long j = this.u;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    ick.g(this.t, null, false, null, null, null, ul8.N(-452124526, new gb6((byte) 2, j, z), uu5Var), uu5Var, 1572864, 62);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    ick.g(this.t, null, false, null, null, null, ul8.N(-236499292, new gb6((byte) 5, j, z), uu5Var2), uu5Var2, 1572864, 62);
                }
                break;
            default:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    ick.g(this.t, null, false, null, null, null, ul8.N(1496112887, new gb6((byte) 3, j, z), uu5Var3), uu5Var3, 1572864, 62);
                }
                break;
        }
        return woiVar;
    }
}
