package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class efe implements pfe {
    public final boolean a;

    public efe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof efe) && this.a == ((efe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowRatingBadge(show=", ")", this.a);
    }
}
