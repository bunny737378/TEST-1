package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gre extends yqb {
    public static final gre c = new gre(hre.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        fre freVar = (fre) obj;
        freVar.getClass();
        freVar.e(h13Var.q(this.b, i));
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new fre();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        short[] sArr = (short[]) obj;
        i13Var.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.u(this.b, i2, sArr[i2]);
        }
    }
}
