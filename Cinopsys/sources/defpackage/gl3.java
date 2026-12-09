package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gl3 implements id7 {
    public static final gl3 a = new gl3();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("CustomVariableDefinition")) {
            ds.i("Blank serial names are prohibited");
            return;
        }
        lg2 lg2Var = new lg2("CustomVariableDefinition");
        ocg ocgVar = ocg.a;
        crb crbVar = ocg.b;
        lg2Var.a("type", crbVar, false);
        lg2Var.a("default_value", crbVar, false);
        b = new k9e("CustomVariableDefinition", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String strD;
        Object objP0;
        Boolean bool = null;
        if (!(jv3Var instanceof tmb)) {
            ds.i("CustomVariableDefinition can only be deserialized from JSON");
            return null;
        }
        pb7 pb7VarG = xa7.g(((tmb) jv3Var).m());
        wa7 wa7Var = (wa7) pb7VarG.get("type");
        if (wa7Var == null || (strD = xa7.h(wa7Var).d()) == null) {
            strD = "string";
        }
        Object obj = pb7VarG.get("default_value");
        zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
        if (zb7Var == null) {
            return new pmi(strD, "");
        }
        int iHashCode = strD.hashCode();
        if (iHashCode != -1034364087) {
            if (iHashCode != -891985903) {
                if (iHashCode == 64711720 && strD.equals("boolean")) {
                    objP0 = xa7.d(zb7Var);
                    if (objP0 == null) {
                        String strD2 = zb7Var.d();
                        strD2.getClass();
                        if (strD2.equals("true")) {
                            bool = Boolean.TRUE;
                        } else if (strD2.equals("false")) {
                            bool = Boolean.FALSE;
                        }
                        objP0 = bool == null ? zb7Var.d() : bool;
                    }
                } else {
                    objP0 = zb7Var.d();
                }
            } else if (strD.equals("string")) {
                objP0 = zb7Var.d();
            } else {
                objP0 = zb7Var.d();
            }
        } else if (strD.equals("number")) {
            objP0 = ddg.p0(zb7Var.d());
            if (objP0 == null && (objP0 = ddg.p0(zb7Var.d())) == null) {
                objP0 = zb7Var.d();
            }
        } else {
            objP0 = zb7Var.d();
        }
        return new pmi(strD, objP0);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((pmi) obj).getClass();
        throw new IllegalStateException("Serialization of CustomVariableDefinition is not implemented as it is not needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
