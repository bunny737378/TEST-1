package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class al1 implements id7 {
    public static final al1 a = new al1();
    public static final crb b = new crb("kotlin.Boolean", zqb.E);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Boolean.valueOf(jv3Var.h());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.l(((Boolean) obj).booleanValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
