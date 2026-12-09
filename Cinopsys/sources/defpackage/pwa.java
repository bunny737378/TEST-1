package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pwa implements rwa {
    public final int a;

    public pwa(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pwa) && this.a == ((pwa) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ShowRatingBreakdown(rating=", ")");
    }
}
