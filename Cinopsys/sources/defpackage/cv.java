package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cv implements rjb {
    public final int q;

    public cv(int i) {
        this.q = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cv) && this.q == ((cv) obj).q;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q);
    }

    public final String toString() {
        return tb2.k(this.q, "AndroidFontResolveInterceptor(fontWeightAdjustment=", ")");
    }
}
