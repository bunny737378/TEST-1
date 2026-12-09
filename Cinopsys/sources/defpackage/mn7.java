package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mn7 extends ayc {
    public final px6 u = new px6();
    public z2a v;

    public mn7(gt5 gt5Var) {
        gt5Var.j(this);
    }

    public static /* synthetic */ void t0(mn7 mn7Var, String str, vt5 vt5Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        mn7Var.s0(str, null, vt5Var);
    }

    public static /* synthetic */ void v0(mn7 mn7Var, int i, gt5 gt5Var, wt5 wt5Var, int i2) {
        if ((i2 & 2) != 0) {
            gt5Var = null;
        }
        mn7Var.u0(i, gt5Var, tw.H, wt5Var);
    }

    @Override // defpackage.ayc
    public final px6 E() {
        return this.u;
    }

    public final void s0(Object obj, Object obj2, vt5 vt5Var) {
        byte b = 2;
        this.u.a(1, new kn7(obj != null ? new j00(obj, b) : null, new j00(obj2, b), new cz2(-857469575, true, new mk7(vt5Var, (byte) 1))));
    }

    public final void u0(int i, gt5 gt5Var, gt5 gt5Var2, wt5 wt5Var) {
        this.u.a(i, new kn7(gt5Var, gt5Var2, wt5Var));
    }

    public final void w0(String str, String str2, cz2 cz2Var) {
        z2a z2aVar = this.v;
        if (z2aVar == null) {
            z2aVar = new z2a();
            this.v = z2aVar;
        }
        px6 px6Var = this.u;
        z2aVar.a(px6Var.b);
        s0(str, str2, new cz2(-1588696110, true, new ln7(cz2Var, px6Var.b, (byte) 0)));
    }
}
