package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n3g implements p3g {
    public final boolean a;

    public n3g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n3g) && this.a == ((n3g) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHideRatings(enabled=", ")", this.a);
    }
}
