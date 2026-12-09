package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l8j implements sv5 {
    public static final l8j a;
    private static final i9e descriptor;

    static {
        l8j l8jVar = new l8j();
        a = l8jVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.networking.WebBillingPhase", l8jVar, 3);
        zlbVar.l("price", true);
        zlbVar.l("period_duration", true);
        zlbVar.l("cycle_count", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(o8j.a), rn3.C(ocg.a), y47.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        q8j q8jVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                q8jVar = (q8j) h13VarC.y(i9eVar, 0, o8j.a, q8jVar);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                iT = h13VarC.t(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new n8j(i, q8jVar, str, iT);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n8j n8jVar = (n8j) obj;
        n8jVar.getClass();
        int i = n8jVar.c;
        String str = n8jVar.b;
        q8j q8jVar = n8jVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || q8jVar != null) {
            i13VarC.z(i9eVar, 0, o8j.a, q8jVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || i != 1) {
            i13VarC.v(2, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
