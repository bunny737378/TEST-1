package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rbk extends wr9 {
    public final yk6 q;

    public rbk(yk6 yk6Var) {
        this.q = yk6Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        x1f x1fVar = new x1f();
        x1fVar.G = this.q;
        return x1fVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((x1f) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        rbk rbkVar = obj instanceof rbk ? (rbk) obj : null;
        if (rbkVar == null) {
            return false;
        }
        return e77.i(this.q, rbkVar.q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
