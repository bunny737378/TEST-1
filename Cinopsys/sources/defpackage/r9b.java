package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r9b implements sv5 {
    public static final r9b a;
    private static final i9e descriptor;

    static {
        r9b r9bVar = new r9b();
        a = r9bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.events.PaywallEvent", r9bVar, 4);
        zlbVar.l("creationData", false);
        zlbVar.l("data", false);
        zlbVar.l("type", false);
        zlbVar.l("componentInteraction", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{t9b.a, z9b.a, y9b.e[2].getValue(), rn3.C(h8b.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = y9b.e;
        boolean z = true;
        int i = 0;
        v9b v9bVar = null;
        x9b x9bVar = null;
        cab cabVar = null;
        j8b j8bVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                v9bVar = (v9b) h13VarC.s(i9eVar, 0, t9b.a, v9bVar);
                i |= 1;
            } else if (iK == 1) {
                x9bVar = (x9b) h13VarC.s(i9eVar, 1, z9b.a, x9bVar);
                i |= 2;
            } else if (iK == 2) {
                cabVar = (cab) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), cabVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                j8bVar = (j8b) h13VarC.y(i9eVar, 3, h8b.a, j8bVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new y9b(i, v9bVar, x9bVar, cabVar, j8bVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        y9b y9bVar = (y9b) obj;
        y9bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = y9b.e;
        t9b t9bVar = t9b.a;
        v9b v9bVar = y9bVar.a;
        j8b j8bVar = y9bVar.d;
        i13VarC.o(i9eVar, 0, t9bVar, v9bVar);
        i13VarC.o(i9eVar, 1, z9b.a, y9bVar.b);
        i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), y9bVar.c);
        if (i13VarC.f(i9eVar) || j8bVar != null) {
            i13VarC.z(i9eVar, 3, h8b.a, j8bVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
