package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e01 implements sv5 {
    public static final e01 a;
    private static final i9e descriptor;

    static {
        e01 e01Var = new e01();
        a = e01Var;
        zlb zlbVar = new zlb("workflows", e01Var, 1);
        zlbVar.l("event", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{wx0.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        ey0 ey0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                ey0Var = (ey0) h13VarC.s(i9eVar, 0, wx0.a, ey0Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new g01(i, ey0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        g01 g01Var = (g01) obj;
        g01Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, wx0.a, g01Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
