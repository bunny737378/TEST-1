package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cl0 implements sv5 {
    public static final cl0 a;
    private static final i9e descriptor;

    static {
        cl0 cl0Var = new cl0();
        a = cl0Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.audiences.Audience", cl0Var, 2);
        zlbVar.l("id", false);
        zlbVar.l("rules", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, tb7.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.s(i9eVar, 1, tb7.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new el0(i, strO, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        el0 el0Var = (el0) obj;
        el0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, el0Var.a);
        i13VarC.o(i9eVar, 1, tb7.a, el0Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
