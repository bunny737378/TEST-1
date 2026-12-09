package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v38 implements id7 {
    public static final v38 a = new v38();
    public static final crb b = zsk.e("ListItemId", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        wa7 wa7VarM = ((tmb) jv3Var).m();
        wa7VarM.getClass();
        return ((zb7) wa7VarM).d();
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str = (String) obj;
        str.getClass();
        Long lI0 = edg.I0(10, str);
        if (lI0 == null || !e77.i(String.valueOf(lI0.longValue()), str)) {
            lI0 = null;
        }
        ((cb7) yp4Var).B(lI0 != null ? xa7.a(lI0) : xa7.b(str));
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
