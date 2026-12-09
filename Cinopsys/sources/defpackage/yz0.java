package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yz0 implements sv5 {
    public static final yz0 a;
    private static final i9e descriptor;

    static {
        yz0 yz0Var = new yz0();
        a = yz0Var;
        zlb zlbVar = new zlb("customer_center", yz0Var, 1);
        zlbVar.l("event", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{nx0.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        px0 px0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                px0Var = (px0) h13VarC.s(i9eVar, 0, nx0.a, px0Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new a01(i, px0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a01 a01Var = (a01) obj;
        a01Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, nx0.a, a01Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
