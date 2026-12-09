package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jt1 implements id7 {
    public static final jt1 a = new jt1();
    public static final crb b = new crb("kotlin.Byte", zqb.F);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Byte.valueOf(jv3Var.A());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yp4Var.k(((Number) obj).byteValue());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
