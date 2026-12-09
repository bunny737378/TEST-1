package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class jdg extends wr9 {
    public final et5 q;

    public jdg(et5 et5Var) {
        this.q = et5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ldg(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((ldg) rr9Var).I = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jdg) {
            return this.q == ((jdg) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
