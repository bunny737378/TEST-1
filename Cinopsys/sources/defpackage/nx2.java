package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nx2 implements sv5 {
    public static final nx2 a;
    private static final i9e descriptor;

    static {
        nx2 nx2Var = new nx2();
        a = nx2Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.PromoOfferRule", nx2Var, 2);
        zlbVar.l("operator", false);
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
        return new id7[]{px2.c[0].getValue(), al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = px2.c;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        my2 my2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                my2Var = (my2) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), my2Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                z2 = h13VarC.z(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new px2(i, my2Var, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        px2 px2Var = (px2) obj;
        px2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) px2.c[0].getValue(), px2Var.a);
        i13VarC.n(i9eVar, 1, px2Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
