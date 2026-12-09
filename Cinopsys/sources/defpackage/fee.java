package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fee implements pfe {
    public final boolean a;

    public fee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fee) && this.a == ((fee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchedMoviesFromDiscover(hide=", ")", this.a);
    }
}
