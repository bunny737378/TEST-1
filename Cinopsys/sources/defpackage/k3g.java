package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k3g implements p3g {
    public final boolean a;

    public k3g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k3g) && this.a == ((k3g) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideEpisodeOverviews(enabled=", ")", this.a);
    }
}
