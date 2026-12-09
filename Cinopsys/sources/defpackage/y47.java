package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y47 implements id7 {
    public static final y47 a = new y47();
    public static final crb b = new crb("kotlin.Int", zqb.J);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Integer.valueOf(jv3Var.p());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.y(((Number) obj).intValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
