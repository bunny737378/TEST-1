package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f5g implements sv5 {
    public static final f5g a;
    private static final i9e descriptor;

    static {
        f5g f5gVar = new f5g();
        a = f5gVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.StateDeclaration", f5gVar, 2);
        zlbVar.l("type", false);
        zlbVar.l("default", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{pwi.e, cc7.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        i5g i5gVar = null;
        zb7 zb7Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                i5gVar = (i5g) h13VarC.s(i9eVar, 0, pwi.e, i5gVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                zb7Var = (zb7) h13VarC.s(i9eVar, 1, cc7.a, zb7Var);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new j5g(i, i5gVar, zb7Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        j5g j5gVar = (j5g) obj;
        j5gVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, pwi.e, j5gVar.a);
        i13VarC.o(i9eVar, 1, cc7.a, j5gVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
