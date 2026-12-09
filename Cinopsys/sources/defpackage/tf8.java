package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tf8 extends yqb {
    public static final tf8 c = new tf8(hg8.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        rf8 rf8Var = (rf8) obj;
        rf8Var.getClass();
        rf8Var.e(h13Var.E(this.b, i));
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new rf8();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        long[] jArr = (long[]) obj;
        i13Var.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.j(this.b, i2, jArr[i2]);
        }
    }
}
