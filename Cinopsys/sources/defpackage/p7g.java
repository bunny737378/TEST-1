package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p7g {
    public final boolean a;

    public p7g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p7g) && this.a == ((p7g) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("StatsCapabilities(perPlayHistory=", ")", this.a);
    }
}
