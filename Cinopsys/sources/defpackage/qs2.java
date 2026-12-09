package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qs2 implements it2 {
    public final long a;

    public qs2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qs2) && this.a == ((qs2) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "LoadReplies(commentId=", ")");
    }
}
