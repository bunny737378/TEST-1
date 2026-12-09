package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xs2 implements it2 {
    public final long a;

    public xs2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xs2) && this.a == ((xs2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "RequestReactionSummary(commentId=", ")");
    }
}
