package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u84 implements w84 {
    public final rc5 a;

    public u84(rc5 rc5Var) {
        this.a = rc5Var;
    }

    public final rc5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof u84) && this.a.equals(((u84) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UpdateMovieFilters(filters=" + this.a + ")";
    }
}
