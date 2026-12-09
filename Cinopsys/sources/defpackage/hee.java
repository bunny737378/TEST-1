package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hee implements pfe {
    public final boolean a;

    public hee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hee) && this.a == ((hee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchingAnimeFromDiscover(hide=", ")", this.a);
    }
}
