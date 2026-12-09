package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kee implements pfe {
    public final boolean a;

    public kee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kee) && this.a == ((kee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchlistMoviesFromDiscover(hide=", ")", this.a);
    }
}
