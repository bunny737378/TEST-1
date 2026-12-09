package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tzg implements qzg {
    public final long q;
    public final /* synthetic */ uzg t;

    public tzg(uzg uzgVar, long j) {
        this.t = uzgVar;
        this.q = j;
    }

    @Override // defpackage.qzg
    public final pzg i0() {
        return h6e.b0(this.t);
    }

    @Override // defpackage.qzg
    public final long m(dh7 dh7Var) {
        dh7 dh7Var2 = (dh7) this.t.J.getValue();
        if (dh7Var2 != null) {
            if (dh7Var2.w()) {
                return dh7Var.T(dh7Var2.F(this.q));
            }
            return 0L;
        }
        m17.d("Tried to open context menu before the anchor was placed.");
        qp3.j();
        return 0L;
    }

    @Override // defpackage.qzg
    public final b1d s(dh7 dh7Var) {
        return qgl.g(m(dh7Var), 0L);
    }
}
