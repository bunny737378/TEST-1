package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yx0 implements sv5 {
    public static final yx0 a;
    private static final i9e descriptor;

    static {
        yx0 yx0Var = new yx0();
        a = yx0Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.events.BackendEvent.Workflows.Context", yx0Var, 3);
        zlbVar.l("platform", true);
        zlbVar.l("sdk_version", true);
        zlbVar.l("locale", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ay0(i, strO, strO2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ay0 ay0Var = (ay0) obj;
        ay0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = ay0Var.a;
        String str2 = ay0Var.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, ay0Var.b);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
