package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dee implements pfe {
    public final boolean a;

    public dee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dee) && this.a == ((dee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideCollectedShowsFromDiscover(hide=", ")", this.a);
    }
}
