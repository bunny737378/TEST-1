package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l6h implements sv5 {
    public static final l6h a;
    private static final i9e descriptor;

    static {
        l6h l6hVar = new l6h();
        a = l6hVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls", l6hVar, 2);
        zlbVar.l("light", false);
        zlbVar.l("dark", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ew6 ew6Var = ew6.a;
        return new id7[]{ew6Var, rn3.C(ew6Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        gw6 gw6Var = null;
        gw6 gw6Var2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                gw6Var = (gw6) h13VarC.s(i9eVar, 0, ew6.a, gw6Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                gw6Var2 = (gw6) h13VarC.y(i9eVar, 1, ew6.a, gw6Var2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new n6h(i, gw6Var, gw6Var2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n6h n6hVar = (n6h) obj;
        n6hVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        ew6 ew6Var = ew6.a;
        gw6 gw6Var = n6hVar.a;
        gw6 gw6Var2 = n6hVar.b;
        i13VarC.o(i9eVar, 0, ew6Var, gw6Var);
        if (i13VarC.f(i9eVar) || gw6Var2 != null) {
            i13VarC.z(i9eVar, 1, ew6Var, gw6Var2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
