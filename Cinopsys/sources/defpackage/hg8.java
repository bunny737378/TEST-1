package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hg8 implements id7 {
    public static final hg8 a = new hg8();
    public static final crb b = new crb("kotlin.Long", zqb.K);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Long.valueOf(jv3Var.w());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.A(((Number) obj).longValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
