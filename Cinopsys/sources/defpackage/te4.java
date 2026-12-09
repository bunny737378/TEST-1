package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class te4 implements id7 {
    public static final te4 a = new te4();
    public static final crb b = new crb("kotlin.Double", zqb.H);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Double.valueOf(jv3Var.F());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.h(((Number) obj).doubleValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
