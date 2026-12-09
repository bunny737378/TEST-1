package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y5b implements sv5 {
    public static final y5b a;
    private static final i9e descriptor;

    static {
        y5b y5bVar = new y5b();
        a = y5bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialTimelineComponentItem", y5bVar, 2);
        zlbVar.l("visible", true);
        zlbVar.l("connector", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(al1.a), rn3.C(yah.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        abh abhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                abhVar = (abh) h13VarC.y(i9eVar, 1, yah.a, abhVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new a6b(i, bool, abhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a6b a6bVar = (a6b) obj;
        a6bVar.getClass();
        abh abhVar = a6bVar.b;
        Boolean bool = a6bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || abhVar != null) {
            i13VarC.z(i9eVar, 1, yah.a, abhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
