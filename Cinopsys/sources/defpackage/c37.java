package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c37 implements q1b {
    public final e9k a;
    public final w04 b;

    public c37(e9k e9kVar, w04 w04Var) {
        this.a = e9kVar;
        this.b = w04Var;
    }

    @Override // defpackage.q1b
    public final float a() {
        e9k e9kVar = this.a;
        w04 w04Var = this.b;
        return w04Var.h0(e9kVar.c(w04Var));
    }

    @Override // defpackage.q1b
    public final float b(eh7 eh7Var) {
        e9k e9kVar = this.a;
        w04 w04Var = this.b;
        return w04Var.h0(e9kVar.d(w04Var, eh7Var));
    }

    @Override // defpackage.q1b
    public final float c(eh7 eh7Var) {
        e9k e9kVar = this.a;
        w04 w04Var = this.b;
        return w04Var.h0(e9kVar.b(w04Var, eh7Var));
    }

    @Override // defpackage.q1b
    public final float d() {
        e9k e9kVar = this.a;
        w04 w04Var = this.b;
        return w04Var.h0(e9kVar.a(w04Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c37)) {
            return false;
        }
        c37 c37Var = (c37) obj;
        return e77.i(this.a, c37Var.a) && e77.i(this.b, c37Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ")";
    }
}
