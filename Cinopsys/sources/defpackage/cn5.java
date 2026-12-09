package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cn5 implements sv5 {
    public static final cn5 a;
    private static final i9e descriptor;

    static {
        cn5 cn5Var = new cn5();
        a = cn5Var;
        f17 f17Var = new f17("com.revenuecat.purchases.FontAlias", cn5Var);
        f17Var.l("value", false);
        descriptor = f17Var;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String strU = jv3Var.r(descriptor).u();
        en5.b(strU);
        return en5.a(strU);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String strD = ((en5) obj).d();
        strD.getClass();
        yp4 yp4VarM = yp4Var.m(descriptor);
        if (yp4VarM == null) {
            return;
        }
        yp4VarM.D(strD);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
