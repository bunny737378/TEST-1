package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cc7 implements id7 {
    public static final cc7 a = new cc7();
    public static final k9e b = zsk.j("kotlinx.serialization.json.JsonPrimitive", zqb.M, new i9e[0]);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVarE = e9e.e(jv3Var);
        wa7 wa7VarM = tmbVarE.m();
        if (wa7VarM instanceof zb7) {
            return (zb7) wa7VarM;
        }
        throw new ua7(zsk.G("Unexpected JSON element, expected JsonPrimitive, had " + r1d.a(wa7VarM.getClass()), -1, null, null, tmbVarE.d().a.h ? zsk.N(wa7VarM.toString(), -1).toString() : null));
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zb7 zb7Var = (zb7) obj;
        zb7Var.getClass();
        e9e.f(yp4Var);
        if (zb7Var instanceof mb7) {
            yp4Var.g(nb7.a, mb7.INSTANCE);
        } else {
            yp4Var.g(kb7.a, (jb7) zb7Var);
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
