package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oz0 implements sv5 {
    public static final oz0 a;
    private static final i9e descriptor;

    static {
        oz0 oz0Var = new oz0();
        a = oz0Var;
        zlb zlbVar = new zlb("ad", oz0Var, 1);
        zlbVar.l("event", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ax0.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        cx0 cx0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                cx0Var = (cx0) h13VarC.s(i9eVar, 0, ax0.a, cx0Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new qz0(i, cx0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qz0 qz0Var = (qz0) obj;
        qz0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, ax0.a, qz0Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
