package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g64 implements sv5 {
    public static final g64 a;
    private static final i9e descriptor;

    static {
        g64 g64Var = new g64();
        a = g64Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.sdksettings.DiagnosticsSettings", g64Var, 1);
        zlbVar.l("enabled", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(fcg.a)};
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
                bool = (Boolean) h13VarC.y(i9eVar, 0, fcg.a, bool);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new i64(i, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i64 i64Var = (i64) obj;
        i64Var.getClass();
        Boolean bool = i64Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 0, fcg.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
