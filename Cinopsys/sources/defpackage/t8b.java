package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t8b implements sv5 {
    public static final t8b a;
    private static final i9e descriptor;

    static {
        t8b t8bVar = new t8b();
        a = t8bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData.Configuration.ColorInformation", t8bVar, 2);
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
        w8b w8bVar = w8b.a;
        return new id7[]{w8bVar, rn3.C(w8bVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        y8b y8bVar = null;
        y8b y8bVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                y8bVar = (y8b) h13VarC.s(i9eVar, 0, w8b.a, y8bVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                y8bVar2 = (y8b) h13VarC.y(i9eVar, 1, w8b.a, y8bVar2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new v8b(i, y8bVar, y8bVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        v8b v8bVar = (v8b) obj;
        v8bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        w8b w8bVar = w8b.a;
        y8b y8bVar = v8bVar.a;
        y8b y8bVar2 = v8bVar.b;
        i13VarC.o(i9eVar, 0, w8bVar, y8bVar);
        if (i13VarC.f(i9eVar) || y8bVar2 != null) {
            i13VarC.z(i9eVar, 1, w8bVar, y8bVar2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
