package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uli extends yqb {
    public static final uli c = new uli(vli.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        return ((sli) obj).q.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        tli tliVar = (tli) obj;
        tliVar.getClass();
        tliVar.e(h13Var.f(this.b, i).C());
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new tli();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        short[] sArr = ((sli) obj).q;
        i13Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.C(this.b, i2).i(sArr[i2]);
        }
    }
}
