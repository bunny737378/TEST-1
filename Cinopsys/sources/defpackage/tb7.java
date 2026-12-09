package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tb7 implements id7 {
    public static final tb7 a = new tb7();
    public static final i9e b = pb7.Companion.serializer().e();

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            throw new o9e("Audience rules can only be deserialized from JSON.");
        }
        wa7 wa7VarM = tmbVar.m();
        pb7 pb7Var = wa7VarM instanceof pb7 ? (pb7) wa7VarM : null;
        if (pb7Var != null) {
            return pb7Var.toString();
        }
        throw new o9e("Audience rules must be a JSON object.");
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        String str = (String) obj;
        str.getClass();
        cb7 cb7Var = yp4Var instanceof cb7 ? (cb7) yp4Var : null;
        if (cb7Var == null) {
            throw new o9e("Audience rules can only be serialized to JSON.");
        }
        wa7 wa7VarD = cb7Var.d().d(str);
        pb7 pb7Var = wa7VarD instanceof pb7 ? (pb7) wa7VarD : null;
        if (pb7Var == null) {
            throw new o9e("Audience rules must be a JSON object.");
        }
        cb7Var.B(pb7Var);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
