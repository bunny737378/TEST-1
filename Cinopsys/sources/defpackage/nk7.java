package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nk7 extends ayc {
    public static final e00 x = new e00(29);
    public final gl7 u = new gl7(this);
    public final px6 v = new px6();
    public boolean w;

    public nk7(gt5 gt5Var) {
        gt5Var.j(this);
    }

    public static void s0(nk7 nk7Var, String str, gt5 gt5Var, vt5 vt5Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            gt5Var = null;
        }
        nk7Var.v.a(1, new lk7(str != null ? new j00(str, (byte) 1) : null, gt5Var != null ? new se2(gt5Var, (byte) 4) : x, new et6((byte) 15), new cz2(-291643851, true, new mk7(vt5Var, (byte) 0))));
        if (gt5Var != null) {
            nk7Var.w = true;
        }
    }

    public static /* synthetic */ void u0(nk7 nk7Var, int i, wt0 wt0Var, cz2 cz2Var, int i2) {
        if ((i2 & 2) != 0) {
            wt0Var = null;
        }
        nk7Var.t0(i, wt0Var, null, tw.F, cz2Var);
    }

    @Override // defpackage.ayc
    public final px6 E() {
        return this.v;
    }

    public final void t0(int i, gt5 gt5Var, nj6 nj6Var, gt5 gt5Var2, cz2 cz2Var) {
        this.v.a(i, new lk7(gt5Var, nj6Var == null ? x : nj6Var, gt5Var2, cz2Var));
        if (nj6Var != null) {
            this.w = true;
        }
    }
}
