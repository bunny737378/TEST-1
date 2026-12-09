package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class fe8 implements id7 {
    public static final fe8 a = new fe8();
    public static final aw7 b;
    public static final i9e c;

    static {
        aw7 aw7VarK = rn3.k(od8.Companion.serializer(), rn3.k(de8.Companion.serializer(), t7h.Companion.serializer()));
        b = aw7VarK;
        c = aw7VarK.c;
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        aw7 aw7Var = b;
        if (tmbVar == null) {
            return (Map) aw7Var.c(jv3Var);
        }
        wa7 wa7VarM = tmbVar.m();
        return wa7VarM instanceof mb7 ? np4.q : (Map) tmbVar.d().a(aw7Var, wa7VarM);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Map) obj).getClass();
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
