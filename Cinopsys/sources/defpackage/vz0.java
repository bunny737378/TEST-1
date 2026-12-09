package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vz0 implements sv5 {
    public static final vz0 a;
    private static final i9e descriptor;

    static {
        vz0 vz0Var = new vz0();
        a = vz0Var;
        zlb zlbVar = new zlb("custom_paywall_event", vz0Var, 1);
        zlbVar.l("event", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hx0.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        jx0 jx0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                jx0Var = (jx0) h13VarC.s(i9eVar, 0, hx0.a, jx0Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new xz0(i, jx0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xz0 xz0Var = (xz0) obj;
        xz0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, hx0.a, xz0Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
