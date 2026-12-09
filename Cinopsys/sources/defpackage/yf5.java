package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yf5 implements id7 {
    public static final yf5 a = new yf5();
    public static final crb b = zsk.e("FlexibleId", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        return tmbVar == null ? jv3Var.u() : xa7.h(tmbVar.m()).d();
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str = (String) obj;
        str.getClass();
        yp4Var.D(str);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
