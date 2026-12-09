package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pf6 implements bh6 {
    public final rc5 a;

    public pf6(rc5 rc5Var) {
        this.a = rc5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pf6) && this.a.equals(((pf6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeMovieAdvancedFilters(filters=" + this.a + ")";
    }
}
