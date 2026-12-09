package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lq7 implements id7 {
    public static final lq7 a = new lq7();
    public static final crb b = zsk.e("LenientBoolean", zqb.E);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            return Boolean.valueOf(jv3Var.h());
        }
        wa7 wa7VarM = tmbVar.m();
        boolean zBooleanValue = false;
        if (wa7VarM instanceof zb7) {
            zb7 zb7Var = (zb7) wa7VarM;
            Boolean boolD = xa7.d(zb7Var);
            if (boolD != null) {
                zBooleanValue = boolD.booleanValue();
            } else {
                Integer numF = xa7.f(zb7Var);
                if (numF == null || numF.intValue() != 0) {
                    zBooleanValue = true;
                }
            }
        }
        return Boolean.valueOf(zBooleanValue);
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
