package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class qk5 extends wr9 {
    public final c3a q;

    public qk5(c3a c3aVar) {
        this.q = c3aVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new rk5(this.q, (c1h) null, 6);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((rk5) rr9Var).x1(this.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qk5) {
            return e77.i(this.q, ((qk5) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        c3a c3aVar = this.q;
        if (c3aVar != null) {
            return c3aVar.hashCode();
        }
        return 0;
    }
}
