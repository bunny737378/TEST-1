package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wij {
    public static final hb7 a = dtk.b(new ryi(19));

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    public static final uij a(int i, String str) {
        pb7 pb7Var;
        String strE;
        String str2 = null;
        if (str != null && !xcg.X0(str)) {
            try {
                wa7 wa7VarD = a.d(str);
                pb7Var = wa7VarD instanceof pb7 ? (pb7) wa7VarD : null;
            } catch (IllegalArgumentException unused) {
            }
            if (pb7Var != null) {
                wa7 wa7Var = (wa7) pb7Var.get("error");
                if (wa7Var instanceof zb7) {
                    strE = xa7.e((zb7) wa7Var);
                } else if (wa7Var instanceof pb7) {
                    Object obj = ((pb7) wa7Var).get("code");
                    zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
                    if (zb7Var != null) {
                        strE = xa7.e(zb7Var);
                    } else {
                        strE = null;
                    }
                } else {
                    strE = null;
                }
                if (strE != null && !xcg.X0(strE)) {
                    str2 = strE;
                }
            }
        }
        if (i == 401) {
            return new tij(i, str2);
        }
        if (i == 429) {
            return new qij(i, str2);
        }
        if (i == 420 || i == 426) {
            return new pij(i, str2);
        }
        return i >= 500 ? new sij(i, str2) : new rij(i, str2);
    }

    public static final uij b(pbd pbdVar) {
        pbdVar.getClass();
        int i = pbdVar.a;
        v1 v1Var = pbdVar.e;
        return a(i, v1Var != null ? v1Var.q : null);
    }
}
