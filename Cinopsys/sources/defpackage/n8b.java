package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n8b implements sv5 {
    public static final n8b a;
    private static final i9e descriptor;

    static {
        n8b n8bVar = new n8b();
        a = n8bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.PaywallComponentsConfig", n8bVar, 4);
        zlbVar.l("stack", false);
        zlbVar.l("background", false);
        zlbVar.l("sticky_footer", true);
        zlbVar.l("header", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{b4g.a, w11.f, rn3.C(x9g.a), rn3.C(ha6.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        f4g f4gVar = null;
        t11 t11Var = null;
        z9g z9gVar = null;
        ja6 ja6Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                f4gVar = (f4g) h13VarC.s(i9eVar, 0, b4g.a, f4gVar);
                i |= 1;
            } else if (iK == 1) {
                t11Var = (t11) h13VarC.s(i9eVar, 1, w11.f, t11Var);
                i |= 2;
            } else if (iK == 2) {
                z9gVar = (z9g) h13VarC.y(i9eVar, 2, x9g.a, z9gVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                ja6Var = (ja6) h13VarC.y(i9eVar, 3, ha6.a, ja6Var);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new p8b(i, f4gVar, t11Var, z9gVar, ja6Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        p8b p8bVar = (p8b) obj;
        p8bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        b4g b4gVar = b4g.a;
        f4g f4gVar = p8bVar.a;
        ja6 ja6Var = p8bVar.d;
        z9g z9gVar = p8bVar.c;
        i13VarC.o(i9eVar, 0, b4gVar, f4gVar);
        i13VarC.o(i9eVar, 1, w11.f, p8bVar.b);
        if (i13VarC.f(i9eVar) || z9gVar != null) {
            i13VarC.z(i9eVar, 2, x9g.a, z9gVar);
        }
        if (i13VarC.f(i9eVar) || ja6Var != null) {
            i13VarC.z(i9eVar, 3, ha6.a, ja6Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
