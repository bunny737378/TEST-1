package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class f6g implements id7 {
    public static final f6g a = new f6g();
    public static final i9e b = pb7.Companion.serializer().e();

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String strD;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar != null) {
            wa7 wa7VarM = tmbVar.m();
            pb7 pb7Var = wa7VarM instanceof pb7 ? (pb7) wa7VarM : null;
            if (pb7Var != null) {
                Object obj = pb7Var.get("set");
                zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
                if (zb7Var != null) {
                    if (!zb7Var.f()) {
                        zb7Var = null;
                    }
                    if (zb7Var != null && (strD = zb7Var.d()) != null) {
                        Object obj2 = pb7Var.get("to");
                        zb7 zb7Var2 = obj2 instanceof zb7 ? (zb7) obj2 : null;
                        if (zb7Var2 != null) {
                            return new c6g(strD, (zb7Var2.f() && e77.i(zb7Var2.d(), "$value")) ? bgd.G : new g6g(zb7Var2));
                        }
                    }
                }
            }
        }
        return d6g.a;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((e6g) obj).getClass();
        throw new zca("Serialization is not implemented because it is not needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
