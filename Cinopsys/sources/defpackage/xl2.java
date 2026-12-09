package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xl2 implements sv5 {
    public static final xl2 a;
    private static final i9e descriptor;

    static {
        xl2 xl2Var = new xl2();
        a = xl2Var;
        f17 f17Var = new f17("com.revenuecat.purchases.ColorAlias", xl2Var);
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
        zl2.b(strU);
        return zl2.a(strU);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String strC = ((zl2) obj).c();
        strC.getClass();
        yp4 yp4VarM = yp4Var.m(descriptor);
        if (yp4VarM == null) {
            return;
        }
        yp4VarM.D(strC);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
