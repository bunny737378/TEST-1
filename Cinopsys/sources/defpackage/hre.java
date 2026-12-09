package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hre implements id7 {
    public static final hre a = new hre();
    public static final crb b = new crb("kotlin.Short", zqb.L);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Short.valueOf(jv3Var.C());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.i(((Number) obj).shortValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
