package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g6g implements h6g {
    public final zb7 q;

    public g6g(zb7 zb7Var) {
        this.q = zb7Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof g6g) && this.q.equals(((g6g) obj).q);
        }
        return true;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "Literal(value=" + this.q + ')';
    }
}
