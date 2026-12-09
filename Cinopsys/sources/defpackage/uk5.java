package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uk5 implements al5 {
    public final long a;

    public uk5(long j) {
        this.a = j;
    }

    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uk5) && this.a == ((uk5) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "ApproveRequest(requestId=", ")");
    }
}
