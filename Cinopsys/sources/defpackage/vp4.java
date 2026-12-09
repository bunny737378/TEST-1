package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vp4 implements id7 {
    public static final vp4 a = new vp4();
    public static final id7 b = rn3.C(ocg.a);
    public static final crb c = zsk.e("EmptyStringToNullSerializer", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str = (String) b.c(jv3Var);
        if (str == null || xcg.X0(str)) {
            return null;
        }
        return str;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str = (String) obj;
        if (str == null) {
            yp4Var.D("");
        } else {
            yp4Var.D(str);
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
