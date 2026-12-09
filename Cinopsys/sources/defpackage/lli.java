package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lli extends yqb {
    public static final lli c = new lli(mli.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        return ((jli) obj).q.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        kli kliVar = (kli) obj;
        kliVar.getClass();
        kliVar.e(h13Var.f(this.b, i).w());
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new kli();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        long[] jArr = ((jli) obj).q;
        i13Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.C(this.b, i2).A(jArr[i2]);
        }
    }
}
