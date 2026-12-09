package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g1b implements hg2 {
    public final Class q;

    public g1b(Class cls) {
        this.q = cls;
    }

    @Override // defpackage.hg2
    public final Class b() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g1b) {
            return this.q.equals(((g1b) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return this.q.toString() + " (Kotlin reflection is not available)";
    }
}
