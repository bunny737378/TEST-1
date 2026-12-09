package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wd8 implements sv5 {
    public static final wd8 a;
    private static final i9e descriptor;

    static {
        wd8 wd8Var = new wd8();
        a = wd8Var;
        f17 f17Var = new f17("com.revenuecat.purchases.paywalls.components.common.LocalizationData.Text", wd8Var);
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
        strU.getClass();
        return new yd8(strU);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str = ((yd8) obj).a;
        yp4 yp4VarM = yp4Var.m(descriptor);
        if (yp4VarM == null) {
            return;
        }
        yp4VarM.D(str);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
