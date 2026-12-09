package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bli extends yqb {
    public static final bli c = new bli(cli.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        return ((zki) obj).q.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        ali aliVar = (ali) obj;
        aliVar.getClass();
        aliVar.e(h13Var.f(this.b, i).A());
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new ali();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        byte[] bArr = ((zki) obj).q;
        i13Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.C(this.b, i2).k(bArr[i2]);
        }
    }
}
