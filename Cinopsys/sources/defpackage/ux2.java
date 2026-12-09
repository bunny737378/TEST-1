package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ux2 implements sv5 {
    public static final ux2 a;
    private static final i9e descriptor;

    static {
        ux2 ux2Var = new ux2();
        a = ux2Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.State", ux2Var, 3);
        zlbVar.l("operator", false);
        zlbVar.l("name", false);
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
        return new id7[]{wx2.d[0].getValue(), ocg.a, cc7.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = wx2.d;
        boolean z = true;
        int i = 0;
        my2 my2Var = null;
        String strO = null;
        zb7 zb7Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                my2Var = (my2) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), my2Var);
                i |= 1;
            } else if (iK == 1) {
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                zb7Var = (zb7) h13VarC.s(i9eVar, 2, cc7.a, zb7Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new wx2(i, my2Var, strO, zb7Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wx2 wx2Var = (wx2) obj;
        wx2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) wx2.d[0].getValue(), wx2Var.a);
        i13VarC.w(i9eVar, 1, wx2Var.b);
        i13VarC.o(i9eVar, 2, cc7.a, wx2Var.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
