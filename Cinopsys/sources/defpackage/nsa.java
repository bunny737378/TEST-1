package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nsa implements qsa {
    public final int a;

    public nsa(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nsa) && this.a == ((nsa) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ShowRatingBreakdown(rating=", ")");
    }
}
