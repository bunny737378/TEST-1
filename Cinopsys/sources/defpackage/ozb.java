package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ozb implements z2c {
    public final rk4 a;

    public ozb(rk4 rk4Var) {
        this.a = rk4Var;
    }

    public final rk4 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ozb) && this.a == ((ozb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeMovieDroppedSortOption(option=" + this.a + ")";
    }
}
