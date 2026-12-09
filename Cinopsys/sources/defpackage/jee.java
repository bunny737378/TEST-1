package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jee implements pfe {
    public final boolean a;

    public jee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jee) && this.a == ((jee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchlistAnimeFromDiscover(hide=", ")", this.a);
    }
}
