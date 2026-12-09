package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class td8 implements sv5 {
    public static final td8 a;
    private static final i9e descriptor;

    static {
        td8 td8Var = new td8();
        a = td8Var;
        f17 f17Var = new f17("com.revenuecat.purchases.paywalls.components.common.LocalizationData.Image", td8Var);
        f17Var.l("value", false);
        descriptor = f17Var;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{l6h.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        n6h n6hVar = (n6h) jv3Var.r(descriptor).e(l6h.a);
        n6hVar.getClass();
        return new vd8(n6hVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n6h n6hVar = ((vd8) obj).a;
        yp4 yp4VarM = yp4Var.m(descriptor);
        if (yp4VarM == null) {
            return;
        }
        yp4VarM.g(l6h.a, n6hVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
