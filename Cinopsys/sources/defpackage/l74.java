package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l74 implements sv5 {
    public static final l74 a;
    private static final i9e descriptor;

    static {
        l74 l74Var = new l74();
        a = l74Var;
        zlb zlbVar = new zlb("vertical", l74Var, 2);
        zlbVar.l("alignment", false);
        zlbVar.l("distribution", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{xk6.e, xf5.e};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        wk6 wk6Var = null;
        wf5 wf5Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                wk6Var = (wk6) h13VarC.s(i9eVar, 0, xk6.e, wk6Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                wf5Var = (wf5) h13VarC.s(i9eVar, 1, xf5.e, wf5Var);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new n74(i, wk6Var, wf5Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n74 n74Var = (n74) obj;
        n74Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, xk6.e, n74Var.a);
        i13VarC.o(i9eVar, 1, xf5.e, n74Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
