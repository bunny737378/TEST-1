package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ke4 extends yqb {
    public static final ke4 c = new ke4(te4.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        ie4 ie4Var = (ie4) obj;
        ie4Var.getClass();
        ie4Var.e(h13Var.B(this.b, i));
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new ie4();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        double[] dArr = (double[]) obj;
        i13Var.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.q(this.b, i2, dArr[i2]);
        }
    }
}
