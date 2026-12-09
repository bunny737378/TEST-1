package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hic implements sv5 {
    public static final hic a;
    private static final i9e descriptor;

    static {
        hic hicVar = new hic();
        a = hicVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.CustomWebCheckout", hicVar, 3);
        zlbVar.l("custom_url", false);
        zlbVar.l("auto_dismiss", true);
        zlbVar.l("open_method", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{dic.a, rn3.C(al1.a), rn3.C(or1.Companion.serializer())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        fic ficVar = null;
        Boolean bool = null;
        or1 or1Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                ficVar = (fic) h13VarC.s(i9eVar, 0, dic.a, ficVar);
                i |= 1;
            } else if (iK == 1) {
                bool = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                or1Var = (or1) h13VarC.y(i9eVar, 2, or1.Companion.serializer(), or1Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new jic(i, ficVar, bool, or1Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jic jicVar = (jic) obj;
        jicVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        dic dicVar = dic.a;
        fic ficVar = jicVar.a;
        or1 or1Var = jicVar.c;
        Boolean bool = jicVar.b;
        i13VarC.o(i9eVar, 0, dicVar, ficVar);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || or1Var != null) {
            i13VarC.z(i9eVar, 2, or1.Companion.serializer(), or1Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
