package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w8k implements ok9 {
    public final ng1 a;

    public w8k(ng1 ng1Var) {
        this.a = ng1Var;
    }

    @Override // defpackage.ok9
    public final int a(w47 w47Var, long j, int i, eh7 eh7Var) {
        return lra.d(1.0f, this.a.a, (((int) (j >> 32)) - i) / 2.0f);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof w8k) && this.a.equals(((w8k) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.a.a);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.a + ")";
    }
}
