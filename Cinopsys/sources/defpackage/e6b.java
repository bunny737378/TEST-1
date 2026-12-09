package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e6b implements sv5 {
    public static final e6b a;
    private static final i9e descriptor;

    static {
        e6b e6bVar = new e6b();
        a = e6bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialWebViewComponent", e6bVar, 1);
        zlbVar.l("visible", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(al1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new g6b(i, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        g6b g6bVar = (g6b) obj;
        g6bVar.getClass();
        Boolean bool = g6bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(bool, Boolean.TRUE)) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
