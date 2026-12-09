package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e52 implements id7 {
    public static final e52 a = new e52();
    public static final crb b = new crb("kotlin.Char", zqb.G);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Character.valueOf(jv3Var.i());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.s(((Character) obj).charValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
