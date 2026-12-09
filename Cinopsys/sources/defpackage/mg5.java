package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mg5 implements id7 {
    public static final mg5 a = new mg5();
    public static final crb b = new crb("kotlin.Float", zqb.I);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Float.valueOf(jv3Var.D());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.p(((Number) obj).floatValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
