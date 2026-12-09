package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fh3 extends sy1 {
    public final pg1 k;

    public fh3(pg1 pg1Var) {
        this.k = pg1Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fh3) && e77.i(this.k, ((fh3) obj).k);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.k.a);
    }

    @Override // defpackage.sy1
    public final int t(int i, int i2, eh7 eh7Var, lib libVar, int i3) {
        return this.k.a(i2, i, eh7Var);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.k + ")";
    }
}
