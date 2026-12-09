package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bmi implements sv5 {
    public static final bmi a;
    private static final i9e descriptor;

    static {
        bmi bmiVar = new bmi();
        a = bmiVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.UiConfig.AppConfig.FontsConfig", bmiVar, 1);
        zlbVar.l("android", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{lmi.b[0].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = lmi.b;
        boolean z = true;
        int i = 0;
        kmi kmiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                kmiVar = (kmi) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), kmiVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new lmi(i, kmiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lmi lmiVar = (lmi) obj;
        lmiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) lmi.b[0].getValue(), lmiVar.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
