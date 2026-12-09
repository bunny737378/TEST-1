package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cj0 {
    public final bzc a;
    public final kv6 b;
    public final bj0 c;

    public cj0(bzc bzcVar, kv6 kv6Var, bj0 bj0Var) {
        this.a = bzcVar;
        this.b = kv6Var;
        this.c = bj0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cj0)) {
            return false;
        }
        cj0 cj0Var = (cj0) obj;
        if (!this.a.equals(cj0Var.a)) {
            return false;
        }
        bj0 bj0Var = cj0Var.c;
        bj0 bj0Var2 = this.c;
        return e77.i(bj0Var2, bj0Var) && bj0Var2.a(this.b, cj0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bj0 bj0Var = this.c;
        return bj0Var.b(this.b) + ((bj0Var.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "Input(imageLoader=" + this.a + ", request=" + this.b + ", modelEqualityDelegate=" + this.c + ")";
    }
}
