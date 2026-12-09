package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kq implements ok9 {
    public final pg1 a;
    public final pg1 b;

    public kq(pg1 pg1Var, pg1 pg1Var2) {
        this.a = pg1Var;
        this.b = pg1Var2;
    }

    @Override // defpackage.ok9
    public final int a(w47 w47Var, long j, int i, eh7 eh7Var) {
        int iA = this.b.a(0, w47Var.e(), eh7Var);
        return w47Var.a + iA + (-this.a.a(0, i, eh7Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq)) {
            return false;
        }
        kq kqVar = (kq) obj;
        return this.a.equals(kqVar.a) && this.b.equals(kqVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (Float.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Horizontal(menuAlignment=" + this.a + ", anchorAlignment=" + this.b + ")";
    }
}
