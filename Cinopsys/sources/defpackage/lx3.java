package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lx3 implements id7 {
    public static final lx3 a = new lx3();
    public static final crb b = zsk.e("DefaultLocaleId", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String strD;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            ds.r("This serializer can be used only with JSON format");
            return null;
        }
        wa7 wa7VarM = tmbVar.m();
        zb7 zb7Var = wa7VarM instanceof zb7 ? (zb7) wa7VarM : null;
        if (zb7Var == null || !zb7Var.f()) {
            strD = "en";
        } else {
            strD = zb7Var.d();
            strD.getClass();
        }
        return new od8(strD);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str = ((od8) obj).a;
        str.getClass();
        yp4Var.D(str);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
