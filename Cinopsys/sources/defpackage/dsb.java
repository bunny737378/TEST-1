package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dsb implements sv5 {
    public static final dsb a;
    private static final i9e descriptor;

    static {
        dsb dsbVar = new dsb();
        a = dsbVar;
        zlb zlbVar = new zlb("com.google.firebase.sessions.ProcessData", dsbVar, 2);
        zlbVar.l("pid", false);
        zlbVar.l("uuid", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new fsb(i, iT, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fsb fsbVar = (fsb) obj;
        fsbVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.v(0, fsbVar.a, i9eVar);
        i13VarC.w(i9eVar, 1, fsbVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
