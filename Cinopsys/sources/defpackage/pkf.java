package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pkf {
    public final n0a a;
    public final rb9 b;

    public pkf(n0a n0aVar, rb9 rb9Var) {
        this.a = n0aVar;
        this.b = rb9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pkf)) {
            return false;
        }
        pkf pkfVar = (pkf) obj;
        return this.a.equals(pkfVar.a) && this.b.equals(pkfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SimklRatingMovieIngestion(movie=" + this.a + ", mediaCache=" + this.b + ")";
    }
}
