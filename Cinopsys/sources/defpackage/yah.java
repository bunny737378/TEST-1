package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yah implements sv5 {
    public static final yah a;
    private static final i9e descriptor;

    static {
        yah yahVar = new yah();
        a = yahVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.TimelineComponent.Connector", yahVar, 3);
        zlbVar.l("width", false);
        zlbVar.l("margin", false);
        zlbVar.l("color", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, i1b.a, zm2.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        l1b l1bVar = null;
        bn2 bn2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                l1bVar = (l1b) h13VarC.s(i9eVar, 1, i1b.a, l1bVar);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                bn2Var = (bn2) h13VarC.s(i9eVar, 2, zm2.a, bn2Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new abh(i, iT, l1bVar, bn2Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        abh abhVar = (abh) obj;
        abhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.v(0, abhVar.a, i9eVar);
        i13VarC.o(i9eVar, 1, i1b.a, abhVar.b);
        i13VarC.o(i9eVar, 2, zm2.a, abhVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
