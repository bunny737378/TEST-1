package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class et2 implements it2 {
    public final long a;

    public et2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof et2) && this.a == ((et2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "ToggleLike(commentId=", ")");
    }
}
