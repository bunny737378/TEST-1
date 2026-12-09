package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f05 implements e9k {
    public final e9k a;
    public final e9k b;

    public f05(e9k e9kVar, e9k e9kVar2) {
        this.a = e9kVar;
        this.b = e9kVar2;
    }

    @Override // defpackage.e9k
    public final int a(w04 w04Var) {
        int iA = this.a.a(w04Var) - this.b.a(w04Var);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.e9k
    public final int b(w04 w04Var, eh7 eh7Var) {
        int iB = this.a.b(w04Var, eh7Var) - this.b.b(w04Var, eh7Var);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.e9k
    public final int c(w04 w04Var) {
        int iC = this.a.c(w04Var) - this.b.c(w04Var);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.e9k
    public final int d(w04 w04Var, eh7 eh7Var) {
        int iD = this.a.d(w04Var, eh7Var) - this.b.d(w04Var, eh7Var);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f05)) {
            return false;
        }
        f05 f05Var = (f05) obj;
        return e77.i(f05Var.a, this.a) && e77.i(f05Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ")";
    }
}
