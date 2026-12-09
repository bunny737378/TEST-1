package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oq1 implements sv5 {
    public static final oq1 a;
    private static final i9e descriptor;

    static {
        oq1 oq1Var = new oq1();
        a = oq1Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.NavigateTo", oq1Var, 1);
        zlbVar.l("destination", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{qq1.b[0].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = qq1.b;
        boolean z = true;
        int i = 0;
        mr1 mr1Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                mr1Var = (mr1) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), mr1Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new qq1(i, mr1Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qq1 qq1Var = (qq1) obj;
        qq1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) qq1.b[0].getValue(), qq1Var.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
