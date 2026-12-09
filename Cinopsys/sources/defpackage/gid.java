package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gid extends lid {
    public final long a;

    public gid(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gid) && this.a == ((gid) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "IntValue(value=" + this.a + ')';
    }
}
