package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rz implements e9k {
    public final short a;
    public final String b;
    public final f4b c = tl8.B(u27.e);
    public final f4b d = tl8.B(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public rz(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.e9k
    public final int a(w04 w04Var) {
        return e().b;
    }

    @Override // defpackage.e9k
    public final int b(w04 w04Var, eh7 eh7Var) {
        return e().c;
    }

    @Override // defpackage.e9k
    public final int c(w04 w04Var) {
        return e().d;
    }

    @Override // defpackage.e9k
    public final int d(w04 w04Var, eh7 eh7Var) {
        return e().a;
    }

    public final u27 e() {
        return (u27) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rz) {
            return this.a == ((rz) obj).a;
        }
        return false;
    }

    public final void f(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void g(hak hakVar, int i) {
        short s = this.a;
        if (i == 0 || (i & s) != 0) {
            this.c.setValue(hakVar.a.i(s));
            f(hakVar.a.u(s));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = e().a;
        int i2 = e().b;
        int i3 = e().c;
        int i4 = e().d;
        StringBuilder sb = new StringBuilder(this.b);
        sb.append("(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        lra.C(sb, ", ", i3, ", ", i4);
        sb.append(")");
        return sb.toString();
    }
}
