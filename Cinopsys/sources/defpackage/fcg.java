package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fcg implements id7 {
    public static final fcg a = new fcg();
    public static final crb b = zsk.e("StrictBoolean", zqb.E);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Boolean boolD;
        zb7 zb7VarH = xa7.h(((tmb) jv3Var).m());
        zb7 zb7Var = !zb7VarH.f() ? zb7VarH : null;
        if (zb7Var != null && (boolD = xa7.d(zb7Var)) != null) {
            return boolD;
        }
        throw new o9e("Expected a boolean, got " + zb7VarH);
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
