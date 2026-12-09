package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bfe implements pfe {
    public final boolean a;

    public bfe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bfe) && this.a == ((bfe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowFavouriteBadge(show=", ")", this.a);
    }
}
