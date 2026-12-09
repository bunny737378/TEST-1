package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1b implements sv5 {
    public static final i1b a;
    private static final i9e descriptor;

    static {
        i1b i1bVar = new i1b();
        a = i1bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.Padding", i1bVar, 4);
        zlbVar.l("top", true);
        zlbVar.l("bottom", true);
        zlbVar.l("leading", true);
        zlbVar.l("trailing", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        te4 te4Var = te4.a;
        return new id7[]{te4Var, te4Var, te4Var, te4Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        double dB = 0.0d;
        double dB2 = 0.0d;
        double dB3 = 0.0d;
        double dB4 = 0.0d;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                dB = h13VarC.B(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                dB2 = h13VarC.B(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                dB3 = h13VarC.B(i9eVar, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                dB4 = h13VarC.B(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new l1b(i, dB, dB2, dB3, dB4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        l1b l1bVar = (l1b) obj;
        l1bVar.getClass();
        double d = l1bVar.d;
        double d2 = l1bVar.c;
        double d3 = l1bVar.b;
        double d4 = l1bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || Double.compare(d4, 0.0d) != 0) {
            i13VarC.q(i9eVar, 0, d4);
        }
        if (i13VarC.f(i9eVar) || Double.compare(d3, 0.0d) != 0) {
            i13VarC.q(i9eVar, 1, d3);
        }
        if (i13VarC.f(i9eVar) || Double.compare(d2, 0.0d) != 0) {
            i13VarC.q(i9eVar, 2, d2);
        }
        if (i13VarC.f(i9eVar) || Double.compare(d, 0.0d) != 0) {
            i13VarC.q(i9eVar, 3, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
