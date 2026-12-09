package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cr1 implements sv5 {
    public static final cr1 a;
    private static final i9e descriptor;

    static {
        cr1 cr1Var = new cr1();
        a = cr1Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Sheet", cr1Var, 5);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("stack", true);
        zlbVar.l("background_blur", true);
        zlbVar.l("size", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), rn3.C(b4g.a), al1.a, rn3.C(usf.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String strO = null;
        String str = null;
        f4g f4gVar = null;
        xsf xsfVar = null;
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
            } else if (iK == 2) {
                f4gVar = (f4g) h13VarC.y(i9eVar, 2, b4g.a, f4gVar);
                i |= 4;
            } else if (iK == 3) {
                z2 = h13VarC.z(i9eVar, 3);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                xsfVar = (xsf) h13VarC.y(i9eVar, 4, usf.a, xsfVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new er1(i, strO, str, f4gVar, z2, xsfVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        er1 er1Var = (er1) obj;
        er1Var.getClass();
        xsf xsfVar = er1Var.e;
        boolean z = er1Var.d;
        f4g f4gVar = er1Var.c;
        String str = er1Var.b;
        String str2 = er1Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(str2, "")) {
            i13VarC.w(i9eVar, 0, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || f4gVar != null) {
            i13VarC.z(i9eVar, 2, b4g.a, f4gVar);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 3, z);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 4, usf.a, xsfVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
