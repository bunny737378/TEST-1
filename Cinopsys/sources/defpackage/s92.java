package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s92 implements sv5 {
    public static final s92 a;
    private static final i9e descriptor;

    static {
        s92 s92Var = new s92();
        a = s92Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.models.Checksum", s92Var, 2);
        zlbVar.l("algo", false);
        zlbVar.l("value", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{w92.c[0].getValue(), ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = w92.c;
        boolean z = true;
        int i = 0;
        u92 u92Var = null;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                u92Var = (u92) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), u92Var);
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
        return new w92(i, u92Var, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        w92 w92Var = (w92) obj;
        w92Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) w92.c[0].getValue(), w92Var.a);
        i13VarC.w(i9eVar, 1, w92Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
