package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aa3 {
    public final kzf a = new kzf();

    public static void b(aa3 aa3Var, ut5 ut5Var, cz2 cz2Var, et5 et5Var, int i) {
        if ((i & 8) != 0) {
            cz2Var = null;
        }
        aa3Var.a.add(new cz2(-1789283891, true, new vh(ut5Var, aa3Var, cz2Var, et5Var)));
    }

    public final void a(y93 y93Var, uu5 uu5Var, int i) {
        uu5Var.k0(-798501095);
        int i2 = (uu5Var.g(y93Var) ? 4 : 2) | i | (uu5Var.g(this) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            w2 w2Var = tl8.q(this.a).c;
            int size = w2Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((vt5) w2Var.get(i3)).g(y93Var, uu5Var, Integer.valueOf(i2 & 14));
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(this, y93Var, i, (byte) 22);
        }
    }
}
