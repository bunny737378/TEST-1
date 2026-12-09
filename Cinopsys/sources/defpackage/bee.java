package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bee implements pfe {
    public final boolean a;

    public bee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bee) && this.a == ((bee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideCollectedAnimeFromDiscover(hide=", ")", this.a);
    }
}
