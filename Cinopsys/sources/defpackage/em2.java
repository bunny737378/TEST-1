package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class em2 implements sv5 {
    public static final em2 a;
    private static final i9e descriptor;

    static {
        em2 em2Var = new em2();
        a = em2Var;
        zlb zlbVar = new zlb("alias", em2Var, 1);
        zlbVar.l("value", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{xl2.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                zl2 zl2Var = (zl2) h13VarC.s(i9eVar, 0, xl2.a, str != null ? new zl2(str) : null);
                str = zl2Var != null ? zl2Var.a : null;
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new gm2(i, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gm2 gm2Var = (gm2) obj;
        gm2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, xl2.a, new zl2(gm2Var.a));
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
