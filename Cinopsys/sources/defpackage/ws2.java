package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ws2 implements it2 {
    public final long a;

    public ws2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ws2) && this.a == ((ws2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "RequestDelete(commentId=", ")");
    }
}
