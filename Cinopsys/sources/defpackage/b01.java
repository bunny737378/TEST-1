package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b01 implements sv5 {
    public static final b01 a;
    private static final i9e descriptor;

    static {
        b01 b01Var = new b01();
        a = b01Var;
        zlb zlbVar = new zlb("paywalls", b01Var, 1);
        zlbVar.l("event", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{qx0.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        sx0 sx0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                sx0Var = (sx0) h13VarC.s(i9eVar, 0, qx0.a, sx0Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new d01(i, sx0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d01 d01Var = (d01) obj;
        d01Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, qx0.a, d01Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
