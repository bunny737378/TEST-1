package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gee implements pfe {
    public final boolean a;

    public gee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gee) && this.a == ((gee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideWatchedShowsFromDiscover(hide=", ")", this.a);
    }
}
