package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class pvg extends wr9 {
    public final gt5 q;

    public pvg(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        qvg qvgVar = new qvg(nal.k);
        qvgVar.J = this.q;
        return qvgVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        qvg qvgVar = (qvg) rr9Var;
        gt5 gt5Var = qvgVar.J;
        gt5 gt5Var2 = this.q;
        if (gt5Var != gt5Var2) {
            qvgVar.J = gt5Var2;
            mak makVar = qvgVar.K;
            if (makVar != null) {
                e9k e9kVar = (e9k) gt5Var2.j(makVar);
                if (e77.i(e9kVar, qvgVar.I)) {
                    return;
                }
                qvgVar.I = e9kVar;
                qvgVar.u1();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pvg) {
            return this.q == ((pvg) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
