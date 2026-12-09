package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kb7 implements id7 {
    public static final kb7 a = new kb7();
    public static final crb b = zsk.e("kotlinx.serialization.json.JsonLiteral", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVarE = e9e.e(jv3Var);
        wa7 wa7VarM = tmbVarE.m();
        if (wa7VarM instanceof jb7) {
            return (jb7) wa7VarM;
        }
        throw new ua7(zsk.G("Unexpected JSON element, expected JsonLiteral, had " + r1d.a(wa7VarM.getClass()), -1, null, null, tmbVarE.d().a.h ? zsk.N(wa7VarM.toString(), -1).toString() : null));
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        Boolean bool;
        jb7 jb7Var = (jb7) obj;
        jb7Var.getClass();
        String str = jb7Var.u;
        e9e.f(yp4Var);
        if (jb7Var.q) {
            yp4Var.D(str);
            return;
        }
        i9e i9eVar = jb7Var.t;
        if (i9eVar != null) {
            yp4Var.m(i9eVar).D(str);
            return;
        }
        Long lJ0 = edg.J0(str);
        if (lJ0 != null) {
            yp4Var.A(lJ0.longValue());
            return;
        }
        ili iliVarU = bv3.U(str);
        if (iliVarU != null) {
            yp4Var.m(mli.b).A(iliVarU.q);
            return;
        }
        Double dP0 = ddg.p0(str);
        if (dP0 != null) {
            yp4Var.h(dP0.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = str.equals("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            yp4Var.l(bool.booleanValue());
        } else {
            yp4Var.D(str);
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
