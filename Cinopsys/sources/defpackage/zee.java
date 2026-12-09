package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zee implements pfe {
    public final boolean a;

    public zee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zee) && this.a == ((zee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowCollectedBadge(show=", ")", this.a);
    }
}
