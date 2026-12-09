package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ub7 implements id7 {
    public static final ub7 a = new ub7();
    public static final i9e b = pb7.Companion.serializer().e();

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            ds.r("Only JSON decoding is supported");
            return null;
        }
        wa7 wa7VarM = tmbVar.m();
        pb7 pb7Var = wa7VarM instanceof pb7 ? (pb7) wa7VarM : null;
        return pb7Var == null ? np4.q : dq4.F(pb7Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Map) obj).getClass();
        throw new IllegalStateException("Serialization of Map<String, Any> is not supported");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
