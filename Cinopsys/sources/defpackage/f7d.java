package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f7d implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ l8d u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ Enum w;
    public final /* synthetic */ pzi x;

    public /* synthetic */ f7d(Enum r1, int i, pzi pziVar, l8d l8dVar, e4a e4aVar, byte b) {
        this.q = b;
        this.w = r1;
        this.t = i;
        this.x = pziVar;
        this.u = l8dVar;
        this.v = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        l8d l8dVar = this.u;
        jy1 jy1Var = a13.a;
        int i = this.t;
        Enum r9 = this.w;
        e4a e4aVar = this.v;
        pzi pziVar = this.x;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Number) obj2).intValue();
                i7d i7dVar = (i7d) pziVar;
                cyb cybVar = (cyb) r9;
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    int i2 = i + 1;
                    boolean z = !((g7d) e4aVar.getValue()).c.contains(cybVar);
                    boolean zI = uu5Var.i(i7dVar) | uu5Var.e(cybVar.ordinal());
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new dbc(i7dVar, cybVar, (byte) 18);
                        uu5Var.t0(objT);
                    }
                    dbb.g(cybVar, i2, z, (gt5) objT, f8d.c(l8dVar, uu5Var, 1), null, uu5Var, 0);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                e8d e8dVar = (e8d) pziVar;
                xtc xtcVar = (xtc) r9;
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    wv0 wv0Var = ((d8d) e4aVar.getValue()).d;
                    int i3 = i + 1;
                    boolean z2 = !((d8d) e4aVar.getValue()).c.contains(xtcVar);
                    boolean zI2 = uu5Var2.i(e8dVar) | uu5Var2.e(xtcVar.ordinal());
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new dbc(e8dVar, xtcVar, (byte) 23);
                        uu5Var2.t0(objT2);
                    }
                    fcb.o(xtcVar, wv0Var, i3, z2, (gt5) objT2, f8d.c(l8dVar, uu5Var2, 1), null, uu5Var2, 0);
                }
                break;
        }
        return woiVar;
    }
}
