package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v04 {
    public int a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v04) && this.a == ((v04) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "DeltaCounter(count=", ")");
    }
}
