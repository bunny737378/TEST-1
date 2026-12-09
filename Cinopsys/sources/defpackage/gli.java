package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gli extends yqb {
    public static final gli c = new gli(hli.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        return ((eli) obj).q.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        fli fliVar = (fli) obj;
        fliVar.getClass();
        fliVar.e(h13Var.f(this.b, i).p());
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new fli();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        int[] iArr = ((eli) obj).q;
        i13Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.C(this.b, i2).y(iArr[i2]);
        }
    }
}
