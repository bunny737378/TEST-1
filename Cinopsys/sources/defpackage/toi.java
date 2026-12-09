package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class toi implements e9k {
    public final e9k a;
    public final e9k b;

    public toi(e9k e9kVar, e9k e9kVar2) {
        this.a = e9kVar;
        this.b = e9kVar2;
    }

    @Override // defpackage.e9k
    public final int a(w04 w04Var) {
        return Math.max(this.a.a(w04Var), this.b.a(w04Var));
    }

    @Override // defpackage.e9k
    public final int b(w04 w04Var, eh7 eh7Var) {
        return Math.max(this.a.b(w04Var, eh7Var), this.b.b(w04Var, eh7Var));
    }

    @Override // defpackage.e9k
    public final int c(w04 w04Var) {
        return Math.max(this.a.c(w04Var), this.b.c(w04Var));
    }

    @Override // defpackage.e9k
    public final int d(w04 w04Var, eh7 eh7Var) {
        return Math.max(this.a.d(w04Var, eh7Var), this.b.d(w04Var, eh7Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof toi)) {
            return false;
        }
        toi toiVar = (toi) obj;
        return e77.i(toiVar.a, this.a) && e77.i(toiVar.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ")";
    }
}
