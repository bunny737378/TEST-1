package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class owi implements e9k {
    public final String a;
    public final f4b b;

    public owi(d37 d37Var, String str) {
        this.a = str;
        this.b = tl8.B(d37Var);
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

    public final d37 e() {
        return (d37) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof owi) {
            return e77.i(e(), ((owi) obj).e());
        }
        return false;
    }

    public final void f(d37 d37Var) {
        this.b.setValue(d37Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        int i = e().a;
        int i2 = e().b;
        int i3 = e().c;
        int i4 = e().d;
        StringBuilder sb = new StringBuilder(this.a);
        sb.append("(left=");
        sb.append(i);
        sb.append(", top=");
        sb.append(i2);
        lra.C(sb, ", right=", i3, ", bottom=", i4);
        sb.append(")");
        return sb.toString();
    }
}
