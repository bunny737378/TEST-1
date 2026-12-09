package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iee implements pfe {
    public final boolean a;

    public iee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iee) && this.a == ((iee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchingShowsFromDiscover(hide=", ")", this.a);
    }
}
