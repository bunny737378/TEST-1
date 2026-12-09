package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a9b implements sv5 {
    public static final a9b a;
    private static final i9e descriptor;

    static {
        a9b a9bVar = new a9b();
        a = a9bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Images", a9bVar, 3);
        zlbVar.l("header", true);
        zlbVar.l("background", true);
        zlbVar.l("icon", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        vp4 vp4Var = vp4.a;
        return new id7[]{rn3.C(vp4Var), rn3.C(vp4Var), rn3.C(vp4Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, vp4.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, vp4.a, str2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 2, vp4.a, str3);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new c9b(i, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c9b c9bVar = (c9b) obj;
        c9bVar.getClass();
        String str = c9bVar.c;
        String str2 = c9bVar.b;
        String str3 = c9bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, vp4.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, vp4.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, vp4.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
