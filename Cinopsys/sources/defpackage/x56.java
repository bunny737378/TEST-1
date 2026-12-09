package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x56 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof x56) {
            return this.a == ((x56) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "GridItemSpan(packedValue=", ")");
    }
}
