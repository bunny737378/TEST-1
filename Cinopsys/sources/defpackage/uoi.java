package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class uoi extends wr9 {
    public final e9k q;

    public uoi(e9k e9kVar) {
        this.q = e9kVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        voi voiVar = new voi();
        voiVar.I = this.q;
        return voiVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        voi voiVar = (voi) rr9Var;
        e9k e9kVar = voiVar.I;
        e9k e9kVar2 = this.q;
        if (e77.i(e9kVar2, e9kVar)) {
            return;
        }
        voiVar.I = e9kVar2;
        voiVar.u1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uoi) {
            return e77.i(((uoi) obj).q, this.q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
