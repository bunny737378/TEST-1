package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lee implements pfe {
    public final boolean a;

    public lee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lee) && this.a == ((lee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchlistShowsFromDiscover(hide=", ")", this.a);
    }
}
