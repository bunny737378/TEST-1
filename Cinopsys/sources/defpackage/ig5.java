package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ig5 extends yqb {
    public static final ig5 c = new ig5(mg5.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        gg5 gg5Var = (gg5) obj;
        gg5Var.getClass();
        gg5Var.e(h13Var.j(this.b, i));
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new gg5();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        float[] fArr = (float[]) obj;
        i13Var.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.E(this.b, i2, fArr[i2]);
        }
    }
}
