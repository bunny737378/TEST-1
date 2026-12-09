package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rz0 implements sv5 {
    public static final rz0 a;
    private static final i9e descriptor;

    static {
        rz0 rz0Var = new rz0();
        a = rz0Var;
        zlb zlbVar = new zlb("checkpoint", rz0Var, 1);
        zlbVar.l("event", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{dx0.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        fx0 fx0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                fx0Var = (fx0) h13VarC.s(i9eVar, 0, dx0.a, fx0Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new tz0(i, fx0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tz0 tz0Var = (tz0) obj;
        tz0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, dx0.a, tz0Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
