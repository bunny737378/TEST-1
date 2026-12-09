package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cee implements pfe {
    public final boolean a;

    public cee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cee) && this.a == ((cee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideCollectedMoviesFromDiscover(hide=", ")", this.a);
    }
}
