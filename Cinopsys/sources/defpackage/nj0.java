package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nj0 {
    public final Object a;
    public final bj0 b;
    public final bzc c;

    public nj0(Object obj, bj0 bj0Var, bzc bzcVar) {
        this.a = obj;
        this.b = bj0Var;
        this.c = bzcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj0)) {
            return false;
        }
        nj0 nj0Var = (nj0) obj;
        bj0 bj0Var = nj0Var.b;
        bj0 bj0Var2 = this.b;
        return e77.i(bj0Var2, bj0Var) && bj0Var2.a(this.a, nj0Var.a) && this.c.equals(nj0Var.c);
    }

    public final int hashCode() {
        bj0 bj0Var = this.b;
        return this.c.hashCode() + ((bj0Var.b(this.a) + (bj0Var.hashCode() * 31)) * 31);
    }
}
