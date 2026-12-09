package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lq implements pk9 {
    public final qg1 a;
    public final qg1 b;

    public lq(qg1 qg1Var, qg1 qg1Var2) {
        this.a = qg1Var;
        this.b = qg1Var2;
    }

    @Override // defpackage.pk9
    public final int a(w47 w47Var, long j, int i) {
        int iA = this.b.a(0, w47Var.b());
        return w47Var.b + iA + (-this.a.a(0, i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq)) {
            return false;
        }
        lq lqVar = (lq) obj;
        return this.a.equals(lqVar.a) && this.b.equals(lqVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (Float.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Vertical(menuAlignment=" + this.a + ", anchorAlignment=" + this.b + ")";
    }
}
