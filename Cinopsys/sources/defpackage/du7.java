package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class du7 implements e9k {
    public final e9k a;
    public final int b;

    public du7(e9k e9kVar, int i) {
        this.a = e9kVar;
        this.b = i;
    }

    @Override // defpackage.e9k
    public final int a(w04 w04Var) {
        if ((this.b & 16) != 0) {
            return this.a.a(w04Var);
        }
        return 0;
    }

    @Override // defpackage.e9k
    public final int b(w04 w04Var, eh7 eh7Var) {
        if ((this.b & (eh7Var == eh7.q ? 4 : 1)) != 0) {
            return this.a.b(w04Var, eh7Var);
        }
        return 0;
    }

    @Override // defpackage.e9k
    public final int c(w04 w04Var) {
        if ((this.b & 32) != 0) {
            return this.a.c(w04Var);
        }
        return 0;
    }

    @Override // defpackage.e9k
    public final int d(w04 w04Var, eh7 eh7Var) {
        if ((this.b & (eh7Var == eh7.q ? 8 : 2)) != 0) {
            return this.a.d(w04Var, eh7Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof du7)) {
            return false;
        }
        du7 du7Var = (du7) obj;
        return e77.i(this.a, du7Var.a) && this.b == du7Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.b;
        if ((i & 9) == 9) {
            nsh.v("Start", sb);
        }
        if ((i & 10) == 10) {
            nsh.v("Left", sb);
        }
        if ((i & 16) == 16) {
            nsh.v("Top", sb);
        }
        if ((i & 6) == 6) {
            nsh.v("End", sb);
        }
        if ((i & 5) == 5) {
            nsh.v("Right", sb);
        }
        if ((i & 32) == 32) {
            nsh.v("Bottom", sb);
        }
        return "(" + this.a + " only " + lra.p("WindowInsetsSides(", sb.toString(), ")") + ")";
    }
}
