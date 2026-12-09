package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gfe implements pfe {
    public final boolean a;

    public gfe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gfe) && this.a == ((gfe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowWatchingBadge(show=", ")", this.a);
    }
}
