package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r7h implements sv5 {
    public static final r7h a;
    private static final i9e descriptor;

    static {
        r7h r7hVar = new r7h();
        a = r7hVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls", r7hVar, 2);
        zlbVar.l("light", false);
        zlbVar.l("dark", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        nyi nyiVar = nyi.a;
        return new id7[]{nyiVar, rn3.C(nyiVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        pyi pyiVar = null;
        pyi pyiVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                pyiVar = (pyi) h13VarC.s(i9eVar, 0, nyi.a, pyiVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                pyiVar2 = (pyi) h13VarC.y(i9eVar, 1, nyi.a, pyiVar2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new t7h(i, pyiVar, pyiVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        t7h t7hVar = (t7h) obj;
        t7hVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        nyi nyiVar = nyi.a;
        i13VarC.o(i9eVar, 0, nyiVar, t7hVar.a);
        i13VarC.z(i9eVar, 1, nyiVar, t7hVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
