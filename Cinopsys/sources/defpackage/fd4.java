package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class fd4 extends wr9 {
    public final im7 q;

    public fd4(im7 im7Var) {
        this.q = im7Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        gd4 gd4Var = new gd4();
        gd4Var.G = this.q;
        return gd4Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        gd4 gd4Var = (gd4) rr9Var;
        im7 im7Var = gd4Var.G;
        im7 im7Var2 = this.q;
        if (e77.i(im7Var, im7Var2) || !gd4Var.q.F) {
            return;
        }
        im7 im7Var3 = gd4Var.G;
        im7Var3.e();
        im7Var3.b = null;
        im7Var3.c = -1;
        im7Var2.j = gd4Var;
        gd4Var.G = im7Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fd4) && e77.i(this.q, ((fd4) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.q + ")";
    }
}
