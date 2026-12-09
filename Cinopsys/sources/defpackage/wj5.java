package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class wj5 extends wr9 {
    public final yj5 q;

    public wj5(yj5 yj5Var) {
        this.q = yj5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        ak5 ak5Var = new ak5();
        ak5Var.G = this.q;
        return ak5Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((ak5) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wj5) && this.q.equals(((wj5) obj).q);
        }
        return true;
    }

    public final int hashCode() {
        return this.q.q.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.q + ")";
    }
}
