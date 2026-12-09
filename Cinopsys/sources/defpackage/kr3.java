package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kr3 {
    public static final s1b a = leg.M(0.0f, 0.0f, 6.0f, 8.0f, 3);

    public static final void a(et5 et5Var, cz2 cz2Var, sr9 sr9Var, cz2 cz2Var2, fje fjeVar, cr3 cr3Var, v64 v64Var, cz2 cz2Var3, uu5 uu5Var, int i) {
        fje fjeVar2;
        v64 v64Var2;
        fje fjeVarB;
        v64 v64Var3;
        uu5Var.k0(219718641);
        int i2 = i | (uu5Var.g(sr9Var) ? 256 : 128) | 8192 | (uu5Var.d(0.0f) ? 131072 : 65536) | (uu5Var.g(cr3Var) ? 1048576 : 524288) | 12582912;
        if (uu5Var.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                gr3 gr3Var = gr3.a;
                fjeVarB = kje.b(1, uu5Var);
                v64Var3 = new v64(3);
            } else {
                uu5Var.b0();
                fjeVarB = fjeVar;
                v64Var3 = v64Var;
            }
            uu5Var.s();
            pm.d(et5Var, ttf.x(sr9Var, 3), v64Var3, ul8.N(1108953335, new kz0((Object) fjeVarB, (Object) cr3Var, (Object) cz2Var3, (Object) cz2Var2, (Object) cz2Var, (byte) 7), uu5Var), uu5Var, 3462);
            v64Var2 = v64Var3;
            fjeVar2 = fjeVarB;
        } else {
            uu5Var.b0();
            fjeVar2 = fjeVar;
            v64Var2 = v64Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fl1(et5Var, cz2Var, sr9Var, cz2Var2, fjeVar2, cr3Var, v64Var2, cz2Var3, i, (byte) 2);
        }
    }
}
