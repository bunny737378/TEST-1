package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x8j implements sv5 {
    public static final x8j a;
    private static final i9e descriptor;

    static {
        x8j x8jVar = new x8j();
        a = x8jVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.networking.WebBillingPurchaseOption", x8jVar, 4);
        zlbVar.l("base_price", true);
        zlbVar.l("base", true);
        zlbVar.l("trial", true);
        zlbVar.l("intro_price", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(o8j.a);
        l8j l8jVar = l8j.a;
        return new id7[]{id7VarC, rn3.C(l8jVar), rn3.C(l8jVar), rn3.C(l8jVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        q8j q8jVar = null;
        n8j n8jVar = null;
        n8j n8jVar2 = null;
        n8j n8jVar3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                q8jVar = (q8j) h13VarC.y(i9eVar, 0, o8j.a, q8jVar);
                i |= 1;
            } else if (iK == 1) {
                n8jVar = (n8j) h13VarC.y(i9eVar, 1, l8j.a, n8jVar);
                i |= 2;
            } else if (iK == 2) {
                n8jVar2 = (n8j) h13VarC.y(i9eVar, 2, l8j.a, n8jVar2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                n8jVar3 = (n8j) h13VarC.y(i9eVar, 3, l8j.a, n8jVar3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new z8j(i, q8jVar, n8jVar, n8jVar2, n8jVar3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z8j z8jVar = (z8j) obj;
        z8jVar.getClass();
        n8j n8jVar = z8jVar.d;
        n8j n8jVar2 = z8jVar.c;
        n8j n8jVar3 = z8jVar.b;
        q8j q8jVar = z8jVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || q8jVar != null) {
            i13VarC.z(i9eVar, 0, o8j.a, q8jVar);
        }
        if (i13VarC.f(i9eVar) || n8jVar3 != null) {
            i13VarC.z(i9eVar, 1, l8j.a, n8jVar3);
        }
        if (i13VarC.f(i9eVar) || n8jVar2 != null) {
            i13VarC.z(i9eVar, 2, l8j.a, n8jVar2);
        }
        if (i13VarC.f(i9eVar) || n8jVar != null) {
            i13VarC.z(i9eVar, 3, l8j.a, n8jVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
