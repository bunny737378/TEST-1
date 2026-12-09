package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class olg implements rlg {
    public final long a;

    public olg(long j) {
        this.a = j;
    }

    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof olg) && this.a == ((olg) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "Found(id=", ")");
    }
}
