package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p71 implements sv5 {
    public static final p71 a;
    private static final i9e descriptor;

    static {
        p71 p71Var = new p71();
        a = p71Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.Badge", p71Var, 3);
        zlbVar.l("stack", false);
        zlbVar.l("style", false);
        zlbVar.l("alignment", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{b4g.a, pb1.e, yji.e};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        f4g f4gVar = null;
        s71 s71Var = null;
        xji xjiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                f4gVar = (f4g) h13VarC.s(i9eVar, 0, b4g.a, f4gVar);
                i |= 1;
            } else if (iK == 1) {
                s71Var = (s71) h13VarC.s(i9eVar, 1, pb1.e, s71Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                xjiVar = (xji) h13VarC.s(i9eVar, 2, yji.e, xjiVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new t71(i, f4gVar, s71Var, xjiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        t71 t71Var = (t71) obj;
        t71Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, b4g.a, t71Var.a);
        i13VarC.o(i9eVar, 1, pb1.e, t71Var.b);
        i13VarC.o(i9eVar, 2, yji.e, t71Var.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
