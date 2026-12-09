package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cxg implements sv5 {
    public static final cxg a;
    private static final i9e descriptor;

    static {
        cxg cxgVar = new cxg();
        a = cxgVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.TabsComponent.Tab", cxgVar, 3);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("stack", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), b4g.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String str = null;
        f4g f4gVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                f4gVar = (f4g) h13VarC.s(i9eVar, 2, b4g.a, f4gVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new exg(i, strO, str, f4gVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        exg exgVar = (exg) obj;
        exgVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = exgVar.a;
        String str2 = exgVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        i13VarC.o(i9eVar, 2, b4g.a, exgVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
