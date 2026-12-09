package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t42 extends yqb {
    public static final t42 c = new t42(e52.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        m42 m42Var = (m42) obj;
        m42Var.getClass();
        m42Var.e(h13Var.l(this.b, i));
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new m42();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        char[] cArr = (char[]) obj;
        i13Var.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.x(this.b, i2, cArr[i2]);
        }
    }
}
