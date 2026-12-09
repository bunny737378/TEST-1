package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ly1 {
    public final ba5 a;
    public final o37 b;
    public final o37 c;
    public final v85 d;
    public final m95 e;

    public ly1(ba5 ba5Var, o37 o37Var, o37 o37Var2, v85 v85Var, m95 m95Var) {
        ba5Var.getClass();
        this.a = ba5Var;
        this.b = o37Var;
        this.c = o37Var2;
        this.d = v85Var;
        this.e = m95Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly1)) {
            return false;
        }
        ly1 ly1Var = (ly1) obj;
        return e77.i(this.a, ly1Var.a) && this.b.equals(ly1Var.b) && this.c.equals(ly1Var.c) && this.d == ly1Var.d && this.e == ly1Var.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Candidate(config=" + this.a + ", start=" + this.b + ", end=" + this.c + ", art=" + this.d + ", motion=" + this.e + ")";
    }
}
