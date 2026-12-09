package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hfe implements pfe {
    public final boolean a;

    public hfe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hfe) && this.a == ((hfe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowWatchlistBadge(show=", ")", this.a);
    }
}
