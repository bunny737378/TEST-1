package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ffe implements pfe {
    public final boolean a;

    public ffe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ffe) && this.a == ((ffe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowWatchedBadge(show=", ")", this.a);
    }
}
