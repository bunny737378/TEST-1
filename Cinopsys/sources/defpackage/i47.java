package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i47 extends yqb {
    public static final i47 c = new i47(y47.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        f47 f47Var = (f47) obj;
        f47Var.getClass();
        f47Var.e(h13Var.t(this.b, i));
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new f47();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        int[] iArr = (int[]) obj;
        i13Var.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.v(i2, iArr[i2], this.b);
        }
    }
}
