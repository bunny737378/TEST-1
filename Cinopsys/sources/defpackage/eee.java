package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eee implements pfe {
    public final boolean a;

    public eee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eee) && this.a == ((eee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchedAnimeFromDiscover(hide=", ")", this.a);
    }
}
